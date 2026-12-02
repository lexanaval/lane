package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qz2 {

    /* JADX INFO: renamed from: b */
    public static final qz2 f29583b = new qz2();

    /* JADX INFO: renamed from: c */
    public static final qz2 f29584c = new qz2();

    /* JADX INFO: renamed from: d */
    public static final qz2 f29585d = new qz2();

    /* JADX INFO: renamed from: a */
    public final kf5 f29586a = new kf5(0, new sz2[16]);

    /* JADX INFO: renamed from: a */
    public static void m9038a(qz2 qz2Var) {
        qz2Var.getClass();
        if (qz2Var == f29583b) {
            fr2.m3619r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (qz2Var == f29584c) {
            fr2.m3619r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        kf5 kf5Var = qz2Var.f29586a;
        int i = kf5Var.f17778k;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = kf5Var.f17776i;
        for (int i2 = 0; i2 < i; i2++) {
            j32 j32Var = (sz2) objArr[i2];
            if (!((nb5) j32Var).f23501i.f23514v) {
                sy3.m9965b("visitChildren called on an unattached node");
            }
            kf5 kf5Var2 = new kf5(0, new nb5[16]);
            nb5 nb5Var = ((nb5) j32Var).f23501i;
            nb5 nb5Var2 = nb5Var.f23506n;
            if (nb5Var2 == null) {
                C0823w5.m11371f(kf5Var2, nb5Var);
            } else {
                kf5Var2.m6248b(nb5Var2);
            }
            while (true) {
                int i3 = kf5Var2.f17778k;
                if (i3 == 0) {
                    break;
                }
                nb5 nb5VarM11348K = (nb5) kf5Var2.m6257k(i3 - 1);
                if ((nb5VarM11348K.f23504l & 1024) == 0) {
                    C0823w5.m11371f(kf5Var2, nb5VarM11348K);
                } else {
                    while (nb5VarM11348K != null) {
                        if ((nb5VarM11348K.f23503k & 1024) != 0) {
                            kf5 kf5Var3 = null;
                            while (nb5VarM11348K != null) {
                                if (nb5VarM11348K instanceof zz2) {
                                    if (((zz2) nb5VarM11348K).m13187v1(7)) {
                                        break;
                                    }
                                } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                    int i4 = 0;
                                    for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                        if ((nb5Var3.f23503k & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                nb5VarM11348K = nb5Var3;
                                            } else {
                                                if (kf5Var3 == null) {
                                                    kf5Var3 = new kf5(0, new nb5[16]);
                                                }
                                                if (nb5VarM11348K != null) {
                                                    kf5Var3.m6248b(nb5VarM11348K);
                                                    nb5VarM11348K = null;
                                                }
                                                kf5Var3.m6248b(nb5Var3);
                                            }
                                        }
                                    }
                                    if (i4 != 1) {
                                    }
                                }
                                nb5VarM11348K = C0823w5.m11348K(kf5Var3);
                            }
                            break;
                        }
                        nb5VarM11348K = nb5VarM11348K.f23506n;
                    }
                }
            }
        }
    }
}
