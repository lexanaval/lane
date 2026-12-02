package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ge8 {

    /* JADX INFO: renamed from: a */
    public final y73 f10973a;

    /* JADX INFO: renamed from: b */
    public Object f10974b;

    /* JADX INFO: renamed from: c */
    public le5 f10975c;

    /* JADX INFO: renamed from: j */
    public boolean f10982j;

    /* JADX INFO: renamed from: k */
    public int f10983k;

    /* JADX INFO: renamed from: d */
    public int f10976d = -1;

    /* JADX INFO: renamed from: e */
    public final xe5 f10977e = i15.m4839i();

    /* JADX INFO: renamed from: f */
    public final xe5 f10978f = new xe5();

    /* JADX INFO: renamed from: g */
    public final ye5 f10979g = new ye5();

    /* JADX INFO: renamed from: h */
    public final kf5 f10980h = new kf5(0, new q42[16]);

    /* JADX INFO: renamed from: i */
    public final j93 f10981i = new j93(this, (byte) 1);

    /* JADX INFO: renamed from: l */
    public final xe5 f10984l = i15.m4839i();

    /* JADX INFO: renamed from: m */
    public final HashMap f10985m = new HashMap();

    public ge8(y73 y73Var) {
        this.f10973a = y73Var;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16451. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: a */
    public final boolean m4055a(java.util.Set r46) {
        /*
            Method dump skipped, instruction units count: 1645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ge8.m4055a(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[LOOP:0: B:14:0x0046->B:27:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e A[EDGE_INSN: B:36:0x008e->B:28:0x008e BREAK  A[LOOP:0: B:14:0x0046->B:27:0x008b], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m4056b(Object obj, int i, Object obj2, le5 le5Var) {
        int i2;
        if (this.f10983k <= 0) {
            int iM6778c = le5Var.m6778c(obj);
            if (iM6778c < 0) {
                iM6778c = ~iM6778c;
                i2 = -1;
            } else {
                i2 = le5Var.f19641c[iM6778c];
            }
            le5Var.f19640b[iM6778c] = obj;
            le5Var.f19641c[iM6778c] = i;
            if ((obj instanceof q42) && i2 != i) {
                p42 p42VarM8642i = ((q42) obj).m8642i();
                this.f10985m.put(obj, p42VarM8642i.f26800f);
                le5 le5Var2 = p42VarM8642i.f26799e;
                xe5 xe5Var = this.f10984l;
                i15.m4853w(xe5Var, obj);
                Object[] objArr = le5Var2.f19640b;
                long[] jArr = le5Var2.f19639a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    sg8 sg8Var = (sg8) objArr[(i3 << 3) + i5];
                                    if (sg8Var instanceof tg8) {
                                        ((tg8) sg8Var).m10304g(2);
                                    }
                                    i15.m4835e(xe5Var, sg8Var, obj);
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            }
            if (i2 == -1) {
                if (obj instanceof tg8) {
                    ((tg8) obj).m10304g(2);
                }
                i15.m4835e(this.f10977e, obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4057c(Object obj, Object obj2) {
        xe5 xe5Var = this.f10977e;
        i15.m4852v(xe5Var, obj2, obj);
        if (!(obj2 instanceof q42) || xe5Var.m12112c(obj2)) {
            return;
        }
        i15.m4853w(this.f10984l, obj2);
        this.f10985m.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa A[EDGE_INSN: B:49:0x00aa->B:30:0x00aa BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final void m4058d(xs5 xs5Var) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        xe5 xe5Var = this.f10978f;
        long[] jArr3 = xe5Var.f40200a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j3 = jArr3[i2];
            char c2 = 7;
            long j4 = -9187201950435737472L;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j3 & 255) < 128) {
                        int i6 = (i2 << 3) + i5;
                        c = c2;
                        Object obj = xe5Var.f40201b[i6];
                        j2 = j4;
                        le5 le5Var = (le5) xe5Var.f40202c[i6];
                        Boolean bool = (Boolean) xs5Var.mo37c(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = le5Var.f19640b;
                            int[] iArr = le5Var.f19641c;
                            long[] jArr4 = le5Var.f19639a;
                            int i7 = i3;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j3;
                                int i8 = 0;
                                while (true) {
                                    long j5 = jArr4[i8];
                                    long[] jArr5 = jArr4;
                                    if ((((~j5) << c) & j5 & j2) != j2) {
                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                        for (int i10 = 0; i10 < i9; i10++) {
                                            if ((j5 & 255) < 128) {
                                                int i11 = (i8 << 3) + i10;
                                                Object obj2 = objArr[i11];
                                                int i12 = iArr[i11];
                                                m4057c(obj, obj2);
                                            }
                                            j5 >>= i7;
                                        }
                                        if (i9 != i7) {
                                            break;
                                        }
                                        if (i8 != length2) {
                                            break;
                                        }
                                        i8++;
                                        jArr4 = jArr5;
                                        i7 = 8;
                                    } else if (i8 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i8++;
                                        jArr4 = jArr5;
                                        i7 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j3;
                            }
                        } else {
                            jArr2 = jArr3;
                            j = j3;
                        }
                        if (bool.booleanValue()) {
                            xe5Var.m12121l(i6);
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr3;
                        j = j3;
                        c = c2;
                        j2 = j4;
                        i = i3;
                    }
                    i5++;
                    i3 = i;
                    j3 = j >> i;
                    c2 = c;
                    j4 = j2;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i4 != i3) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            jArr3 = jArr;
        }
    }
}
