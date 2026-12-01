package java.linux;

/**
 * FileLikeObject
 */
@SuppressWarnings("restricted")
public class FileLikeObject implements AutoCloseable
{
    private final int fd;
    private boolean closed;

    static
    {
        System.loadLibrary("linux");
    }

    /**
     * file descriptor
     * @param fd file descriptor
     */
    public FileLikeObject(int fd)
    {
        if (fd < 0)
            throw new IllegalArgumentException("Invalid file descriptor");

        this.fd = fd;
    }

    /**
     * file descriptor as string
     * @return file descriptor as string
     */
    @Override
    public String toString()
    {
        return "FileLikeObject[fd=" + fd + "]";
    }

    /**
     * gets the file descriptor
     * @return file descriptor
     */
    public final int getFd()
    {
        return fd;
    }

    /**
     * is file descriptor is close
     * @return file descriptor opon
     */
    public final boolean isClosed()
    {
        return closed;
    }

    /**
     * file descriptor close out
     */
    @Override
    public void close()
    {
        if (!closed)
        {
            close0(fd);
            closed = true;
        }
    }

    private static native void close0(int fd);
}
