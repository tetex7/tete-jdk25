package java.linux;

import java.io.Serial;

/**
 * bad close out for a fd
 */
public class FileLikeObjectException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * g
     * @param message error mesg
     */
    public FileLikeObjectException(String message) {
        super(message);
    }
}
