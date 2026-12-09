package lab.droid;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProtection;
import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.Certificate;
import java.security.spec.*;
import java.util.*;
import javax.crypto.KeyGenerator;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 * Android's key store ("AndroidKeyStore") for the apps that keep their keys in it: password managers, messengers,
 * encrypted preferences. Keys are made with the platform's own crypto and kept in the app's private no_backup
 * folder, so they last between launches. On a phone the keys never leave secure hardware; here they are ordinary
 * keys in the app's sandbox (the build report says so). Biometric or lock-screen limits on a key are not enforced.
 * Registered at startup by Droid; also answers "AndroidCAStore" with the platform's trusted CAs (empty when unknown).
 */
public final class KeyStoreProvider extends Provider {
    public static final String NAME = "AndroidKeyStore";

    public KeyStoreProvider() {
        super(NAME, 1.0, "Android key store (lab runtime)");
        put("KeyStore.AndroidKeyStore", Store.class.getName());
        put("KeyStore.AndroidCAStore", CaStore.class.getName());
        put("KeyGenerator.AES", Aes.class.getName()); put("KeyGenerator.DESede", DESede.class.getName());
        put("KeyGenerator.HmacSHA1", HmacSHA1.class.getName()); put("KeyGenerator.HmacSHA224", HmacSHA224.class.getName());
        put("KeyGenerator.HmacSHA256", HmacSHA256.class.getName()); put("KeyGenerator.HmacSHA384", HmacSHA384.class.getName());
        put("KeyGenerator.HmacSHA512", HmacSHA512.class.getName());
        put("KeyPairGenerator.EC", EcGen.class.getName());
        put("KeyPairGenerator.RSA", RsaGen.class.getName());
    }

    private static boolean installed;
    public static synchronized void install() {
        if (installed) return; installed = true;
        try { if (Security.getProvider(NAME) == null) Security.addProvider(new KeyStoreProvider()); } catch (Throwable t) { Droid.log("droid: key store provider not installed: " + t); }
    }

