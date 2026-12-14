package lab.j8;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;

/** java.util.concurrent.locks.StampedLock, which MobiVM's runtime lacks (Rewrite points apps here). A plain monitor
 *  rather than the JDK's lock-free queue, with the same rules: not reentrant, stamps that are never 0, optimistic reads
 *  that validate() rejects once a writer has come and gone, and IllegalMonitorStateException for a wrong stamp.
 *  A stamp is the version number times 4 plus its kind (1 write, 2 read, 3 optimistic). The version is even while
 *  no one writes and goes up by one when a writer takes or gives back the lock. */
public class StampedLock implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private static final long WRITE = 1, READ = 2, OPT = 3;
    private long ver = 2;
    private int readers;

    private static long kind(long s) { return s & 3; }
    private static long verOf(long s) { return s >>> 2; }
    private long stamp(long k) { return (ver << 2) | k; }
    private boolean writing() { return (ver & 1) != 0; }

    public StampedLock() {}

    // ---- writing
    public synchronized long writeLock() {
        boolean interrupted = false;
        while (writing() || readers > 0) { try { wait(); } catch (InterruptedException e) { interrupted = true; } }
        if (interrupted) Thread.currentThread().interrupt();
        ver++; return stamp(WRITE);
    }
    public synchronized long tryWriteLock() { if (writing() || readers > 0) return 0; ver++; return stamp(WRITE); }
    public synchronized long writeLockInterruptibly() throws InterruptedException {
        while (writing() || readers > 0) wait();
        if (Thread.interrupted()) throw new InterruptedException();
        ver++; return stamp(WRITE);
    }
    public synchronized long tryWriteLock(long time, TimeUnit unit) throws InterruptedException {
        long end = System.nanoTime() + unit.toNanos(time);
        while (writing() || readers > 0) {
            long left = end - System.nanoTime(); if (left <= 0) return 0;
            TimeUnit.NANOSECONDS.timedWait(this, left);
        }
        ver++; return stamp(WRITE);
    }
    public synchronized void unlockWrite(long s) {
        if (kind(s) != WRITE || verOf(s) != ver || !writing()) throw new IllegalMonitorStateException();
        ver++; notifyAll();
    }
    public synchronized boolean tryUnlockWrite() { if (!writing()) return false; ver++; notifyAll(); return true; }

    // ---- reading
    public synchronized long readLock() {
        boolean interrupted = false;
        while (writing()) { try { wait(); } catch (InterruptedException e) { interrupted = true; } }
        if (interrupted) Thread.currentThread().interrupt();
        readers++; return stamp(READ);
    }
    public synchronized long tryReadLock() { if (writing()) return 0; readers++; return stamp(READ); }
    public synchronized long readLockInterruptibly() throws InterruptedException {
        while (writing()) wait();
        if (Thread.interrupted()) throw new InterruptedException();
        readers++; return stamp(READ);
    }
    public synchronized long tryReadLock(long time, TimeUnit unit) throws InterruptedException {
        long end = System.nanoTime() + unit.toNanos(time);
        while (writing()) {
            long left = end - System.nanoTime(); if (left <= 0) return 0;
            TimeUnit.NANOSECONDS.timedWait(this, left);
        }
        readers++; return stamp(READ);
    }
    public synchronized void unlockRead(long s) {
        if (kind(s) != READ || verOf(s) != ver || readers == 0) throw new IllegalMonitorStateException();
        if (--readers == 0) notifyAll();
    }
    public synchronized boolean tryUnlockRead() { if (readers == 0) return false; if (--readers == 0) notifyAll(); return true; }

    // ---- optimistic reading
    public synchronized long tryOptimisticRead() { return writing() ? 0 : stamp(OPT); }
    public synchronized boolean validate(long s) {
        if (s == 0) return false;
        return verOf(s) == ver && (kind(s) != OPT || !writing());
    }

    // ---- any stamp
    public synchronized void unlock(long s) {
        if (kind(s) == WRITE) unlockWrite(s);
        else if (kind(s) == READ) unlockRead(s);
        else throw new IllegalMonitorStateException();
    }
    public synchronized long tryConvertToWriteLock(long s) {
        if (verOf(s) != ver) return 0;
        long k = kind(s);
        if (k == WRITE) return writing() ? s : 0;
        if (k == READ) { if (readers == 1) { readers = 0; ver++; return stamp(WRITE); } return 0; }
        if (k == OPT && !writing() && readers == 0) { ver++; return stamp(WRITE); }
        return 0;
    }
    public synchronized long tryConvertToReadLock(long s) {
        if (verOf(s) != ver) return 0;
        long k = kind(s);
        if (k == WRITE) { if (!writing()) return 0; ver++; readers++; notifyAll(); return stamp(READ); }
        if (k == READ) return readers > 0 ? s : 0;
        if (k == OPT && !writing()) { readers++; return stamp(READ); }
        return 0;
    }
    public synchronized long tryConvertToOptimisticRead(long s) {
        if (verOf(s) != ver) return 0;
        long k = kind(s);
        if (k == WRITE) { if (!writing()) return 0; ver++; notifyAll(); return stamp(OPT); }
        if (k == READ) { if (readers == 0) return 0; if (--readers == 0) notifyAll(); return stamp(OPT); }
        return writing() ? 0 : s;
    }

    // ---- state
    public synchronized boolean isWriteLocked() { return writing(); }
    public synchronized boolean isReadLocked() { return readers > 0; }
    public synchronized int getReadLockCount() { return readers; }
    public static boolean isWriteLockStamp(long s) { return kind(s) == WRITE; }
    public static boolean isReadLockStamp(long s) { return kind(s) == READ; }
    public static boolean isLockStamp(long s) { return kind(s) == WRITE || kind(s) == READ; }
    public static boolean isOptimisticReadStamp(long s) { return s != 0 && kind(s) == OPT; }
    @Override public synchronized String toString() {
        return super.toString() + (writing() ? "[Write-locked]" : readers > 0 ? "[Read-locks:" + readers + "]" : "[Unlocked]");
    }

    // ---- Lock views
    public Lock asReadLock() {
        return new View() {
            public void lock() { readLock(); }
            public void lockInterruptibly() throws InterruptedException { readLockInterruptibly(); }
            public boolean tryLock() { return tryReadLock() != 0; }
            public boolean tryLock(long t, TimeUnit u) throws InterruptedException { return tryReadLock(t, u) != 0; }
            public void unlock() { if (!tryUnlockRead()) throw new IllegalMonitorStateException(); }
        };
    }
    public Lock asWriteLock() {
        return new View() {
            public void lock() { writeLock(); }
            public void lockInterruptibly() throws InterruptedException { writeLockInterruptibly(); }
            public boolean tryLock() { return tryWriteLock() != 0; }
            public boolean tryLock(long t, TimeUnit u) throws InterruptedException { return tryWriteLock(t, u) != 0; }
            public void unlock() { if (!tryUnlockWrite()) throw new IllegalMonitorStateException(); }
        };
    }
    public ReadWriteLock asReadWriteLock() {
        return new ReadWriteLock() {
            public Lock readLock() { return asReadLock(); }
            public Lock writeLock() { return asWriteLock(); }
        };
    }
    private abstract static class View implements Lock {
        public Condition newCondition() { throw new UnsupportedOperationException(); }
    }
}
