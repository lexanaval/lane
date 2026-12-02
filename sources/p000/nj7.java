package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nj7 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public ArrayList f23939m;

    /* JADX INFO: renamed from: n */
    public ArrayList f23940n;

    /* JADX INFO: renamed from: o */
    public ArrayList f23941o;

    /* JADX INFO: renamed from: p */
    public ye5 f23942p;

    /* JADX INFO: renamed from: q */
    public ye5 f23943q;

    /* JADX INFO: renamed from: r */
    public ye5 f23944r;

    /* JADX INFO: renamed from: s */
    public ix7 f23945s;

    /* JADX INFO: renamed from: t */
    public ye5 f23946t;

    /* JADX INFO: renamed from: u */
    public byte f23947u;

    /* JADX INFO: renamed from: v */
    public /* synthetic */ C0733tq f23948v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ oj7 f23949w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj7(oj7 oj7Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f23949w = oj7Var;
    }

    /* JADX INFO: renamed from: A */
    public static final void m7591A(ArrayList arrayList, oj7 oj7Var) {
        arrayList.clear();
        synchronized (oj7Var.f25572c) {
            ArrayList arrayList2 = oj7Var.f25580k;
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                arrayList.add((ad5) arrayList2.get(i));
            }
            oj7Var.f25580k.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0072 A[Catch: all -> 0x0102, LOOP:1: B:11:0x003c->B:21:0x0072, LOOP_END, TryCatch #0 {, blocks: (B:4:0x000b, B:7:0x001a, B:8:0x0029, B:11:0x003c, B:13:0x004d, B:15:0x0057, B:17:0x005d, B:18:0x006a, B:23:0x007d, B:26:0x008a, B:28:0x0095, B:30:0x009f, B:32:0x00a5, B:33:0x00af, B:36:0x00b7, B:37:0x00ba, B:40:0x00ca, B:42:0x00d5, B:44:0x00df, B:46:0x00e5, B:47:0x00f2, B:50:0x00fa, B:51:0x00fd, B:21:0x0072), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 A[Catch: all -> 0x0102, LOOP:3: B:26:0x008a->B:36:0x00b7, LOOP_END, TryCatch #0 {, blocks: (B:4:0x000b, B:7:0x001a, B:8:0x0029, B:11:0x003c, B:13:0x004d, B:15:0x0057, B:17:0x005d, B:18:0x006a, B:23:0x007d, B:26:0x008a, B:28:0x0095, B:30:0x009f, B:32:0x00a5, B:33:0x00af, B:36:0x00b7, B:37:0x00ba, B:40:0x00ca, B:42:0x00d5, B:44:0x00df, B:46:0x00e5, B:47:0x00f2, B:50:0x00fa, B:51:0x00fd, B:21:0x0072), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa A[Catch: all -> 0x0102, LOOP:5: B:40:0x00ca->B:50:0x00fa, LOOP_END, TryCatch #0 {, blocks: (B:4:0x000b, B:7:0x001a, B:8:0x0029, B:11:0x003c, B:13:0x004d, B:15:0x0057, B:17:0x005d, B:18:0x006a, B:23:0x007d, B:26:0x008a, B:28:0x0095, B:30:0x009f, B:32:0x00a5, B:33:0x00af, B:36:0x00b7, B:37:0x00ba, B:40:0x00ca, B:42:0x00d5, B:44:0x00df, B:46:0x00e5, B:47:0x00f2, B:50:0x00fa, B:51:0x00fd, B:21:0x0072), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[EDGE_INSN: B:61:0x007d->B:23:0x007d BREAK  A[LOOP:1: B:11:0x003c->B:21:0x0072], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba A[EDGE_INSN: B:66:0x00ba->B:37:0x00ba BREAK  A[LOOP:3: B:26:0x008a->B:36:0x00b7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd A[EDGE_INSN: B:71:0x00fd->B:51:0x00fd BREAK  A[LOOP:5: B:40:0x00ca->B:50:0x00fa], SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public static final void m7592y(oj7 oj7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ye5 ye5Var, ye5 ye5Var2, ye5 ye5Var3, ye5 ye5Var4) {
        char c;
        long j;
        long j2;
        synchronized (oj7Var.f25572c) {
            arrayList.clear();
            arrayList2.clear();
            int size = arrayList3.size();
            for (int i = 0; i < size; i++) {
                hj1 hj1Var = (hj1) arrayList3.get(i);
                hj1Var.m4541a();
                oj7Var.m8057L(hj1Var);
            }
            arrayList3.clear();
            Object[] objArr = ye5Var.f41744b;
            long[] jArr = ye5Var.f41743a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                j = 255;
                while (true) {
                    long j3 = jArr[i2];
                    c = 7;
                    j2 = -9187201950435737472L;
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((j3 & 255) < 128) {
                                hj1 hj1Var2 = (hj1) objArr[(i2 << 3) + i4];
                                hj1Var2.m4541a();
                                oj7Var.m8057L(hj1Var2);
                            }
                            j3 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            } else {
                c = 7;
                j = 255;
                j2 = -9187201950435737472L;
            }
            ye5Var.m12611b();
            Object[] objArr2 = ye5Var2.f41744b;
            long[] jArr2 = ye5Var2.f41743a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i5 = 0;
                while (true) {
                    long j4 = jArr2[i5];
                    if ((((~j4) << c) & j4 & j2) == j2) {
                        if (i5 != length2) {
                            break;
                            break;
                        }
                        i5++;
                    } else {
                        int i6 = 8 - ((~(i5 - length2)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((j4 & j) < 128) {
                                ((hj1) objArr2[(i5 << 3) + i7]).m4547g();
                            }
                            j4 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        } else if (i5 != length2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
            ye5Var2.m12611b();
            ye5Var3.m12611b();
            Object[] objArr3 = ye5Var4.f41744b;
            long[] jArr3 = ye5Var4.f41743a;
            int length3 = jArr3.length - 2;
            if (length3 >= 0) {
                int i8 = 0;
                while (true) {
                    long j5 = jArr3[i8];
                    if ((((~j5) << c) & j5 & j2) == j2) {
                        if (i8 != length3) {
                            break;
                            break;
                        }
                        i8++;
                    } else {
                        int i9 = 8 - ((~(i8 - length3)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((j5 & j) < 128) {
                                hj1 hj1Var3 = (hj1) objArr3[(i8 << 3) + i10];
                                hj1Var3.m4541a();
                                oj7Var.m8057L(hj1Var3);
                            }
                            j5 >>= 8;
                        }
                        if (i9 != 8) {
                            break;
                        } else if (i8 != length3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
            }
            ye5Var4.m12611b();
        }
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        nj7 nj7Var = new nj7(this.f23949w, (nn1) obj3);
        nj7Var.f23948v = (C0733tq) obj2;
        nj7Var.mo7w(dc9.f5870a);
        return ap1.f1423i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0096 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ca A[Catch: all -> 0x00e0, TRY_LEAVE, TryCatch #0 {, blocks: (B:19:0x00c2, B:22:0x00ca), top: B:60:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:41:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x011a -> B:42:0x0122). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01cd -> B:12:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nj7.mo7w(java.lang.Object):java.lang.Object");
    }
}