    // ---- the entries, kept in one file ----
    static final class Entry { String kind; String alg; byte[] a; byte[] b; Date made = new Date(); }   // kind: secret | pair
    private static Map<String, Entry> entries;
    private static File file() { File d = new File(Droid.be.dataDir(), "no_backup"); d.mkdirs(); return new File(d, "lab-android-keystore.bin"); }
    static synchronized Map<String, Entry> entries() {
        if (entries != null) return entries;
        entries = new LinkedHashMap<String, Entry>();
        File f = file();
        if (f.exists()) try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(f)))) {
            int n = in.readInt();
            for (int i = 0; i < n; i++) {
                String alias = in.readUTF(); Entry e = new Entry(); e.kind = in.readUTF(); e.alg = in.readUTF(); e.made = new Date(in.readLong());
                e.a = new byte[in.readInt()]; in.readFully(e.a); e.b = new byte[in.readInt()]; in.readFully(e.b);
                entries.put(alias, e);
            }
        } catch (IOException ex) { Droid.log("droid: key store file unreadable, starting empty: " + ex); }
        return entries;
    }
    static synchronized void save() {
        File f = file(), t = new File(f.getPath() + ".tmp");
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(t)))) {
            out.writeInt(entries.size());
            for (Map.Entry<String, Entry> me : entries.entrySet()) {
                Entry e = me.getValue();
                out.writeUTF(me.getKey()); out.writeUTF(e.kind); out.writeUTF(e.alg); out.writeLong(e.made.getTime());
                out.writeInt(e.a.length); out.write(e.a); out.writeInt(e.b.length); out.write(e.b);
            }
        } catch (IOException ex) { Droid.log("droid: key store not saved: " + ex); return; }
        f.delete(); t.renameTo(f);
    }
    static synchronized void putSecret(String alias, SecretKey k) {
        Entry e = new Entry(); e.kind = "secret"; e.alg = k.getAlgorithm(); e.a = k.getEncoded(); e.b = new byte[0];
        entries().put(alias, e); save();
    }
    static synchronized void putPair(String alias, KeyPair kp) {
        Entry e = new Entry(); e.kind = "pair"; e.alg = kp.getPrivate().getAlgorithm(); e.a = kp.getPrivate().getEncoded(); e.b = kp.getPublic().getEncoded();
        entries().put(alias, e); save();
    }
    static Key key(Entry e) {
        try {
            if (e.kind.equals("secret")) return new SecretKeySpec(e.a, e.alg);
            return KeyFactory.getInstance(e.alg).generatePrivate(new PKCS8EncodedKeySpec(e.a));
        } catch (GeneralSecurityException ex) { Droid.log("droid: key store key unreadable: " + ex); return null; }
    }
    static PublicKey pub(Entry e) {
        try { return KeyFactory.getInstance(e.alg).generatePublic(new X509EncodedKeySpec(e.b)); } catch (GeneralSecurityException ex) { return null; }
    }

    /** a certificate that only carries the public key (apps ask the key store for getCertificate(alias).getPublicKey()) */
    static final class KeyCert extends Certificate {
        final PublicKey key;
        KeyCert(PublicKey k) { super("X.509"); key = k; }
        public byte[] getEncoded() { return key.getEncoded(); }
        public void verify(PublicKey k) throws java.security.cert.CertificateException { throw new java.security.cert.CertificateException("key-only certificate"); }
        public void verify(PublicKey k, String p) throws java.security.cert.CertificateException { verify(k); }
        public String toString() { return "Android key store certificate (" + key.getAlgorithm() + ")"; }
        public PublicKey getPublicKey() { return key; }
    }

    public static final class Store extends KeyStoreSpi {
        public Key engineGetKey(String alias, char[] pw) { Entry e = entries().get(alias); return e == null ? null : key(e); }
        public Certificate[] engineGetCertificateChain(String alias) { Certificate c = engineGetCertificate(alias); return c == null ? null : new Certificate[] {c}; }
        public Certificate engineGetCertificate(String alias) { Entry e = entries().get(alias); if (e == null || !e.kind.equals("pair")) return null; PublicKey p = pub(e); return p == null ? null : new KeyCert(p); }
        public Date engineGetCreationDate(String alias) { Entry e = entries().get(alias); return e == null ? null : e.made; }
        public void engineSetKeyEntry(String alias, Key key, char[] pw, Certificate[] chain) throws KeyStoreException {
            if (key instanceof SecretKey) putSecret(alias, (SecretKey) key);
            else if (key instanceof PrivateKey && chain != null && chain.length > 0) putPair(alias, new KeyPair(chain[0].getPublicKey(), (PrivateKey) key));
            else throw new KeyStoreException("unsupported key for the Android key store: " + key);
        }
        public void engineSetKeyEntry(String alias, byte[] key, Certificate[] chain) throws KeyStoreException { throw new KeyStoreException("encoded keys are not supported"); }
        public void engineSetCertificateEntry(String alias, Certificate cert) throws KeyStoreException { throw new KeyStoreException("certificate-only entries are not supported"); }
        public void engineDeleteEntry(String alias) { synchronized (KeyStoreProvider.class) { if (entries().remove(alias) != null) save(); } }
        public Enumeration<String> engineAliases() { synchronized (KeyStoreProvider.class) { return Collections.enumeration(new ArrayList<String>(entries().keySet())); } }
        public boolean engineContainsAlias(String alias) { return entries().containsKey(alias); }
        public int engineSize() { return entries().size(); }
        public boolean engineIsKeyEntry(String alias) { return entries().containsKey(alias); }
        public boolean engineIsCertificateEntry(String alias) { return false; }
        public String engineGetCertificateAlias(Certificate cert) { return null; }
        public void engineStore(OutputStream out, char[] pw) {}
        public void engineLoad(InputStream in, char[] pw) { entries(); }
        public void engineLoad(KeyStore.LoadStoreParameter p) { entries(); }
        public KeyStore.Entry engineGetEntry(String alias, KeyStore.ProtectionParameter p) {
            Entry e = entries().get(alias); if (e == null) return null;
            Key k = key(e); if (k == null) return null;
            if (k instanceof SecretKey) return new KeyStore.SecretKeyEntry((SecretKey) k);
            return new KeyStore.PrivateKeyEntry((PrivateKey) k, engineGetCertificateChain(alias));
        }
        public void engineSetEntry(String alias, KeyStore.Entry entry, KeyStore.ProtectionParameter p) throws KeyStoreException {
            if (entry instanceof KeyStore.SecretKeyEntry) putSecret(alias, ((KeyStore.SecretKeyEntry) entry).getSecretKey());
            else if (entry instanceof KeyStore.PrivateKeyEntry) { KeyStore.PrivateKeyEntry pe = (KeyStore.PrivateKeyEntry) entry; putPair(alias, new KeyPair(pe.getCertificate().getPublicKey(), pe.getPrivateKey())); }
            else throw new KeyStoreException("unsupported entry for the Android key store");
        }
    }

    /** the trusted CA store: empty here (TLS still checks certificates with the platform's own trust store) */
    public static final class CaStore extends KeyStoreSpi {
        public Key engineGetKey(String a, char[] p) { return null; }
        public Certificate[] engineGetCertificateChain(String a) { return null; }
        public Certificate engineGetCertificate(String a) { return null; }
        public Date engineGetCreationDate(String a) { return null; }
        public void engineSetKeyEntry(String a, Key k, char[] p, Certificate[] c) throws KeyStoreException { throw new KeyStoreException("read-only"); }
        public void engineSetKeyEntry(String a, byte[] k, Certificate[] c) throws KeyStoreException { throw new KeyStoreException("read-only"); }
        public void engineSetCertificateEntry(String a, Certificate c) throws KeyStoreException { throw new KeyStoreException("read-only"); }
        public void engineDeleteEntry(String a) {}
        public Enumeration<String> engineAliases() { return Collections.enumeration(new ArrayList<String>()); }
        public boolean engineContainsAlias(String a) { return false; }
        public int engineSize() { return 0; }
        public boolean engineIsKeyEntry(String a) { return false; }
        public boolean engineIsCertificateEntry(String a) { return false; }
        public String engineGetCertificateAlias(Certificate c) { return null; }
        public void engineStore(OutputStream o, char[] p) {}
        public void engineLoad(InputStream i, char[] p) {}
    }

    /** AES and HMAC keys for KeyGenerator.getInstance(alg, "AndroidKeyStore") */
    public static class SecretGen extends KeyGeneratorSpi {
        private final String alg; SecretGen(String a) { alg = a; }
        private KeyGenParameterSpec spec; private int size = -1; private SecureRandom rnd;
        protected void engineInit(SecureRandom r) { rnd = r; }
        protected void engineInit(AlgorithmParameterSpec p, SecureRandom r) throws InvalidAlgorithmParameterException {
            if (!(p instanceof KeyGenParameterSpec)) throw new InvalidAlgorithmParameterException("the Android key store needs a KeyGenParameterSpec");
            spec = (KeyGenParameterSpec) p; size = spec.getKeySize(); rnd = r;
        }
        protected void engineInit(int keysize, SecureRandom r) { size = keysize; rnd = r; }
        protected SecretKey engineGenerateKey() {
            try {
                KeyGenerator g = KeyGenerator.getInstance(alg);
                int s = size > 0 ? size : alg.equals("AES") ? 256 : alg.equals("DESede") ? 168 : -1;
                if (s > 0) { if (rnd != null) g.init(s, rnd); else g.init(s); }
                SecretKey k = g.generateKey();
                if (spec != null) putSecret(spec.getKeystoreAlias(), k);
                return k;
            } catch (GeneralSecurityException e) { throw new ProviderException(e); }
        }
    }

    abstract static class PairGen extends KeyPairGeneratorSpi {
        KeyGenParameterSpec spec; int size = -1; SecureRandom rnd;
        public void initialize(int keysize, SecureRandom r) { size = keysize; rnd = r; }
        public void initialize(AlgorithmParameterSpec p, SecureRandom r) throws InvalidAlgorithmParameterException {
            if (!(p instanceof KeyGenParameterSpec)) throw new InvalidAlgorithmParameterException("the Android key store needs a KeyGenParameterSpec");
            spec = (KeyGenParameterSpec) p; size = spec.getKeySize(); rnd = r;
        }
        abstract String alg();
        abstract void setUp(KeyPairGenerator g) throws GeneralSecurityException;
        public KeyPair generateKeyPair() {
            try {
                KeyPairGenerator g = KeyPairGenerator.getInstance(alg());
                setUp(g);
                KeyPair kp = g.generateKeyPair();
                if (spec != null) putPair(spec.getKeystoreAlias(), kp);
                return kp;
            } catch (GeneralSecurityException e) { throw new ProviderException(e); }
        }
    }
    public static final class EcGen extends PairGen {
        String alg() { return "EC"; }
        void setUp(KeyPairGenerator g) throws GeneralSecurityException {
            AlgorithmParameterSpec p = spec == null ? null : spec.getAlgorithmParameterSpec();
            if (p == null) p = new ECGenParameterSpec(size == 384 ? "secp384r1" : size == 521 ? "secp521r1" : size == 224 ? "secp224r1" : "secp256r1");
            if (rnd != null) g.initialize(p, rnd); else g.initialize(p);
        }
    }
    public static final class RsaGen extends PairGen {
        String alg() { return "RSA"; }
        void setUp(KeyPairGenerator g) throws GeneralSecurityException {
            AlgorithmParameterSpec p = spec == null ? null : spec.getAlgorithmParameterSpec();
            if (p == null) p = new RSAKeyGenParameterSpec(size > 0 ? size : 2048, RSAKeyGenParameterSpec.F4);
            if (rnd != null) g.initialize(p, rnd); else g.initialize(p);
        }
    }

    public static final class Aes extends SecretGen { public Aes() { super("AES"); } }
    public static final class DESede extends SecretGen { public DESede() { super("DESede"); } }
    public static final class HmacSHA1 extends SecretGen { public HmacSHA1() { super("HmacSHA1"); } }
    public static final class HmacSHA224 extends SecretGen { public HmacSHA224() { super("HmacSHA224"); } }
    public static final class HmacSHA256 extends SecretGen { public HmacSHA256() { super("HmacSHA256"); } }
    public static final class HmacSHA384 extends SecretGen { public HmacSHA384() { super("HmacSHA384"); } }
    public static final class HmacSHA512 extends SecretGen { public HmacSHA512() { super("HmacSHA512"); } }
}
