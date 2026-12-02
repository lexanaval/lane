package p000;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iu2 implements cb1 {

    /* JADX INFO: renamed from: a */
    public final File f15218a;

    /* JADX INFO: renamed from: b */
    public final wa8 f15219b;

    /* JADX INFO: renamed from: c */
    public final eu2 f15220c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f15221d;

    /* JADX INFO: renamed from: e */
    public final xf5 f15222e;

    public iu2(File file, wa8 wa8Var, eu2 eu2Var) {
        wa8Var.getClass();
        this.f15218a = file;
        this.f15219b = wa8Var;
        this.f15220c = eu2Var;
        this.f15221d = new AtomicBoolean(false);
        this.f15222e = new xf5();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x007e, blocks: (B:34:0x006f, B:41:0x007d, B:40:0x007a, B:37:0x0075), top: B:60:0x0020, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [iu2] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [gw1] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    /* JADX INFO: renamed from: a */
    public final Object m5276a(gw1 gw1Var, pn1 pn1Var) throws Throwable {
        gu2 gu2Var;
        ?? M12124e;
        Throwable th;
        bu2 bu2Var;
        ?? r5;
        if (pn1Var instanceof gu2) {
            gu2Var = (gu2) pn1Var;
            int i = gu2Var.f11813p;
            if ((i & Integer.MIN_VALUE) != 0) {
                gu2Var.f11813p = i - Integer.MIN_VALUE;
            } else {
                gu2Var = new gu2(this, pn1Var);
            }
        } else {
            gu2Var = new gu2(this, pn1Var);
        }
        Object obj = gu2Var.f11811n;
        int i2 = gu2Var.f11813p;
        xf5 xf5Var = this.f15222e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = gu2Var.f11809l;
                bu2Var = gu2Var.f11810m;
                try {
                    yy4.m12769w(obj);
                    r5 = this;
                    try {
                        bu2Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        xf5Var.mo11013g(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        bu2Var.close();
                    } catch (Throwable th4) {
                        kf2.m6228h(th, th4);
                    }
                    throw th;
                }
            }
            yy4.m12769w(obj);
            if (this.f15221d.get()) {
                fr2.m3619r("StorageConnection has already been disposed.");
                return null;
            }
            M12124e = xf5Var.m12124e();
            try {
                bu2 bu2Var2 = new bu2(this.f15218a);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) M12124e);
                    gu2Var.f11810m = bu2Var2;
                    gu2Var.f11809l = M12124e;
                    gu2Var.f11813p = 1;
                    Object objMo25g = gw1Var.mo25g(bu2Var2, boolValueOf, gu2Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo25g == ap1Var) {
                        return ap1Var;
                    }
                    obj = objMo25g;
                    r5 = M12124e == true ? 1 : 0;
                    bu2Var = bu2Var2;
                    bu2Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        xf5Var.mo11013g(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = M12124e == true ? 1 : 0;
                    bu2Var = bu2Var2;
                    bu2Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (M12124e != 0) {
                    xf5Var.mo11013g(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            M12124e = this;
            if (M12124e != 0) {
                xf5Var.mo11013g(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ba A[Catch: IOException -> 0x0108, all -> 0x0118, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x0108, blocks: (B:40:0x00ba, B:44:0x00d3, B:45:0x00f1, B:48:0x00f8, B:55:0x0107, B:54:0x0104), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[Catch: IOException -> 0x0108, all -> 0x0118, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x0108, blocks: (B:40:0x00ba, B:44:0x00d3, B:45:0x00f1, B:48:0x00f8, B:55:0x0107, B:54:0x0104), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [m83] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [hu2, java.lang.Object, nn1] */
    /* JADX WARN: Type inference failed for: r1v3, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [vf5] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, xf5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final Object m5277b(C0515nv c0515nv, pn1 pn1Var) throws Throwable {
        ?? hu2Var;
        ?? r11;
        ?? r10;
        ?? r9;
        File file;
        su2 su2Var;
        Throwable th;
        su2 su2Var2;
        ?? r1;
        File file2;
        if (pn1Var instanceof hu2) {
            hu2 hu2Var2 = (hu2) pn1Var;
            int i = hu2Var2.f13330q;
            if ((i & Integer.MIN_VALUE) != 0) {
                hu2Var2.f13330q = i - Integer.MIN_VALUE;
                hu2Var = hu2Var2;
            } else {
                hu2Var = new hu2(this, pn1Var);
            }
        } else {
            hu2Var = new hu2(this, pn1Var);
        }
        Object obj = hu2Var.f13328o;
        int i2 = hu2Var.f13330q;
        File file3 = this.f15218a;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                yy4.m12769w(obj);
                                if (this.f15221d.get()) {
                                    fr2.m3619r("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        px7.m8570g(file3, "Unable to create parent directories of ");
                                        return null;
                                    }
                                }
                                hu2Var.f13325l = c0515nv;
                                ?? r12 = this.f15222e;
                                hu2Var.f13326m = r12;
                                hu2Var.f13330q = 1;
                                Object objMo11012f = r12.mo11012f(hu2Var);
                                r9 = r12;
                                r10 = c0515nv;
                                if (objMo11012f != ap1Var) {
                                }
                                return ap1Var;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                su2Var2 = hu2Var.f13327n;
                                File file4 = (File) hu2Var.f13326m;
                                vf5 vf5Var = (vf5) hu2Var.f13325l;
                                try {
                                    yy4.m12769w(obj);
                                    r1 = vf5Var;
                                    file2 = file4;
                                    try {
                                        su2Var2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        try {
                                            Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    r1.mo11013g(null);
                                    return dc9.f5870a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        su2Var2.close();
                                    } catch (Throwable th4) {
                                        kf2.m6228h(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            vf5 vf5Var2 = (vf5) hu2Var.f13326m;
                            m83 m83Var = (m83) hu2Var.f13325l;
                            yy4.m12769w(obj);
                            r9 = vf5Var2;
                            r10 = m83Var;
                            hu2Var.f13325l = r9;
                            hu2Var.f13326m = file;
                            hu2Var.f13327n = su2Var;
                            hu2Var.f13330q = 2;
                            if (r10.mo5o(su2Var, hu2Var) != ap1Var) {
                                r1 = r9;
                                file2 = file;
                                su2Var2 = su2Var;
                                su2Var2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                }
                                r1.mo11013g(null);
                                return dc9.f5870a;
                            }
                            return ap1Var;
                        } catch (Throwable th5) {
                            th = th5;
                            su2Var2 = su2Var;
                            su2Var2.close();
                            throw th;
                        }
                        su2Var = new su2(file);
                    } catch (IOException e) {
                        e = e;
                        r11 = file;
                        if (!r11.exists()) {
                            throw e;
                        }
                        r11.delete();
                        throw e;
                    }
                    file = new File(file3.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    hu2Var = r9;
                    th = th6;
                    hu2Var.mo11013g(null);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e2) {
            e = e2;
            r11 = c0515nv;
        }
    }

    @Override // p000.cb1
    public final void close() {
        this.f15221d.set(true);
        this.f15220c.mo240b();
    }
}
