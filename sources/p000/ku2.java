package p000;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ku2 implements Closeable {

    /* JADX INFO: renamed from: i */
    public static final o64 f18597i;

    /* JADX INFO: renamed from: j */
    public static final hz5 f18598j;

    static {
        o64 o64Var;
        try {
            Class.forName("java.nio.file.Files");
            o64Var = new yl5();
        } catch (ClassNotFoundException unused) {
            o64Var = new o64();
        }
        f18597i = o64Var;
        String str = hz5.f13543j;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        f18598j = C0431ll.m6871q(property);
        ClassLoader classLoader = ko7.class.getClassLoader();
        classLoader.getClass();
        new ko7(classLoader);
    }

    /* JADX INFO: renamed from: A */
    public final au2 m6392A(hz5 hz5Var) throws FileNotFoundException {
        hz5Var.getClass();
        au2 au2VarMo3974B = mo3974B(hz5Var);
        if (au2VarMo3974B != null) {
            return au2VarMo3974B;
        }
        bf2.m1143n(hz5Var, "no such file: ");
        return null;
    }

    /* JADX INFO: renamed from: B */
    public au2 mo3974B(hz5 hz5Var) {
        hz5Var.getClass();
        File file = hz5Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new au2(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public n64 mo3975H(hz5 hz5Var) {
        return new n64(false, new RandomAccessFile(hz5Var.toFile(), "r"));
    }

    /* JADX INFO: renamed from: J */
    public fb8 mo3976J(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        if (!z || !m6397u(hz5Var)) {
            return new tv5(new FileOutputStream(hz5Var.toFile(), false), new mz8());
        }
        throw new IOException(hz5Var + " already exists.");
    }

    /* JADX INFO: renamed from: K */
    public ze8 mo3977K(hz5 hz5Var) {
        hz5Var.getClass();
        return new jz3(new FileInputStream(hz5Var.toFile()), mz8.f23054d);
    }

    /* JADX INFO: renamed from: f */
    public void mo3978f(hz5 hz5Var, hz5 hz5Var2) throws IOException {
        hz5Var.getClass();
        hz5Var2.getClass();
        if (hz5Var.toFile().renameTo(hz5Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + hz5Var + " to " + hz5Var2);
    }

    /* JADX INFO: renamed from: g */
    public final void m6393g(hz5 hz5Var, hz5 hz5Var2) throws Throwable {
        Throwable th;
        Throwable th2;
        Long lValueOf;
        hz5Var.getClass();
        hz5Var2.getClass();
        ze8 ze8VarMo3977K = mo3977K(hz5Var);
        try {
            te7 te7VarM10901l = v15.m10901l(mo3976J(hz5Var2, false));
            th = null;
            try {
                lValueOf = Long.valueOf(te7VarM10901l.m10270j(ze8VarMo3977K));
                try {
                    te7VarM10901l.close();
                    th2 = null;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                try {
                    te7VarM10901l.close();
                } catch (Throwable th5) {
                    kf2.m6228h(th4, th5);
                }
                th2 = th4;
                lValueOf = null;
            }
            if (th2 != null) {
                throw th2;
            }
            lValueOf.getClass();
            if (ze8VarMo3977K != null) {
                try {
                    ze8VarMo3977K.close();
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            if (th != null) {
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (ze8VarMo3977K != null) {
                try {
                    ze8VarMo3977K.close();
                } catch (Throwable th8) {
                    kf2.m6228h(th, th8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6394i(hz5 hz5Var) throws IOException {
        g00 g00Var = new g00();
        while (hz5Var != null && !m6397u(hz5Var)) {
            g00Var.addFirst(hz5Var);
            hz5Var = hz5Var.m4802c();
        }
        Iterator<E> it = g00Var.iterator();
        while (it.hasNext()) {
            mo3979j((hz5) it.next(), false);
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo3979j(hz5 hz5Var, boolean z) throws IOException {
        hz5Var.getClass();
        throw new IOException(this + " is read-only");
    }

    /* JADX INFO: renamed from: l */
    public final void m6395l(hz5 hz5Var) {
        hz5Var.getClass();
        mo3980p(hz5Var, false);
    }

    /* JADX INFO: renamed from: p */
    public void mo3980p(hz5 hz5Var, boolean z) {
        hz5Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = hz5Var.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            px7.m8570g(hz5Var, "failed to delete ");
        } else if (z) {
            bf2.m1143n(hz5Var, "no such file: ");
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m6396t(hz5 hz5Var) {
        hz5Var.getClass();
        b48 b48VarM3764m0 = fy4.m3764m0(new C0115d(this, hz5Var, null));
        while (b48VarM3764m0.hasNext()) {
            mo3980p((hz5) b48VarM3764m0.next(), false);
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6397u(hz5 hz5Var) {
        hz5Var.getClass();
        return mo3974B(hz5Var) != null;
    }

    /* JADX INFO: renamed from: w */
    public List mo3981w(hz5 hz5Var) {
        hz5Var.getClass();
        ArrayList arrayListM7801O = o64.m7801O(hz5Var, true);
        arrayListM7801O.getClass();
        return arrayListM7801O;
    }

    /* JADX INFO: renamed from: y */
    public List mo5839y(hz5 hz5Var) {
        hz5Var.getClass();
        int i = 0;
        ArrayList arrayListM7801O = o64.m7801O(hz5Var, false);
        if (arrayListM7801O == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListM7801O.size();
        while (i < size) {
            Object obj = arrayListM7801O.get(i);
            i++;
            hz5 hz5Var2 = (hz5) obj;
            hz5Var2.getClass();
            arrayList.add(hz5Var2);
        }
        ac1.m223W(arrayList);
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
