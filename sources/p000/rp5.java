package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rp5 {

    /* JADX INFO: renamed from: a */
    public final is7 f30915a;

    /* JADX INFO: renamed from: b */
    public final ts7 f30916b;

    /* JADX INFO: renamed from: c */
    public final d54 f30917c;

    /* JADX INFO: renamed from: d */
    public final se7 f30918d;

    /* JADX INFO: renamed from: e */
    public final g84 f30919e;

    /* JADX INFO: renamed from: f */
    public final mg8 f30920f = a25.m51e(0L);

    public rp5(is7 is7Var, ts7 ts7Var, d54 d54Var, se7 se7Var, g84 g84Var) {
        this.f30915a = is7Var;
        this.f30916b = ts7Var;
        this.f30917c = d54Var;
        this.f30918d = se7Var;
        this.f30919e = g84Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m9375a(j39 j39Var, nn1 nn1Var) {
        pp5 pp5Var;
        t07 t07Var;
        Object nq7Var;
        if (nn1Var instanceof pp5) {
            pp5Var = (pp5) nn1Var;
            int i = pp5Var.f27658o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pp5Var.f27658o = i - Integer.MIN_VALUE;
            } else {
                pp5Var = new pp5(this, nn1Var);
            }
        } else {
            pp5Var = new pp5(this, nn1Var);
        }
        qo1 qo1Var = pp5Var.f27540j;
        Object obj = pp5Var.f27656m;
        int i2 = pp5Var.f27658o;
        sk5 sk5Var = sk5.f32500i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                qo1Var.getClass();
                b04.m782t(qo1Var);
                t07 t07Var2 = (t07) this.f30918d.f32186i.getValue();
                if (!m9378d(t07Var2)) {
                    return new nq7(sk5Var);
                }
                try {
                    d54 d54Var = this.f30917c;
                    String str = lq4.m6950j(j39Var).f31527b;
                    pp5Var.f27655l = t07Var2;
                    pp5Var.f27658o = 1;
                    Object objMo5o = d54Var.mo5o(str, pp5Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objMo5o == ap1Var) {
                        return ap1Var;
                    }
                    obj = objMo5o;
                    t07Var = t07Var2;
                } catch (Exception e) {
                    e = e;
                    t07Var = t07Var2;
                    nq7Var = new nq7(new tk5(e));
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t07Var = pp5Var.f27655l;
                try {
                    yy4.m12769w(obj);
                } catch (Exception e2) {
                    e = e2;
                    nq7Var = new nq7(new tk5(e));
                }
            }
            nq7Var = (qq7) obj;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            return !m9378d(t07Var) ? new nq7(sk5Var) : nq7Var;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9376b() {
        mg8 mg8Var;
        Object value;
        do {
            mg8Var = this.f30920f;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, Long.valueOf(((Number) value).longValue() + 1)));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021e A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:101:0x022d  */
    /* JADX WARN: Code duplicated, block: B:106:0x023a  */
    /* JADX WARN: Code duplicated, block: B:107:0x023c A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0262 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0268 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:117:0x027b A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0293 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0298  */
    /* JADX WARN: Code duplicated, block: B:137:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0127 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0136 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013c A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x019e A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ad A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c4 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e8 A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:98:0x020c A[Catch: Exception -> 0x02b2, CancellationException -> 0x02d2, TryCatch #2 {CancellationException -> 0x02d2, Exception -> 0x02b2, blocks: (B:14:0x003e, B:64:0x0157, B:66:0x015f, B:68:0x016b, B:70:0x0171, B:55:0x0121, B:57:0x0127, B:59:0x0136, B:61:0x013c, B:82:0x019e, B:83:0x01a7, B:85:0x01ad, B:86:0x01be, B:88:0x01c4, B:90:0x01d3, B:91:0x01d7, B:93:0x01e8, B:95:0x01fc, B:96:0x0200, B:98:0x020c, B:100:0x021e, B:103:0x0230, B:104:0x0234, B:109:0x024f, B:107:0x023c, B:110:0x0254, B:112:0x0262, B:114:0x0268, B:115:0x0275, B:117:0x027b, B:119:0x0293, B:122:0x029b, B:123:0x029f, B:72:0x017d, B:73:0x0181, B:75:0x0185, B:78:0x0192, B:80:0x0198, B:81:0x019d, B:19:0x004d, B:38:0x00ac, B:40:0x00ba, B:42:0x00c0, B:43:0x00ce, B:45:0x00d4, B:46:0x00e0, B:48:0x00eb, B:50:0x00ff, B:52:0x0107, B:53:0x010b, B:54:0x010f, B:22:0x0053, B:32:0x0087, B:34:0x0096, B:36:0x009c, B:28:0x0077, B:30:0x007b, B:125:0x02aa, B:126:0x02b1), top: B:135:0x002a }] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
    
        if (r3 != r11) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0154, code lost:
    
        if (r3 == r11) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x02bb: INVOKE (r1 I:boolean) = (r1v0 ?? I:rp5), (r13 I:t07) VIRTUAL call: rp5.d(t07):boolean A[MD:(t07):boolean (m)] (LINE:700), block:B:128:0x02b3 */
    /* JADX WARN: Type inference failed for: r13v0, types: [t07] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0154 -> B:64:0x0157). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m9377c(p000.nn1 r21) {
        /*
            Method dump skipped, instruction units count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.rp5.m9377c(nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9378d(t07 t07Var) {
        return (t07Var == null || nl8.m7654p0(t07Var.f33184a) || nl8.m7654p0(t07Var.f33186c) || t07Var.f33185b != ((Number) this.f30919e.mo240b()).longValue() || !z14.m12812k(this.f30918d.f32186i.getValue(), t07Var)) ? false : true;
    }
}
