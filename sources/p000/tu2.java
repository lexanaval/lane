package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class tu2 extends zl5 {
    /* JADX INFO: renamed from: V */
    public static byte[] m10403V(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                    fileInputStream.close();
                    return bArrCopyOf;
                }
                i2 -= i4;
                i3 += i4;
            }
            int i5 = fileInputStream.read();
            if (i5 != -1) {
                ns2 ns2Var = new ns2(8193);
                ns2Var.write(i5);
                C0823w5.m11380p(fileInputStream, ns2Var);
                int size = ns2Var.size() + i;
                if (size < 0) {
                    throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                }
                byte[] bArrM7701f = ns2Var.m7701f();
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                r00.m9105p(i, 0, ns2Var.size(), bArrM7701f, bArrCopyOf);
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b04.m775m(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public static String m10404W(File file, Charset charset) {
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int i = inputStreamReader.read(cArr); i >= 0; i = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i);
            }
            String string = stringWriter.toString();
            string.getClass();
            inputStreamReader.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b04.m775m(inputStreamReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static File m10405X(File file, String str) {
        int iM7651m0;
        file.getClass();
        File file2 = new File(str);
        String path = file2.getPath();
        path.getClass();
        char c = File.separatorChar;
        int length = 0;
        int iM7651m1 = nl8.m7651m0(path, c, 0, 4);
        if (iM7651m1 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c || (iM7651m0 = nl8.m7651m0(path, c, 2, 4)) < 0) {
                length = 1;
            } else {
                int iM7651m2 = nl8.m7651m0(path, c, iM7651m0 + 1, 4);
                length = iM7651m2 >= 0 ? iM7651m2 + 1 : path.length();
            }
        } else if (iM7651m1 > 0 && path.charAt(iM7651m1 - 1) == ':') {
            length = iM7651m1 + 1;
        } else if (iM7651m1 == -1 && nl8.m7646h0(path, ':')) {
            length = path.length();
        }
        if (length > 0) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if (string.length() == 0 || nl8.m7646h0(string, c)) {
            return new File(string + file2);
        }
        return new File(string + c + file2);
    }
}
