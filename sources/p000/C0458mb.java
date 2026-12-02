package p000;

/* JADX INFO: renamed from: mb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0458mb implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f21132i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f21133j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f21134k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f21135l;

    public /* synthetic */ C0458mb(Object obj, long j, w73 w73Var, byte b) {
        this.f21132i = b;
        this.f21134k = obj;
        this.f21133j = j;
        this.f21135l = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f21132i;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f21133j;
        Object obj = this.f21135l;
        Object obj2 = this.f21134k;
        switch (b) {
            case 0:
                return Boolean.valueOf(((C0866xb) obj2).m12018h(j, (String) obj));
            case 1:
                ((y73) obj2).mo37c(Long.valueOf(j));
                ((w73) obj).mo240b();
                return dc9Var;
            case 2:
                zi2 zi2Var = (zi2) obj2;
                if (((Boolean) zi2Var.f43414i.mo37c((t07) obj)).booleanValue() && j == ((Number) zi2Var.f43420o.getValue()).longValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                wo6 wo6Var = (wo6) obj2;
                if (wo6Var.m11638Q(j, (String) obj) && !wo6Var.f39054b.f14301A) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                ca7 ca7Var = (ca7) obj2;
                w73 w73Var = (w73) obj;
                Object value = ca7Var.f3986f.getValue();
                r97 r97Var = value instanceof r97 ? (r97) value : null;
                m77 m77Var = r97Var != null ? r97Var.f30182a : null;
                v67 v67Var = (v67) ca7Var.f3989i.f32186i.getValue();
                p67 p67Var = v67Var.f36669g;
                if (p67Var != null && p67Var.f26879c == j) {
                    ca7Var.f3988h.m10633d();
                    if (v67Var.f36664b && m77Var != null) {
                        String str = m77Var.f20972a;
                        if (m77Var.f20981j && !nl8.m7654p0(str) && str.equals(p67Var.f26877a.f42175a.f37399g)) {
                            w73Var.mo240b();
                        }
                    }
                }
                return dc9Var;
            default:
                py2 py2Var = (py2) obj2;
                long jM5328h = (((iy5) obj).m5328h() - j) / 1000000;
                if (jM5328h < 0) {
                    jM5328h = 0;
                }
                long j2 = jM5328h - (((long) py2Var.f28125a) * 1550);
                long j3 = j2 >= 0 ? j2 : 0L;
                long j4 = j3 / 6200;
                if (j4 != py2Var.f28127c) {
                    py2Var.f28127c = j4;
                    py2Var.f28128d = py2Var.m8579c(j4);
                }
                oo9 oo9Var = (oo9) py2Var.f28128d;
                float f = (j3 % 6200) / oo9Var.f26026g;
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = (oo9Var.f26025f * f * 6.2831855f) + oo9Var.f26024e;
                float fM8198z = ov6.m8198z(f, 0.2f, 0.8f, f);
                double d = f2;
                float fSin = (oo9Var.f26023d * ((float) Math.sin(d))) + oo9Var.f26020a;
                oo9 oo9Var2 = (oo9) py2Var.f28128d;
                float f3 = oo9Var2.f26021b;
                float fM8174b = ov6.m8174b(oo9Var2.f26022c, f3, fM8198z, f3);
                float fM7751j = nv4.m7751j(f / 0.15f, 0.0f, 1.0f);
                float fM10159b = tc5.m10159b(fM7751j, 2.0f, 3.0f, fM7751j * fM7751j);
                float fM7751j2 = nv4.m7751j((1.0f - f) / 0.23f, 0.0f, 1.0f);
                return new po9(fSin, fM8174b, (3.0f - (fM7751j2 * 2.0f)) * fM7751j2 * fM7751j2 * fM10159b, ((float) Math.cos(d)) * 7.0f);
        }
    }

    public /* synthetic */ C0458mb(Object obj, Object obj2, long j, byte b) {
        this.f21132i = b;
        this.f21134k = obj;
        this.f21135l = obj2;
        this.f21133j = j;
    }
}
