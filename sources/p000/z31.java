package p000;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z31 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42780i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f42781j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f42782k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f42783l;

    public /* synthetic */ z31(long j, bk7 bk7Var, WritableByteChannel writableByteChannel) {
        this.f42781j = j;
        this.f42782k = bk7Var;
        this.f42783l = writableByteChannel;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object value;
        v67 v67Var;
        p67 p67Var;
        vp0 vp0Var;
        ij0 ij0Var;
        long j;
        byte b = this.f42780i;
        int i = 0;
        long j2 = this.f42781j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f42783l;
        Object obj3 = this.f42782k;
        switch (b) {
            case 0:
                bk7 bk7Var = (bk7) obj3;
                WritableByteChannel writableByteChannel = (WritableByteChannel) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                byteBuffer.getClass();
                long j3 = j2 - bk7Var.f2804i;
                if (j3 < byteBuffer.remaining()) {
                    int iLimit = byteBuffer.limit();
                    byteBuffer.limit(byteBuffer.position() + ((int) j3));
                    while (byteBuffer.hasRemaining()) {
                        writableByteChannel.write(byteBuffer);
                    }
                    byteBuffer.limit(iLimit);
                    bk7Var.f2804i += j3;
                } else {
                    long jWrite = 0;
                    while (byteBuffer.hasRemaining()) {
                        jWrite += (long) writableByteChannel.write(byteBuffer);
                    }
                    bk7Var.f2804i += jWrite;
                }
                return dc9Var;
            case 1:
                ao4 ao4Var = (ao4) obj;
                ao4Var.getClass();
                ao4Var.m520a((v80) obj3, (y80) obj2, j2);
                return dc9Var;
            case 2:
                ca7 ca7Var = (ca7) obj3;
                hy5 hy5Var = (hy5) obj2;
                ((String) obj).getClass();
                p67 p67Var2 = ((v67) ca7Var.f3989i.f32186i.getValue()).f36669g;
                if (p67Var2 != null && p67Var2.f26879c == j2) {
                    u67 u67Var = ca7Var.f3988h;
                    mg8 mg8Var = u67Var.f35198g;
                    p67 p67Var3 = ((v67) mg8Var.getValue()).f36669g;
                    if (p67Var3 != null && p67Var3.f26879c == j2) {
                        p67 p67Var4 = ((v67) mg8Var.getValue()).f36669g;
                        if (p67Var4 != null && (vp0Var = p67Var4.f26877a.f42175a) != null && (ij0Var = vp0Var.f37402j) != null) {
                        }
                        do {
                            value = mg8Var.getValue();
                            v67Var = (v67) value;
                            p67Var = v67Var.f36669g;
                        } while (!mg8Var.m7179k(value, v67.m10959a(v67Var, null, false, false, false, null, p67Var != null ? p67.m8316a(p67Var, null, null, null, jd4.m5641b(mc4.f21521V2, new Object[0]), 31) : null, null, 191)));
                    }
                    hy5Var.m4728i(hy5Var.m4727h() + 1);
                }
                return dc9Var;
            case 3:
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7146Y(md2Var, this.f42781j, 0L, 0L, 0.0f, null, null, 126);
                int size = arrayList.size();
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    p07 p07Var = (p07) obj4;
                    oa1 oa1VarMo194y0 = md2Var.mo194y0();
                    long jM7889E = oa1VarMo194y0.m7889E();
                    oa1VarMo194y0.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y0.f25076j).m2128u(p07Var.f26556a, p07Var.f26558c, p07Var.f26559d);
                        try {
                            try {
                                j = jM7889E;
                                try {
                                    md2.m7151m(md2Var, p07Var.f26560e, p07Var.f26557b, p07Var.f26556a, null, 120);
                                    ov6.m8194v(oa1VarMo194y0, j);
                                } catch (Throwable th) {
                                    th = th;
                                    ov6.m8194v(oa1VarMo194y0, j);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = jM7889E;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j = jM7889E;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j = jM7889E;
                    }
                }
                Iterator it = arrayList2.iterator();
                if (!it.hasNext()) {
                    return dc9Var;
                }
                if (it.next() != null) {
                    px7.m8567c();
                    return null;
                }
                md2Var.mo194y0().m7923v();
                throw null;
            default:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                return u41Var.m10604c(new oe8(m15.m7057r(u41Var.f35073i.mo4499h(), this.f42781j, (List) obj3, (List) obj2), (byte) 1));
        }
    }

    public /* synthetic */ z31(long j, ArrayList arrayList, ArrayList arrayList2, C0617qm c0617qm) {
        this.f42781j = j;
        this.f42782k = arrayList;
        this.f42783l = arrayList2;
    }

    public /* synthetic */ z31(long j, List list, List list2, float f) {
        this.f42781j = j;
        this.f42782k = list;
        this.f42783l = list2;
    }

    public /* synthetic */ z31(v80 v80Var, y80 y80Var, long j) {
        this.f42782k = v80Var;
        this.f42783l = y80Var;
        this.f42781j = j;
    }

    public /* synthetic */ z31(ca7 ca7Var, long j, hy5 hy5Var) {
        this.f42782k = ca7Var;
        this.f42781j = j;
        this.f42783l = hy5Var;
    }
}
