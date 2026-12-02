package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cj4 implements lv7, hv7 {

    /* JADX INFO: renamed from: i */
    public final mv7 f4394i;

    /* JADX INFO: renamed from: j */
    public final jv7 f4395j;

    /* JADX INFO: renamed from: k */
    public final ye5 f4396k;

    public cj4(lv7 lv7Var, Map map, jv7 jv7Var) {
        mi3 mi3Var = new mi3(lv7Var, (byte) 23);
        we2 we2Var = nv7.f24455a;
        this.f4394i = new mv7(map, mi3Var);
        this.f4395j = jv7Var;
        ye5 ye5Var = hx7.f13446a;
        this.f4396k = new ye5();
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: a */
    public final kv7 mo205a(w73 w73Var, String str) {
        return this.f4394i.mo205a(w73Var, str);
    }

    @Override // p000.hv7
    /* JADX INFO: renamed from: b */
    public final void mo1770b(Object obj, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-858296452);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(bh1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(this) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            this.f4395j.mo1770b(obj, bh1Var, k93Var, i2 & 126);
            boolean zM6074h = k93Var.m6074h(this) | k93Var.m6074h(obj);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new sa3(this, obj, (byte) 23);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7542b(obj, (y73) objM6051Q, k93Var);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 14, i, this, obj, bh1Var);
        }
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: c */
    public final boolean mo206c(Object obj) {
        return this.f4394i.mo206c(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // p000.lv7
    /* JADX INFO: renamed from: d */
    public final Map mo207d() {
        ye5 ye5Var = this.f4396k;
        Object[] objArr = ye5Var.f41744b;
        long[] jArr = ye5Var.f41743a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            this.f4395j.mo1771f(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.f4394i.mo207d();
    }

    @Override // p000.lv7
    /* JADX INFO: renamed from: e */
    public final Object mo208e(String str) {
        return this.f4394i.mo208e(str);
    }

    @Override // p000.hv7
    /* JADX INFO: renamed from: f */
    public final void mo1771f(Object obj) {
        this.f4395j.mo1771f(obj);
    }
}
