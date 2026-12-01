#include <unistd.h>
#include <stdlib.h>
#include <stdio.h>
#include <string.h>
#include <errno.h>
#include "java_linux_FileLikeObject.h"

JNIEXPORT void JNICALL
Java_java_linux_FileLikeObject_close0(JNIEnv* env, jclass self, jint fd)
{
    (void)self;
    if (close(fd) == -1)
    {
        // Translate errno into a Java exception.
        char message[256];

        snprintf(message, sizeof(message),
                 "Failed to close file descriptor %d: %s",
                 fd, strerror(errno));

        jclass exception = (*env)->FindClass(env, "java/linux/FileLikeObjectException");

        if (exception != NULL)
            (*env)->ThrowNew(env, exception, message);

    }
}