package lab.nio.channels;

import java.io.IOException;
import java.nio.ByteBuffer;

/** java.nio.channels.SeekableByteChannel, which MobiVM's runtime lacks (Rewrite points apps here). */
public interface SeekableByteChannel extends java.nio.channels.ByteChannel {
    int read(ByteBuffer dst) throws IOException;
    int write(ByteBuffer src) throws IOException;
    long position() throws IOException;
    SeekableByteChannel position(long newPosition) throws IOException;
    long size() throws IOException;
    SeekableByteChannel truncate(long size) throws IOException;
}
