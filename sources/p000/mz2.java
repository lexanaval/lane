package p000;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mz2 implements kz2 {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f23027a;

    /* JADX INFO: renamed from: b */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f23028b;

    /* JADX INFO: renamed from: d */
    public final iz2 f23030d;

    /* JADX INFO: renamed from: f */
    public ie5 f23032f;

    /* JADX INFO: renamed from: h */
    public zz2 f23034h;

    /* JADX INFO: renamed from: c */
    public final zz2 f23029c = new zz2(2, null, 14);

    /* JADX INFO: renamed from: e */
    public final lz2 f23031e = new lz2(this);

    /* JADX INFO: renamed from: g */
    public final pe5 f23033g = new pe5(1);

    public mz2(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2) {
        this.f23027a = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f23028b = viewTreeObserverOnGlobalLayoutListenerC0429lj2;
        this.f23030d = new iz2(this, viewTreeObserverOnGlobalLayoutListenerC0429lj2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7371b(boolean z) {
        C0288hp c0288hp;
        if (m7376g() != null) {
            zz2 zz2VarM7376g = m7376g();
            m7379j(null);
            if (zz2VarM7376g != null) {
                uz2 uz2Var = uz2.f36305i;
                uz2 uz2Var2 = uz2.f36307k;
                zz2VarM7376g.m13180o1(uz2Var, uz2Var2);
                if (!zz2VarM7376g.f23501i.f23514v) {
                    sy3.m9965b("visitAncestors called on an unattached node");
                }
                nb5 nb5Var = zz2VarM7376g.f23501i.f23505m;
                te4 te4VarM11355R = C0823w5.m11355R(zz2VarM7376g);
                while (te4VarM11355R != null) {
                    if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 1024) != 0) {
                        while (nb5Var != null) {
                            if ((nb5Var.f23503k & 1024) != 0) {
                                nb5 nb5VarM11348K = nb5Var;
                                kf5 kf5Var = null;
                                while (nb5VarM11348K != null) {
                                    if (nb5VarM11348K instanceof zz2) {
                                        ((zz2) nb5VarM11348K).m13180o1(uz2.f36306j, uz2Var2);
                                    } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                        int i = 0;
                                        for (nb5 nb5Var2 = ((k32) nb5VarM11348K).f17225x; nb5Var2 != null; nb5Var2 = nb5Var2.f23506n) {
                                            if ((nb5Var2.f23503k & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    nb5VarM11348K = nb5Var2;
                                                } else {
                                                    if (kf5Var == null) {
                                                        kf5Var = new kf5(0, new nb5[16]);
                                                    }
                                                    if (nb5VarM11348K != null) {
                                                        kf5Var.m6248b(nb5VarM11348K);
                                                        nb5VarM11348K = null;
                                                    }
                                                    kf5Var.m6248b(nb5Var2);
                                                }
                                            }
                                        }
                                        if (i != 1) {
                                        }
                                    }
                                    nb5VarM11348K = C0823w5.m11348K(kf5Var);
                                }
                            }
                            nb5Var = nb5Var.f23505m;
                        }
                    }
                    te4VarM11355R = te4VarM11355R.m10252u();
                    nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7372c(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = C0823w5.m11344G(this.f23029c, i).ordinal()) == 0) {
            m7371b(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                fr2.m3615n();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            m7373d();
        }
        return z3;
    }

    /* JADX INFO: renamed from: d */
    public final void m7373d() {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f23027a;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj.isFocused() || viewTreeObserverOnGlobalLayoutListenerC0429lj.hasFocus()) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj.clearFocus();
        } else if (viewTreeObserverOnGlobalLayoutListenerC0429lj.hasFocus()) {
            View viewFindFocus = viewTreeObserverOnGlobalLayoutListenerC0429lj.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            viewTreeObserverOnGlobalLayoutListenerC0429lj.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0172 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0182 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0187  */
    /* JADX WARN: Code duplicated, block: B:308:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x00f6 A[EDGE_INSN: B:309:0x00f6->B:80:0x00f6 BREAK  A[LOOP:11: B:43:0x0089->B:311:0x0089, LOOP_LABEL: LOOP:11: B:43:0x0089->B:311:0x0089], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x017e A[EDGE_INSN: B:328:0x017e->B:124:0x017e BREAK  A[LOOP:15: B:87:0x0111->B:332:0x0111, LOOP_LABEL: LOOP:15: B:87:0x0111->B:332:0x0111], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x017b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0164 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0097 A[ADDED_TO_REGION, LOOP:12: B:46:0x0097->B:72:0x00e1, LOOP_START, PHI: r5
  0x0097: PHI (r5v30 nb5) = (r5v24 nb5), (r5v31 nb5) binds: [B:45:0x0095, B:72:0x00e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0099 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fa A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0100 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0106 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0113 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x011f A[ADDED_TO_REGION, LOOP:16: B:90:0x011f->B:116:0x0169, LOOP_START, PHI: r12
  0x011f: PHI (r12v14 nb5) = (r12v8 nb5), (r12v15 nb5) binds: [B:89:0x011d, B:116:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x012b A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x012f A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0135 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:3:0x0007, B:5:0x000e, B:6:0x0017, B:8:0x0023, B:10:0x0027, B:11:0x002f, B:20:0x0046, B:23:0x0051, B:25:0x0057, B:26:0x005c, B:29:0x0065, B:31:0x0069, B:33:0x006f, B:129:0x018a, B:131:0x0190, B:132:0x0193, B:134:0x019e, B:137:0x01ac, B:141:0x01b6, B:144:0x01bc, B:145:0x01c1, B:148:0x01c9, B:150:0x01cf, B:152:0x01d3, B:154:0x01db, B:156:0x01e1, B:160:0x01e9, B:162:0x01f2, B:163:0x01f6, B:164:0x01f9, B:166:0x01fe, B:167:0x0203, B:168:0x0206, B:170:0x020c, B:172:0x0210, B:175:0x0219, B:177:0x0221, B:181:0x0233, B:183:0x0238, B:185:0x023c, B:206:0x027b, B:188:0x0246, B:190:0x024c, B:192:0x0250, B:194:0x0258, B:196:0x025e, B:200:0x0266, B:202:0x026f, B:203:0x0273, B:204:0x0276, B:207:0x0280, B:209:0x028c, B:211:0x0291, B:213:0x0295, B:234:0x02d3, B:216:0x029e, B:218:0x02a4, B:220:0x02a8, B:222:0x02b0, B:224:0x02b6, B:228:0x02be, B:230:0x02c7, B:231:0x02cb, B:232:0x02ce, B:236:0x02da, B:238:0x02e1, B:39:0x007a, B:41:0x0080, B:42:0x0083, B:44:0x008b, B:47:0x0099, B:51:0x00a3, B:53:0x00a7, B:55:0x00ad, B:57:0x00b1, B:59:0x00b9, B:61:0x00bf, B:65:0x00c7, B:67:0x00d0, B:68:0x00d4, B:69:0x00d7, B:71:0x00dc, B:80:0x00f6, B:82:0x00fa, B:72:0x00e1, B:73:0x00e4, B:75:0x00ea, B:77:0x00ee, B:83:0x0100, B:85:0x0106, B:86:0x0109, B:88:0x0113, B:91:0x0121, B:95:0x012b, B:97:0x012f, B:99:0x0135, B:101:0x0139, B:103:0x0141, B:105:0x0147, B:109:0x014f, B:111:0x0158, B:112:0x015c, B:113:0x015f, B:115:0x0164, B:124:0x017e, B:126:0x0182, B:116:0x0169, B:117:0x016c, B:119:0x0172, B:121:0x0176, B:13:0x0035, B:15:0x0039, B:17:0x003f, B:19:0x0043), top: B:248:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [kf5] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [nb5] */
    /* JADX WARN: Type inference failed for: r12v25, types: [nb5] */
    /* JADX WARN: Type inference failed for: r12v29, types: [nb5] */
    /* JADX WARN: Type inference failed for: r12v30, types: [nb5] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [nb5] */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44, types: [nb5] */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [kf5] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [kf5] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [nb5] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [nb5] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v5, types: [kf5] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [kf5] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: e */
    public final boolean m7374e(KeyEvent keyEvent, w73 w73Var) {
        nb5 nb5Var;
        te4 te4VarM11355R;
        ?? M11348K;
        j32 j32Var;
        nb5 nb5Var2;
        C0288hp c0288hp;
        ?? kf5Var;
        nb5 nb5Var3;
        te4 te4VarM11355R2;
        ?? M11348K2;
        j32 j32Var2;
        C0288hp c0288hp2;
        ?? kf5Var2;
        int size;
        C0288hp c0288hp3;
        boolean z;
        zz2 zz2Var = this.f23029c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.f23030d.f15405e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
            } else {
                long jM2466H = ds7.m2466H(keyEvent);
                int iM2468J = ds7.m2468J(keyEvent);
                if (iM2468J == 2) {
                    ie5 ie5Var = this.f23032f;
                    if (ie5Var == null) {
                        ie5Var = new ie5(3);
                        this.f23032f = ie5Var;
                    }
                    ie5Var.m5047d(jM2466H);
                } else if (iM2468J == 1) {
                    ie5 ie5Var2 = this.f23032f;
                    if (ie5Var2 != null && ie5Var2.m5044a(jM2466H)) {
                        ie5 ie5Var3 = this.f23032f;
                        if (ie5Var3 != null) {
                            ie5Var3.m5048e(jM2466H);
                        }
                    }
                }
                zz2 zz2VarM6469q = l14.m6469q(zz2Var);
                if (zz2VarM6469q != null) {
                    if (!zz2VarM6469q.f23501i.f23514v) {
                        sy3.m9965b("visitLocalDescendants called on an unattached node");
                    }
                    nb5 nb5Var4 = zz2VarM6469q.f23501i;
                    if ((nb5Var4.f23504l & 9216) != 0) {
                        nb5Var2 = null;
                        while (true) {
                            nb5Var4 = nb5Var4.f23506n;
                            if (nb5Var4 == null) {
                                break;
                            }
                            int i = nb5Var4.f23503k;
                            if ((i & 9216) != 0) {
                                if ((i & 1024) != 0) {
                                    break;
                                }
                                nb5Var2 = nb5Var4;
                            }
                        }
                    } else {
                        nb5Var2 = null;
                    }
                    if (nb5Var2 == null) {
                        if (zz2VarM6469q == null) {
                            if (!zz2Var.f23501i.f23514v) {
                                sy3.m9965b("visitAncestors called on an unattached node");
                            }
                            nb5Var = zz2Var.f23501i.f23505m;
                            te4VarM11355R = C0823w5.m11355R(zz2Var);
                            loop15: while (true) {
                                if (te4VarM11355R != null) {
                                    M11348K = 0;
                                    break;
                                }
                                if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 8192) != 0) {
                                    while (nb5Var != null) {
                                        if ((nb5Var.f23503k & 8192) != 0) {
                                            M11348K = nb5Var;
                                            kf5Var = 0;
                                            while (M11348K != 0) {
                                                if (!(M11348K instanceof n74)) {
                                                    break loop15;
                                                    break loop15;
                                                }
                                                if ((M11348K.f23503k & 8192) == 0) {
                                                }
                                                M11348K = C0823w5.m11348K(kf5Var);
                                            }
                                        }
                                        nb5Var = nb5Var.f23505m;
                                    }
                                }
                                te4VarM11355R = te4VarM11355R.m10252u();
                                if (te4VarM11355R != null) {
                                }
                            }
                            j32Var = (n74) M11348K;
                            if (j32Var != null) {
                                nb5Var2 = ((nb5) j32Var).f23501i;
                            } else {
                                nb5Var2 = null;
                            }
                        } else {
                            if (!zz2VarM6469q.f23501i.f23514v) {
                                sy3.m9965b("visitAncestors called on an unattached node");
                            }
                            nb5Var3 = zz2VarM6469q.f23501i;
                            te4VarM11355R2 = C0823w5.m11355R(zz2VarM6469q);
                            loop11: while (true) {
                                if (te4VarM11355R2 != null) {
                                    M11348K2 = 0;
                                    break;
                                }
                                if ((((nb5) te4VarM11355R2.f33828N.f13144g).f23504l & 8192) != 0) {
                                    while (nb5Var3 != null) {
                                        if ((nb5Var3.f23503k & 8192) != 0) {
                                            kf5Var2 = 0;
                                            M11348K2 = nb5Var3;
                                            while (M11348K2 != 0) {
                                                if (!(M11348K2 instanceof n74)) {
                                                    break loop11;
                                                    break loop11;
                                                }
                                                if ((M11348K2.f23503k & 8192) == 0) {
                                                }
                                                M11348K2 = C0823w5.m11348K(kf5Var2);
                                            }
                                        }
                                        nb5Var3 = nb5Var3.f23505m;
                                    }
                                }
                                te4VarM11355R2 = te4VarM11355R2.m10252u();
                                if (te4VarM11355R2 != null) {
                                }
                            }
                            j32Var2 = (n74) M11348K2;
                            if (j32Var2 != null) {
                                nb5Var2 = ((nb5) j32Var2).f23501i;
                            } else {
                                if (!zz2Var.f23501i.f23514v) {
                                    sy3.m9965b("visitAncestors called on an unattached node");
                                }
                                nb5Var = zz2Var.f23501i.f23505m;
                                te4VarM11355R = C0823w5.m11355R(zz2Var);
                                loop15: while (true) {
                                    if (te4VarM11355R != null) {
                                        M11348K = 0;
                                        break;
                                    }
                                    if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 8192) != 0) {
                                        while (nb5Var != null) {
                                            if ((nb5Var.f23503k & 8192) != 0) {
                                                M11348K = nb5Var;
                                                kf5Var = 0;
                                                while (M11348K != 0) {
                                                    if (!(M11348K instanceof n74)) {
                                                        break loop15;
                                                        break loop15;
                                                    }
                                                    if ((M11348K.f23503k & 8192) == 0) {
                                                    }
                                                    M11348K = C0823w5.m11348K(kf5Var);
                                                }
                                            }
                                            nb5Var = nb5Var.f23505m;
                                        }
                                    }
                                    te4VarM11355R = te4VarM11355R.m10252u();
                                    if (te4VarM11355R != null) {
                                    }
                                }
                                j32Var = (n74) M11348K;
                                if (j32Var != null) {
                                    nb5Var2 = ((nb5) j32Var).f23501i;
                                } else {
                                    nb5Var2 = null;
                                }
                            }
                        }
                    }
                } else if (zz2VarM6469q == null) {
                    if (!zz2Var.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5Var = zz2Var.f23501i.f23505m;
                    te4VarM11355R = C0823w5.m11355R(zz2Var);
                    loop15: while (true) {
                        if (te4VarM11355R != null) {
                            M11348K = 0;
                            break;
                        }
                        if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 8192) != 0) {
                            while (nb5Var != null) {
                                if ((nb5Var.f23503k & 8192) != 0) {
                                    M11348K = nb5Var;
                                    kf5Var = 0;
                                    while (M11348K != 0) {
                                        if (!(M11348K instanceof n74)) {
                                            break loop15;
                                        }
                                        if ((M11348K.f23503k & 8192) == 0 && (M11348K instanceof k32)) {
                                            nb5 nb5Var5 = ((k32) M11348K).f17225x;
                                            int i2 = 0;
                                            M11348K = M11348K;
                                            kf5Var = kf5Var;
                                            while (nb5Var5 != null) {
                                                if ((nb5Var5.f23503k & 8192) != 0) {
                                                    i2++;
                                                    kf5Var = kf5Var;
                                                    if (i2 == 1) {
                                                        M11348K = nb5Var5;
                                                    } else {
                                                        if (kf5Var == 0) {
                                                            kf5Var = new kf5(0, new nb5[16]);
                                                        }
                                                        if (M11348K != 0) {
                                                            kf5Var.m6248b(M11348K);
                                                            M11348K = 0;
                                                        }
                                                        kf5Var.m6248b(nb5Var5);
                                                    }
                                                }
                                                nb5Var5 = nb5Var5.f23506n;
                                                M11348K = M11348K;
                                                kf5Var = kf5Var;
                                            }
                                            if (i2 != 1) {
                                            }
                                        }
                                        M11348K = C0823w5.m11348K(kf5Var);
                                    }
                                }
                                nb5Var = nb5Var.f23505m;
                            }
                        }
                        te4VarM11355R = te4VarM11355R.m10252u();
                        nb5Var = (te4VarM11355R != null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                    }
                    j32Var = (n74) M11348K;
                    if (j32Var != null) {
                        nb5Var2 = ((nb5) j32Var).f23501i;
                    } else {
                        nb5Var2 = null;
                    }
                } else {
                    if (!zz2VarM6469q.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5Var3 = zz2VarM6469q.f23501i;
                    te4VarM11355R2 = C0823w5.m11355R(zz2VarM6469q);
                    loop11: while (true) {
                        if (te4VarM11355R2 != null) {
                            M11348K2 = 0;
                            break;
                        }
                        if ((((nb5) te4VarM11355R2.f33828N.f13144g).f23504l & 8192) != 0) {
                            while (nb5Var3 != null) {
                                if ((nb5Var3.f23503k & 8192) != 0) {
                                    kf5Var2 = 0;
                                    M11348K2 = nb5Var3;
                                    while (M11348K2 != 0) {
                                        if (!(M11348K2 instanceof n74)) {
                                            break loop11;
                                        }
                                        if ((M11348K2.f23503k & 8192) == 0 && (M11348K2 instanceof k32)) {
                                            nb5 nb5Var6 = ((k32) M11348K2).f17225x;
                                            int i3 = 0;
                                            M11348K2 = M11348K2;
                                            kf5Var2 = kf5Var2;
                                            while (nb5Var6 != null) {
                                                if ((nb5Var6.f23503k & 8192) != 0) {
                                                    i3++;
                                                    kf5Var2 = kf5Var2;
                                                    if (i3 == 1) {
                                                        M11348K2 = nb5Var6;
                                                    } else {
                                                        if (kf5Var2 == 0) {
                                                            kf5Var2 = new kf5(0, new nb5[16]);
                                                        }
                                                        if (M11348K2 != 0) {
                                                            kf5Var2.m6248b(M11348K2);
                                                            M11348K2 = 0;
                                                        }
                                                        kf5Var2.m6248b(nb5Var6);
                                                    }
                                                }
                                                nb5Var6 = nb5Var6.f23506n;
                                                M11348K2 = M11348K2;
                                                kf5Var2 = kf5Var2;
                                            }
                                            if (i3 != 1) {
                                            }
                                        }
                                        M11348K2 = C0823w5.m11348K(kf5Var2);
                                    }
                                }
                                nb5Var3 = nb5Var3.f23505m;
                            }
                        }
                        te4VarM11355R2 = te4VarM11355R2.m10252u();
                        nb5Var3 = (te4VarM11355R2 != null || (c0288hp2 = te4VarM11355R2.f33828N) == null) ? null : (dq8) c0288hp2.f13143f;
                    }
                    j32Var2 = (n74) M11348K2;
                    if (j32Var2 != null) {
                        nb5Var2 = ((nb5) j32Var2).f23501i;
                    } else {
                        if (!zz2Var.f23501i.f23514v) {
                            sy3.m9965b("visitAncestors called on an unattached node");
                        }
                        nb5Var = zz2Var.f23501i.f23505m;
                        te4VarM11355R = C0823w5.m11355R(zz2Var);
                        loop15: while (true) {
                            if (te4VarM11355R != null) {
                                M11348K = 0;
                                break;
                            }
                            if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 8192) != 0) {
                                while (nb5Var != null) {
                                    if ((nb5Var.f23503k & 8192) != 0) {
                                        M11348K = nb5Var;
                                        kf5Var = 0;
                                        while (M11348K != 0) {
                                            if (!(M11348K instanceof n74)) {
                                                break loop15;
                                                break loop15;
                                            }
                                            if ((M11348K.f23503k & 8192) == 0) {
                                            }
                                            M11348K = C0823w5.m11348K(kf5Var);
                                        }
                                    }
                                    nb5Var = nb5Var.f23505m;
                                }
                            }
                            te4VarM11355R = te4VarM11355R.m10252u();
                            if (te4VarM11355R != null) {
                            }
                        }
                        j32Var = (n74) M11348K;
                        if (j32Var != null) {
                            nb5Var2 = ((nb5) j32Var).f23501i;
                        } else {
                            nb5Var2 = null;
                        }
                    }
                }
                if (nb5Var2 != null) {
                    if (!nb5Var2.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5 nb5Var7 = nb5Var2.f23501i.f23505m;
                    te4 te4VarM11355R3 = C0823w5.m11355R(nb5Var2);
                    ArrayList arrayList = null;
                    while (te4VarM11355R3 != null) {
                        if ((((nb5) te4VarM11355R3.f33828N.f13144g).f23504l & 8192) != 0) {
                            while (nb5Var7 != null) {
                                if ((nb5Var7.f23503k & 8192) != 0) {
                                    nb5 nb5VarM11348K = nb5Var7;
                                    kf5 kf5Var3 = null;
                                    while (nb5VarM11348K != null) {
                                        if (nb5VarM11348K instanceof n74) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(nb5VarM11348K);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (nb5VarM11348K.f23503k & 8192) != 0 && (nb5VarM11348K instanceof k32)) {
                                            int i4 = 0;
                                            for (nb5 nb5Var8 = ((k32) nb5VarM11348K).f17225x; nb5Var8 != null; nb5Var8 = nb5Var8.f23506n) {
                                                if ((nb5Var8.f23503k & 8192) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        nb5VarM11348K = nb5Var8;
                                                    } else {
                                                        if (kf5Var3 == null) {
                                                            kf5Var3 = new kf5(0, new nb5[16]);
                                                        }
                                                        if (nb5VarM11348K != null) {
                                                            kf5Var3.m6248b(nb5VarM11348K);
                                                            nb5VarM11348K = null;
                                                        }
                                                        kf5Var3.m6248b(nb5Var8);
                                                    }
                                                }
                                            }
                                            if (i4 != 1) {
                                            }
                                        }
                                        nb5VarM11348K = C0823w5.m11348K(kf5Var3);
                                    }
                                }
                                nb5Var7 = nb5Var7.f23505m;
                            }
                        }
                        te4VarM11355R3 = te4VarM11355R3.m10252u();
                        nb5Var7 = (te4VarM11355R3 == null || (c0288hp3 = te4VarM11355R3.f33828N) == null) ? null : (dq8) c0288hp3.f13143f;
                    }
                    if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                        while (true) {
                            int i5 = size - 1;
                            if (!((n74) arrayList.get(size)).mo3543n(keyEvent)) {
                                if (i5 < 0) {
                                    break;
                                }
                                size = i5;
                            }
                            Trace.endSection();
                            return true;
                        }
                    }
                    ?? M11348K3 = nb5Var2.f23501i;
                    ?? kf5Var4 = 0;
                    while (M11348K3 != 0) {
                        if (M11348K3 instanceof n74) {
                            if (((n74) M11348K3).mo3543n(keyEvent)) {
                                Trace.endSection();
                                return true;
                            }
                        } else if ((M11348K3.f23503k & 8192) != 0 && (M11348K3 instanceof k32)) {
                            nb5 nb5Var9 = ((k32) M11348K3).f17225x;
                            int i6 = 0;
                            kf5Var4 = kf5Var4;
                            M11348K3 = M11348K3;
                            while (nb5Var9 != null) {
                                if ((nb5Var9.f23503k & 8192) != 0) {
                                    i6++;
                                    kf5Var4 = kf5Var4;
                                    if (i6 == 1) {
                                        M11348K3 = nb5Var9;
                                    } else {
                                        if (kf5Var4 == 0) {
                                            kf5Var4 = new kf5(0, new nb5[16]);
                                        }
                                        if (M11348K3 != 0) {
                                            kf5Var4.m6248b(M11348K3);
                                            M11348K3 = 0;
                                        }
                                        kf5Var4.m6248b(nb5Var9);
                                    }
                                }
                                nb5Var9 = nb5Var9.f23506n;
                                kf5Var4 = kf5Var4;
                                M11348K3 = M11348K3;
                            }
                            if (i6 != 1) {
                            }
                        }
                        M11348K3 = C0823w5.m11348K(kf5Var4);
                    }
                    if (!((Boolean) w73Var.mo240b()).booleanValue()) {
                        ?? M11348K4 = nb5Var2.f23501i;
                        ?? kf5Var5 = 0;
                        while (M11348K4 != 0) {
                            if (M11348K4 instanceof n74) {
                                if (((n74) M11348K4).mo3542N(keyEvent)) {
                                }
                            } else if ((M11348K4.f23503k & 8192) != 0 && (M11348K4 instanceof k32)) {
                                nb5 nb5Var10 = ((k32) M11348K4).f17225x;
                                int i7 = 0;
                                M11348K4 = M11348K4;
                                kf5Var5 = kf5Var5;
                                while (nb5Var10 != null) {
                                    if ((nb5Var10.f23503k & 8192) != 0) {
                                        i7++;
                                        kf5Var5 = kf5Var5;
                                        if (i7 == 1) {
                                            M11348K4 = nb5Var10;
                                        } else {
                                            if (kf5Var5 == 0) {
                                                kf5Var5 = new kf5(0, new nb5[16]);
                                            }
                                            if (M11348K4 != 0) {
                                                kf5Var5.m6248b(M11348K4);
                                                M11348K4 = 0;
                                            }
                                            kf5Var5.m6248b(nb5Var10);
                                        }
                                    }
                                    nb5Var10 = nb5Var10.f23506n;
                                    M11348K4 = M11348K4;
                                    kf5Var5 = kf5Var5;
                                }
                                if (i7 != 1) {
                                }
                            }
                            M11348K4 = C0823w5.m11348K(kf5Var5);
                        }
                        if (arrayList != null) {
                            int size2 = arrayList.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                if (!((n74) arrayList.get(i8)).mo3542N(keyEvent)) {
                                }
                            }
                        }
                    }
                    Trace.endSection();
                    return true;
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Boolean m7375f(int i, uj7 uj7Var, y73 y73Var) {
        boolean z;
        zz2 zz2Var;
        C0288hp c0288hp;
        boolean zM6137g;
        boolean z2;
        zz2 zz2Var2 = this.f23029c;
        zz2 zz2VarM6469q = l14.m6469q(zz2Var2);
        int i2 = 4;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f23028b;
        if (zz2VarM6469q != null) {
            ce4 layoutDirection = viewTreeObserverOnGlobalLayoutListenerC0429lj.getLayoutDirection();
            oz2 oz2VarM13181p1 = zz2VarM6469q.m13181p1();
            qz2 qz2Var = oz2VarM13181p1.f26517h;
            qz2 qz2Var2 = oz2VarM13181p1.f26518i;
            if (i == 1) {
                qz2Var = oz2VarM13181p1.f26511b;
            } else if (i == 2) {
                qz2Var = oz2VarM13181p1.f26512c;
            } else if (i == 5) {
                qz2Var = oz2VarM13181p1.f26513d;
            } else if (i == 6) {
                qz2Var = oz2VarM13181p1.f26514e;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return null;
                    }
                    qz2Var = qz2Var2;
                }
                if (qz2Var == qz2.f29583b) {
                    qz2Var = null;
                }
                if (qz2Var == null) {
                    qz2Var = oz2VarM13181p1.f26515f;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    qz2Var = qz2Var2;
                } else if (iOrdinal2 != 1) {
                    fr2.m3615n();
                    return null;
                }
                if (qz2Var == qz2.f29583b) {
                    qz2Var = null;
                }
                if (qz2Var == null) {
                    qz2Var = oz2VarM13181p1.f26516g;
                }
            } else {
                if (i != 7 && i != 8) {
                    fr2.m3619r("invalid FocusDirection");
                    return null;
                }
                k61 k61Var = new k61(i);
                mz2 mz2Var = (mz2) C0823w5.m11356S(zz2VarM6469q).getFocusOwner();
                zz2 zz2VarM7376g = mz2Var.m7376g();
                if (i == 7) {
                    oz2VarM13181p1.f26519j.mo37c(k61Var);
                } else {
                    oz2VarM13181p1.f26520k.mo37c(k61Var);
                }
                qz2Var = k61Var.f17351b ? qz2.f29584c : zz2VarM7376g != mz2Var.m7376g() ? qz2.f29585d : qz2.f29583b;
            }
            qz2 qz2Var3 = qz2.f29584c;
            if (!z14.m12812k(qz2Var, qz2Var3)) {
                if (z14.m12812k(qz2Var, qz2.f29585d)) {
                    zz2 zz2VarM6469q2 = l14.m6469q(zz2Var2);
                    if (zz2VarM6469q2 != null) {
                        return (Boolean) y73Var.mo37c(zz2VarM6469q2);
                    }
                } else {
                    qz2 qz2Var4 = qz2.f29583b;
                    if (!z14.m12812k(qz2Var, qz2Var4)) {
                        if (qz2Var == qz2Var4) {
                            fr2.m3619r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (qz2Var == qz2Var3) {
                            fr2.m3619r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        kf5 kf5Var = qz2Var.f29586a;
                        int i3 = kf5Var.f17778k;
                        if (i3 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                            z2 = false;
                        } else {
                            Object[] objArr = kf5Var.f17776i;
                            boolean z3 = false;
                            for (int i4 = 0; i4 < i3; i4++) {
                                j32 j32Var = (sz2) objArr[i4];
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
                                    int i5 = kf5Var2.f17778k;
                                    if (i5 == 0) {
                                        break;
                                    }
                                    nb5 nb5VarM11348K = (nb5) kf5Var2.m6257k(i5 - 1);
                                    if ((nb5VarM11348K.f23504l & 1024) == 0) {
                                        C0823w5.m11371f(kf5Var2, nb5VarM11348K);
                                    } else {
                                        while (nb5VarM11348K != null) {
                                            if ((nb5VarM11348K.f23503k & 1024) != 0) {
                                                kf5 kf5Var3 = null;
                                                while (nb5VarM11348K != null) {
                                                    if (nb5VarM11348K instanceof zz2) {
                                                        if (((Boolean) y73Var.mo37c((zz2) nb5VarM11348K)).booleanValue()) {
                                                            z3 = true;
                                                            break;
                                                        }
                                                    } else if ((nb5VarM11348K.f23503k & 1024) != 0 && (nb5VarM11348K instanceof k32)) {
                                                        kf5 kf5Var4 = kf5Var3;
                                                        int i6 = 0;
                                                        for (nb5 nb5Var3 = ((k32) nb5VarM11348K).f17225x; nb5Var3 != null; nb5Var3 = nb5Var3.f23506n) {
                                                            if ((nb5Var3.f23503k & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    nb5VarM11348K = nb5Var3;
                                                                } else {
                                                                    if (kf5Var4 == null) {
                                                                        kf5Var4 = new kf5(0, new nb5[16]);
                                                                    }
                                                                    if (nb5VarM11348K != null) {
                                                                        kf5Var4.m6248b(nb5VarM11348K);
                                                                        nb5VarM11348K = null;
                                                                    }
                                                                    kf5Var4.m6248b(nb5Var3);
                                                                }
                                                            }
                                                        }
                                                        if (i6 == 1) {
                                                            kf5Var3 = kf5Var4;
                                                        } else {
                                                            kf5Var3 = kf5Var4;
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
                            z2 = z3;
                        }
                        return Boolean.valueOf(z2);
                    }
                }
            }
            return null;
        }
        zz2VarM6469q = null;
        ce4 layoutDirection2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.getLayoutDirection();
        C0643ra c0643ra = new C0643ra(zz2VarM6469q, this, y73Var, (byte) 22);
        if (i == 1) {
            zM6137g = ka5.m6141o(zz2Var2, c0643ra);
        } else {
            if (i != 2) {
                if (i == 3 || i == 4 || i == 5 || i == 6) {
                    return s85.m9652G(i, c0643ra, zz2Var2, uj7Var);
                }
                if (i == 7) {
                    int iOrdinal3 = layoutDirection2.ordinal();
                    if (iOrdinal3 != 0) {
                        if (iOrdinal3 != 1) {
                            fr2.m3615n();
                            return null;
                        }
                        i2 = 3;
                    }
                    zz2 zz2VarM6469q3 = l14.m6469q(zz2Var2);
                    if (zz2VarM6469q3 != null) {
                        return s85.m9652G(i2, c0643ra, zz2VarM6469q3, uj7Var);
                    }
                    return null;
                }
                if (i != 8) {
                    throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(az2.m709a(i)).toString());
                }
                zz2 zz2VarM6469q4 = l14.m6469q(zz2Var2);
                if (zz2VarM6469q4 != null) {
                    if (!zz2VarM6469q4.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5 nb5Var4 = zz2VarM6469q4.f23501i.f23505m;
                    te4 te4VarM11355R = C0823w5.m11355R(zz2VarM6469q4);
                    loop5: while (true) {
                        if (te4VarM11355R == null) {
                            zz2Var = null;
                            break;
                        }
                        if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 1024) != 0) {
                            while (nb5Var4 != null) {
                                if ((nb5Var4.f23503k & 1024) != 0) {
                                    nb5 nb5VarM11348K2 = nb5Var4;
                                    kf5 kf5Var5 = null;
                                    while (nb5VarM11348K2 != null) {
                                        if (nb5VarM11348K2 instanceof zz2) {
                                            zz2 zz2Var3 = (zz2) nb5VarM11348K2;
                                            if (zz2Var3.m13181p1().f26510a) {
                                                zz2Var = zz2Var3;
                                                break loop5;
                                            }
                                        } else if ((nb5VarM11348K2.f23503k & 1024) != 0 && (nb5VarM11348K2 instanceof k32)) {
                                            int i7 = 0;
                                            for (nb5 nb5Var5 = ((k32) nb5VarM11348K2).f17225x; nb5Var5 != null; nb5Var5 = nb5Var5.f23506n) {
                                                if ((nb5Var5.f23503k & 1024) != 0) {
                                                    i7++;
                                                    if (i7 == 1) {
                                                        nb5VarM11348K2 = nb5Var5;
                                                    } else {
                                                        if (kf5Var5 == null) {
                                                            kf5Var5 = new kf5(0, new nb5[16]);
                                                        }
                                                        if (nb5VarM11348K2 != null) {
                                                            kf5Var5.m6248b(nb5VarM11348K2);
                                                            nb5VarM11348K2 = null;
                                                        }
                                                        kf5Var5.m6248b(nb5Var5);
                                                    }
                                                }
                                            }
                                            if (i7 != 1) {
                                            }
                                        }
                                        nb5VarM11348K2 = C0823w5.m11348K(kf5Var5);
                                    }
                                }
                                nb5Var4 = nb5Var4.f23505m;
                            }
                        }
                        te4VarM11355R = te4VarM11355R.m10252u();
                        nb5Var4 = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                    }
                    z = false;
                } else {
                    z = false;
                    zz2Var = null;
                }
                return Boolean.valueOf((zz2Var == null || zz2Var == zz2Var2) ? z : ((Boolean) c0643ra.mo37c(zz2Var)).booleanValue());
            }
            if (i != 2) {
                fr2.m3619r("This function should only be used for 1-D focus search");
                return null;
            }
            zM6137g = ka5.m6137g(zz2Var2, c0643ra);
        }
        return Boolean.valueOf(zM6137g);
    }

    /* JADX INFO: renamed from: g */
    public final zz2 m7376g() {
        zz2 zz2Var = this.f23034h;
        if (zz2Var == null || !zz2Var.f23514v) {
            return null;
        }
        return zz2Var;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7377h(int i, boolean z) {
        zz2 zz2VarM7376g = m7376g();
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f23027a;
        if (zz2VarM7376g == null || !zz2VarM7376g.f44128w || !viewTreeObserverOnGlobalLayoutListenerC0429lj.m6860x(i)) {
            ck7 ck7Var = new ck7();
            ck7Var.f4584i = Boolean.FALSE;
            zz2 zz2VarM7376g2 = m7376g();
            Boolean boolM7375f = m7375f(i, viewTreeObserverOnGlobalLayoutListenerC0429lj.getEmbeddedViewFocusRect(), new dl0(ck7Var, i, (byte) 1));
            if (!z14.m12812k(boolM7375f, Boolean.TRUE) || zz2VarM7376g2 == m7376g()) {
                if (boolM7375f != null && ck7Var.f4584i != null) {
                    if (!boolM7375f.booleanValue() || !((Boolean) ck7Var.f4584i).booleanValue()) {
                        if ((i == 1 || i == 2) && z && m7372c(i, false, false)) {
                            Boolean boolM7375f2 = m7375f(i, null, new C0096cj(i, (byte) 3));
                            if (boolM7375f2 != null ? boolM7375f2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7378i(int i) {
        if (!m7372c(i, false, false)) {
            return false;
        }
        Boolean boolM7375f = m7375f(i, null, new C0096cj(i, (byte) 2));
        boolean zBooleanValue = boolM7375f != null ? boolM7375f.booleanValue() : false;
        if (!zBooleanValue) {
            m7373d();
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: j */
    public final void m7379j(zz2 zz2Var) {
        zz2 zz2Var2 = this.f23034h;
        this.f23034h = zz2Var;
        pe5 pe5Var = this.f23033g;
        Object[] objArr = pe5Var.f27193a;
        int i = pe5Var.f27194b;
        for (int i2 = 0; i2 < i; i2++) {
            ((jz2) objArr[i2]).mo5907a(zz2Var2, zz2Var);
        }
    }
}
