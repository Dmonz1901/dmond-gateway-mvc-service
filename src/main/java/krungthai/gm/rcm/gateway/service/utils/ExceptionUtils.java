package krungthai.gm.rcm.gateway.service.utils;

import java.io.PrintWriter;
import java.io.StringWriter;

public class ExceptionUtils {

    private ExceptionUtils() {
        throw new IllegalStateException("ExceptionUtils class");
    }

    public static String buildMessage(Throwable e) {
        StringBuilder sb = new StringBuilder();
        sb.append("Exception: ").append(e.getClass().getName()).append("\n");
        sb.append("Message: ").append(e.getMessage()).append("\n");

        StackTraceElement[] stackTrace = e.getStackTrace();
        if (stackTrace.length > 0) {
            StackTraceElement top = stackTrace[0];
            sb.append("At: ").append(top.getClassName())
                    .append(".").append(top.getMethodName())
                    .append("(").append(top.getFileName())
                    .append(":").append(top.getLineNumber()).append(")");
        }

        return sb.toString();
    }

    public static String getFullStackTrace(Throwable e) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        return sw.toString();
    }
}
