package p000;

import android.graphics.Bitmap;
import android.view.textclassifier.TextClassifier;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: z6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0935z6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42954m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f42955n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0935z6(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42954m = b;
        this.f42955n = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42954m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 3:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 4:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 9:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 10:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 11:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 12:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 13:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 14:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 15:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 16:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 17:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 18:
                return ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 19:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 20:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 21:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 22:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 23:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 24:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 25:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            case 26:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((C0935z6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f42954m;
        Object obj2 = this.f42955n;
        switch (b) {
            case 0:
                return new C0935z6((m06) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0935z6((C0953zo) obj2, nn1Var, (byte) 1);
            case 2:
                return new C0935z6((C0066bp) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0935z6((C0765ul) obj2, nn1Var, (byte) 3);
            case 4:
                return new C0935z6((y73) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0935z6((o09) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0935z6((v11) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0935z6((eq1) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0935z6((b45) obj2, nn1Var, (byte) 8);
            case 9:
                return new C0935z6((d52) obj2, nn1Var, (byte) 9);
            case 10:
                return new C0935z6((h92) obj2, nn1Var, (byte) 10);
            case 11:
                return new C0935z6((wn8) obj2, nn1Var, (byte) 11);
            case 12:
                return new C0935z6((az0) obj2, nn1Var, (byte) 12);
            case 13:
                return new C0935z6((r49) obj2, nn1Var, (byte) 13);
            case 14:
                return new C0935z6((id4) obj2, nn1Var, (byte) 14);
            case 15:
                return new C0935z6((aw3) obj2, nn1Var, (byte) 15);
            case 16:
                return new C0935z6((zg5) obj2, nn1Var, (byte) 16);
            case 17:
                return new C0935z6((gy5) obj2, nn1Var, (byte) 17);
            case 18:
                return new C0935z6((a56) obj2, nn1Var, (byte) 18);
            case 19:
                return new C0935z6((al6) obj2, nn1Var, (byte) 19);
            case 20:
                return new C0935z6((ms6) obj2, nn1Var, (byte) 20);
            case 21:
                return new C0935z6((n47) obj2, nn1Var, (byte) 21);
            case 22:
                return new C0935z6((b87) obj2, nn1Var, (byte) 22);
            case 23:
                return new C0935z6((oi7) obj2, nn1Var, (byte) 23);
            case 24:
                return new C0935z6((it7) obj2, nn1Var, (byte) 24);
            case 25:
                return new C0935z6((ad7) obj2, nn1Var, (byte) 25);
            case 26:
                return new C0935z6((r39) obj2, nn1Var, (byte) 26);
            default:
                return new C0935z6((op9) obj2, nn1Var, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x03be A[LOOP:10: B:137:0x03bc->B:138:0x03be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x03f6 A[LOOP:11: B:140:0x03f4->B:141:0x03f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0402  */
    /* JADX WARN: Code duplicated, block: B:147:0x0408  */
    /* JADX WARN: Code duplicated, block: B:149:0x0425  */
    /* JADX WARN: Code duplicated, block: B:154:0x044a A[LOOP:14: B:153:0x0448->B:154:0x044a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x0458  */
    /* JADX WARN: Code duplicated, block: B:160:0x045b A[LOOP:16: B:159:0x0459->B:160:0x045b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x046d  */
    /* JADX WARN: Code duplicated, block: B:167:0x047b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0485  */
    /* JADX WARN: Code duplicated, block: B:173:0x048f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0499 A[LOOP:19: B:175:0x0497->B:176:0x0499, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:187:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:189:0x04de A[LOOP:31: B:188:0x04dc->B:189:0x04de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x0501 A[LOOP:20: B:194:0x04ff->B:195:0x0501, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x050e A[LOOP:21: B:197:0x050a->B:199:0x050e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x056e A[LOOP:22: B:201:0x0565->B:203:0x056e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:210:0x061f A[LOOP:24: B:208:0x061c->B:210:0x061f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:214:0x068f  */
    /* JADX WARN: Code duplicated, block: B:216:0x069a  */
    /* JADX WARN: Code duplicated, block: B:221:0x06b3 A[LOOP:26: B:219:0x06ac->B:221:0x06b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:226:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:229:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:235:0x0723 A[LOOP:28: B:233:0x071c->B:235:0x0723, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x0787 A[LOOP:29: B:237:0x0785->B:238:0x0787, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:240:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:397:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x04fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x0488 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x05bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x069c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x04ee A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46, types: [cp1, nn1, qo1] */
    /* JADX WARN: Type inference failed for: r3v47 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String string;
        long jM13117w;
        double[] dArr;
        int i;
        int i2;
        double[] dArr2;
        double d;
        double[] dArr3;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        double[][] dArr4;
        int[] iArr2;
        int i6;
        double[][] dArr5;
        int i7;
        int i8;
        double d2;
        double d3;
        double[][] dArr6;
        int i9;
        int i10;
        ArrayList arrayList;
        Iterator it;
        double d4;
        List<e70> listM12032L0;
        float[] fArr;
        float[] fArr2;
        int i11;
        double d5;
        int i12;
        int i13;
        double d6;
        Iterator it2;
        double d7;
        double d8;
        Iterator it3;
        Object next;
        Iterator it4;
        double dHypot;
        double[] dArr7;
        ArrayList arrayList2;
        int i14;
        double d9;
        Object next2;
        double d10;
        double[] dArrM4894c;
        int i15;
        int i16;
        char c;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        double dM6026a;
        int i22;
        int i23;
        double[] dArr8;
        int i24;
        double dM6026a2;
        double d11;
        int i25;
        int i26;
        double d12;
        w73 w73Var;
        Object value;
        hd4 hd4Var;
        zk6 zk6Var;
        byte b;
        ?? r3;
        Map mapSingletonMap;
        Object value2;
        int i27 = 0;
        int i28 = 1;
        switch (this.f42954m) {
            case 0:
                yy4.m12769w(obj);
                return new Integer(ul8.m10753Q(AbstractC0454m7.f20948a.m2764d(fe9.Companion.serializer(), ((m06) this.f42955n).f20643a)).length);
            case 1:
                yy4.m12769w(obj);
                return ((w73) ((C0953zo) this.f42955n).f43665f).mo240b();
            case 2:
                yy4.m12769w(obj);
                oa1 oa1Var = ((C0066bp) this.f42955n).f3052c;
                synchronized (oa1Var) {
                    String str = (String) oa1Var.f25077k;
                    if (str != null) {
                        return str;
                    }
                    if (!((File) oa1Var.f25076j).isDirectory() && !((File) oa1Var.f25076j).mkdirs()) {
                        throw new IOException("Push installation storage is unavailable");
                    }
                    File file = new File((File) oa1Var.f25076j, "lane_push_installation");
                    if (file.exists()) {
                        String strM7883P = oa1.m7883P(file);
                        if (strM7883P == null) {
                            throw new IOException("Invalid push installation identity");
                        }
                        oa1Var.f25077k = strM7883P;
                        return strM7883P;
                    }
                    File file2 = new File((File) oa1Var.f25076j, "lane_push_installation.pending");
                    String strM7883P2 = file2.exists() ? oa1.m7883P(file2) : null;
                    if (strM7883P2 == null) {
                        string = (String) oa1Var.f25078l;
                        if (string == null) {
                            string = UUID.randomUUID().toString();
                            string.getClass();
                        }
                    } else {
                        string = strM7883P2;
                    }
                    oa1Var.f25078l = string;
                    FileOutputStream fileOutputStream = new FileOutputStream(file2, strM7883P2 != null);
                    if (strM7883P2 == null) {
                        try {
                            byte[] bytes = string.getBytes(z81.f43002a);
                            bytes.getClass();
                            fileOutputStream.write(bytes);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                b04.m775m(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE);
                    oa1Var.f25077k = string;
                    return string;
                }
            case 3:
                yy4.m12769w(obj);
                s58 s58VarM9600H = new s58((C0765ul) this.f42955n).m9600H();
                qq8 qq8Var = qq8.f29231e;
                qq8Var.getClass();
                HashMap map = (HashMap) s58VarM9600H.f31636k;
                rx5 rx5Var = (rx5) map.get(qq8Var);
                if (rx5Var == null) {
                    qq8 qq8Var2 = qq8.f29230d;
                    qq8Var2.getClass();
                    rx5Var = (rx5) map.get(qq8Var2);
                    if (rx5Var == null) {
                        qq8 qq8Var3 = qq8.f29234h;
                        qq8Var3.getClass();
                        rx5Var = (rx5) map.get(qq8Var3);
                        if (rx5Var == null && (rx5Var = (rx5) s58VarM9600H.f31638m) == null) {
                            return null;
                        }
                    }
                }
                float[] fArr3 = rx5Var.f31283c;
                float f = fArr3[1];
                if (f < 0.1f) {
                    jM13117w = jo7.m5801h(4286941573L);
                } else {
                    int i29 = bc1.f2456j;
                    jM13117w = C0958zt.m13117w(fArr3[0], nv4.m7751j(f, 0.38f, 0.72f), nv4.m7751j(fArr3[2], 0.48f, 0.63f));
                }
                return new bc1(jM13117w);
            case 4:
                yy4.m12769w(obj);
                ((y73) this.f42955n).mo37c("Unsupported badge renderer or model format");
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                ((o09) this.f42955n).m7789a();
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                ((v11) this.f42955n).m10868c();
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yy4.m12769w(obj);
                ((eq1) this.f42955n).f8193b.m2050f();
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yy4.m12769w(obj);
                try {
                    b45 b45Var = (b45) this.f42955n;
                    return r00.m9082d0(b45Var.f2059a, b45Var.f2061c);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    return null;
                }
            case 9:
                yy4.m12769w(obj);
                d52 d52Var = (d52) this.f42955n;
                e65.m2776G(r00.m9066R(d52Var), null, null, new C0045b4(d52Var, null, (byte) 15), 3);
                return dc9.f5870a;
            case 10:
                yy4.m12769w(obj);
                h92 h92Var = (h92) this.f42955n;
                synchronized (h92Var.f12389p) {
                    if (!h92Var.f12394u || h92Var.f12395v) {
                        return dc9.f5870a;
                    }
                    try {
                        h92Var.m4456A();
                        break;
                    } catch (IOException unused2) {
                        h92Var.f12396w = true;
                    }
                    try {
                        if (h92Var.f12391r >= 2000) {
                            h92Var.m4457H();
                        }
                        break;
                    } catch (IOException unused3) {
                        h92Var.f12397x = true;
                        h92Var.f12392s = new te7(new xx0());
                    }
                    return dc9.f5870a;
                }
            case 11:
                yy4.m12769w(obj);
                oq3 oq3Var = ((wn8) this.f42955n).f39005a;
                if (oq3Var.mo3994b() <= 0 || oq3Var.mo3993a() <= 0) {
                    return new pq7(null);
                }
                C0765ul c0765ulM11949Y = C0863x8.m11949Y(oq3Var);
                b70 b70Var = k70.f17379a;
                C0765ul c0765ulM13025d = zl5.m13025d(64, 64, 0, 28);
                C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                C0617qm c0617qmM13028g = zl5.m13028g();
                c0617qmM13028g.m8761l(0);
                Bitmap bitmap = c0765ulM11949Y.f35826a;
                c0725tiM10713a.mo9338f(c0765ulM11949Y, 0L, (((long) bitmap.getWidth()) << 32) | (((long) bitmap.getHeight()) & 4294967295L), 0L, 274877907008L, c0617qmM13028g);
                int i30 = 4096;
                int[] iArr3 = new int[4096];
                C0765ul.m10742c(c0765ulM13025d, iArr3, 126);
                double[] dArr9 = new double[12288];
                for (int i31 = 0; i31 < 4096; i31++) {
                    double[] dArr10 = i70.f13933a;
                    int i32 = iArr3[i31];
                    int i33 = i32 >>> 24;
                    i70.m4893b(i70.m4892a(i32, i33, 16), i70.m4892a(i32, i33, 8), i70.m4892a(i32, i33, 0), dArr9, i31 * 3);
                }
                double[] dArr11 = new double[4096];
                for (int i34 = 0; i34 < 4096; i34++) {
                    dArr11[i34] = (((double) (i34 % 64)) + 0.5d) / 64.0d;
                }
                double[] dArr12 = new double[4096];
                for (int i35 = 0; i35 < 4096; i35++) {
                    dArr12[i35] = (((double) (i35 / 64)) + 0.5d) / 64.0d;
                }
                int i36 = 6;
                double[][] dArr13 = new double[6][];
                int i37 = 0;
                while (true) {
                    int i38 = 5;
                    if (i37 < i36) {
                        dArr13[i37] = new double[5];
                        i37++;
                        i36 = 6;
                    } else {
                        double[] dArr14 = new double[4096];
                        for (int i39 = 0; i39 < 4096; i39++) {
                            dArr14[i39] = dArr9[i39 * 3];
                        }
                        Arrays.sort(dArr14);
                        double d13 = dArr14[614];
                        int i40 = 0;
                        while (true) {
                            if (i40 >= 4096) {
                                i40 = -1;
                            } else if (dArr14[i40] != d13) {
                                i40++;
                            }
                        }
                        int i41 = 614 - i40;
                        for (int i42 = 0; i42 < 4096; i42++) {
                            if (dArr9[i42 * 3] == d13) {
                                int i43 = i41 - 1;
                                if (i41 == 0) {
                                    k70.m6027b(dArr13, dArr9, 0, i42);
                                    dArr = new double[4096];
                                    i = 0;
                                    while (i < 4096) {
                                        int i44 = i * 3;
                                        double[] dArr15 = dArr;
                                        dArr15[i] = Math.min(0.4d, Math.hypot(dArr9[i44 + 1], dArr9[i44 + 2]) * 1.5d) + 1.0d;
                                        i++;
                                        i28 = i28;
                                        dArr = dArr15;
                                    }
                                    i2 = i28;
                                    dArr2 = dArr;
                                    d = 1.0d;
                                    dArr3 = new double[4096];
                                    for (i3 = 0; i3 < 4096; i3++) {
                                        dArr3[i3] = Double.POSITIVE_INFINITY;
                                    }
                                    i4 = i2;
                                    while (i4 < 6) {
                                        d11 = Double.NEGATIVE_INFINITY;
                                        i25 = i27;
                                        i26 = i25;
                                        while (i25 < i30) {
                                            int[] iArr4 = iArr3;
                                            int i45 = i38;
                                            double[][] dArr16 = dArr13;
                                            double dMin = Math.min(dArr3[i25], k70.m6026a(dArr9, dArr11, dArr12, i25, dArr13[i4 - 1]));
                                            dArr3[i25] = dMin;
                                            d12 = dMin * dArr2[i25];
                                            if (d12 > d11) {
                                                d11 = d12;
                                                i26 = i25;
                                            }
                                            i25++;
                                            iArr3 = iArr4;
                                            i38 = i45;
                                            dArr13 = dArr16;
                                            i30 = 4096;
                                        }
                                        k70.m6027b(dArr13, dArr9, i4, i26);
                                        i4++;
                                        i30 = 4096;
                                        i27 = 0;
                                    }
                                    iArr = iArr3;
                                    i5 = i38;
                                    int i46 = i30;
                                    dArr4 = dArr13;
                                    iArr2 = new int[i46];
                                    i6 = 6;
                                    dArr5 = new double[6][];
                                    for (i7 = 0; i7 < 6; i7++) {
                                        dArr5[i7] = new double[6];
                                    }
                                    i8 = 0;
                                    while (true) {
                                        d2 = 0.0d;
                                        if (i8 < 14) {
                                            i16 = 0;
                                            while (i16 < i6) {
                                                double[] dArr17 = dArr5[i16];
                                                Arrays.fill(dArr17, 0, dArr17.length, 0.0d);
                                                i16++;
                                                i6 = 6;
                                            }
                                            c = 0;
                                            i17 = 0;
                                            i18 = 0;
                                            while (i18 < 4096) {
                                                dM6026a = k70.m6026a(dArr9, dArr11, dArr12, i18, dArr4[c]);
                                                double d14 = d2;
                                                i23 = 0;
                                                for (i22 = i2; i22 < 6; i22++) {
                                                    dM6026a2 = k70.m6026a(dArr9, dArr11, dArr12, i18, dArr4[i22]);
                                                    if (dM6026a2 < dM6026a) {
                                                        i23 = i22;
                                                        dM6026a = dM6026a2;
                                                    }
                                                }
                                                if (iArr2[i18] != i23) {
                                                    i17 = i2;
                                                }
                                                iArr2[i18] = i23;
                                                dArr8 = dArr5[i23];
                                                for (i24 = 0; i24 < 3; i24++) {
                                                    dArr8[i24] = dArr8[i24] + dArr9[(i18 * 3) + i24];
                                                }
                                                dArr8[3] = dArr8[3] + dArr11[i18];
                                                dArr8[4] = dArr8[4] + dArr12[i18];
                                                dArr8[i5] = dArr8[i5] + 1.0d;
                                                i18++;
                                                d2 = d14;
                                                c = 0;
                                            }
                                            d3 = d2;
                                            if (i8 > 0 || i17 != 0) {
                                                i19 = 0;
                                                while (i19 < 6) {
                                                    if (dArr5[i19][i5] > d3) {
                                                        i21 = 0;
                                                        for (i20 = i5; i21 < i20; i20 = 5) {
                                                            double[] dArr18 = dArr4[i19];
                                                            double[] dArr19 = dArr5[i19];
                                                            dArr18[i21] = dArr19[i21] / dArr19[i20];
                                                            i21++;
                                                        }
                                                    }
                                                    i19++;
                                                    i5 = 5;
                                                }
                                                i8++;
                                                i6 = 6;
                                                i5 = 5;
                                            } else {
                                                i6 = 6;
                                            }
                                        } else {
                                            d3 = 0.0d;
                                        }
                                    }
                                    dArr6 = new double[i6][];
                                    for (i9 = 0; i9 < i6; i9++) {
                                        dArr6[i9] = new double[2];
                                    }
                                    for (i10 = 0; i10 < 4096; i10++) {
                                        int i47 = iArr2[i10];
                                        double[] dArr20 = dArr6[i47];
                                        dArr20[0] = Math.pow(((((double) (i10 % 64)) + 0.5d) / 64.0d) - dArr4[i47][3], 2.0d) + dArr20[0];
                                        double[] dArr21 = dArr6[i47];
                                        dArr21[i2] = Math.pow(((((double) (i10 / 64)) + 0.5d) / 64.0d) - dArr4[i47][4], 2.0d) + dArr21[i2];
                                    }
                                    s04 s04Var = new s04(0, 5, i2);
                                    arrayList = new ArrayList(yb1.m12566V(s04Var, 10));
                                    it = s04Var.iterator();
                                    while (true) {
                                        d4 = 4096.0d;
                                        if (((r04) it).f29677k) {
                                            listM12032L0 = xb1.m12032L0(arrayList, new j70(new c03((byte) 10), (byte) 0));
                                            fArr = new float[24];
                                            fArr2 = new float[24];
                                            i11 = 0;
                                            for (e70 e70Var : listM12032L0) {
                                                int i48 = i11 + 1;
                                                double d15 = e70Var.f7235a;
                                                double d16 = e70Var.f7238d;
                                                double d17 = d4;
                                                double dMin2 = Math.min(0.72d, d15 * (0.88d - (0.1d * d15)));
                                                double[] dArr22 = i70.f13933a;
                                                dArrM4894c = i70.m4894c(dMin2, e70Var.f7236b * 1.12d, e70Var.f7237c * 1.12d);
                                                for (i15 = 0; i15 < 3; i15++) {
                                                    fArr[(i11 << 2) + i15] = (float) dArrM4894c[i15];
                                                }
                                                int i49 = i11 << 2;
                                                int i50 = i49 + 3;
                                                fArr[i50] = (float) d16;
                                                fArr2[i49] = (float) e70Var.f7239e;
                                                fArr2[i49 + 1] = (float) e70Var.f7240f;
                                                fArr2[i49 + 2] = (float) nv4.m7750i((Math.sqrt(d16) * 0.06d) + (e70Var.f7241g * 1.35d) + 0.08d, 0.11d, 0.6d);
                                                fArr2[i50] = (float) nv4.m7750i((Math.sqrt(d16) * 0.06d) + (e70Var.f7242h * 1.35d) + 0.08d, 0.11d, 0.6d);
                                                i11 = i48;
                                                d4 = d17;
                                            }
                                            d5 = d4;
                                            i13 = 0;
                                            for (i12 = 0; i12 < 4096; i12++) {
                                                if (dArr14[i12] < 0.28d) {
                                                    i13++;
                                                }
                                            }
                                            d6 = ((double) i13) / d5;
                                            it2 = r00.m9060L(iArr).iterator();
                                            d7 = d3;
                                            while (((r04) it2).f29677k) {
                                                d7 += dArr9[((l04) it2).nextInt() * 3];
                                            }
                                            d8 = d7 / d5;
                                            it3 = listM12032L0.iterator();
                                            if (it3.hasNext()) {
                                                bf2.m1136e();
                                                return null;
                                            }
                                            next = it3.next();
                                            if (it3.hasNext()) {
                                                d9 = ((e70) next).f7235a;
                                                do {
                                                    next2 = it3.next();
                                                    d10 = ((e70) next2).f7235a;
                                                    if (Double.compare(d9, d10) > 0) {
                                                        next = next2;
                                                        d9 = d10;
                                                    }
                                                } while (it3.hasNext());
                                            }
                                            e70 e70Var2 = (e70) next;
                                            double[] dArr23 = i70.f13933a;
                                            double[] dArrM4894c2 = i70.m4894c(e70Var2.f7235a * 0.7d, e70Var2.f7236b * 0.65d, e70Var2.f7237c * 0.65d);
                                            it4 = r00.m9060L(iArr).iterator();
                                            dHypot = d3;
                                            while (((r04) it4).f29677k) {
                                                int iNextInt = ((l04) it4).nextInt() * 3;
                                                dHypot += Math.hypot(dArr9[iNextInt + 1], dArr9[iNextInt + 2]);
                                            }
                                            float[] fArr4 = {(float) dArrM4894c2[0], (float) dArrM4894c2[1], (float) dArrM4894c2[2], (float) nv4.m7750i(((dHypot / d5) * 0.7d) + ((1.0d - d6) * 0.5d) + 0.18d, 0.18d, 0.85d)};
                                            dArr7 = new double[]{0.1d, 0.5d, 0.9d, 0.99d};
                                            arrayList2 = new ArrayList(4);
                                            for (i14 = 0; i14 < 4; i14++) {
                                                arrayList2.add(Double.valueOf(dArr14[(int) (4095.0d * dArr7[i14])]));
                                            }
                                            return new pq7(new pz1(c0765ulM11949Y, new b70(fArr, fArr2, fArr4, listM12032L0, d6, d8, xb1.m12037Q0(arrayList2))));
                                        }
                                        int iNextInt2 = ((l04) it).nextInt();
                                        double[] dArr24 = dArr4[iNextInt2];
                                        double d18 = dArr5[iNextInt2][5];
                                        double d19 = d;
                                        arrayList.add(new e70(dArr24[0], dArr24[1], dArr24[2], d18 / 4096.0d, dArr24[3], dArr24[4], Math.sqrt(dArr6[iNextInt2][0] / Math.max(d19, d18)), Math.sqrt(dArr6[iNextInt2][1] / Math.max(d19, d18))));
                                        d = 1.0d;
                                    }
                                } else {
                                    i41 = i43;
                                }
                            }
                        }
                        dArr = new double[4096];
                        i = 0;
                        while (i < 4096) {
                            int i410 = i * 3;
                            double[] dArr110 = dArr;
                            dArr110[i] = Math.min(0.4d, Math.hypot(dArr9[i410 + 1], dArr9[i410 + 2]) * 1.5d) + 1.0d;
                            i++;
                            i28 = i28;
                            dArr = dArr110;
                        }
                        i2 = i28;
                        dArr2 = dArr;
                        d = 1.0d;
                        dArr3 = new double[4096];
                        while (i3 < 4096) {
                            dArr3[i3] = Double.POSITIVE_INFINITY;
                        }
                        i4 = i2;
                        while (i4 < 6) {
                            d11 = Double.NEGATIVE_INFINITY;
                            i25 = i27;
                            i26 = i25;
                            while (i25 < i30) {
                                int[] iArr5 = iArr3;
                                int i411 = i38;
                                double[][] dArr111 = dArr13;
                                double dMin3 = Math.min(dArr3[i25], k70.m6026a(dArr9, dArr11, dArr12, i25, dArr13[i4 - 1]));
                                dArr3[i25] = dMin3;
                                d12 = dMin3 * dArr2[i25];
                                if (d12 > d11) {
                                    d11 = d12;
                                    i26 = i25;
                                }
                                i25++;
                                iArr3 = iArr5;
                                i38 = i411;
                                dArr13 = dArr111;
                                i30 = 4096;
                            }
                            k70.m6027b(dArr13, dArr9, i4, i26);
                            i4++;
                            i30 = 4096;
                            i27 = 0;
                        }
                        iArr = iArr3;
                        i5 = i38;
                        int i412 = i30;
                        dArr4 = dArr13;
                        iArr2 = new int[i412];
                        i6 = 6;
                        dArr5 = new double[6][];
                        while (i7 < 6) {
                            dArr5[i7] = new double[6];
                        }
                        i8 = 0;
                        while (true) {
                            d2 = 0.0d;
                            if (i8 < 14) {
                                i16 = 0;
                                while (i16 < i6) {
                                    double[] dArr112 = dArr5[i16];
                                    Arrays.fill(dArr112, 0, dArr112.length, 0.0d);
                                    i16++;
                                    i6 = 6;
                                }
                                c = 0;
                                i17 = 0;
                                i18 = 0;
                                while (i18 < 4096) {
                                    dM6026a = k70.m6026a(dArr9, dArr11, dArr12, i18, dArr4[c]);
                                    double d110 = d2;
                                    i23 = 0;
                                    while (i22 < 6) {
                                        dM6026a2 = k70.m6026a(dArr9, dArr11, dArr12, i18, dArr4[i22]);
                                        if (dM6026a2 < dM6026a) {
                                            i23 = i22;
                                            dM6026a = dM6026a2;
                                        }
                                    }
                                    if (iArr2[i18] != i23) {
                                        i17 = i2;
                                    }
                                    iArr2[i18] = i23;
                                    dArr8 = dArr5[i23];
                                    while (i24 < 3) {
                                        dArr8[i24] = dArr8[i24] + dArr9[(i18 * 3) + i24];
                                    }
                                    dArr8[3] = dArr8[3] + dArr11[i18];
                                    dArr8[4] = dArr8[4] + dArr12[i18];
                                    dArr8[i5] = dArr8[i5] + 1.0d;
                                    i18++;
                                    d2 = d110;
                                    c = 0;
                                }
                                d3 = d2;
                                if (i8 > 0) {
                                }
                                i19 = 0;
                                while (i19 < 6) {
                                    if (dArr5[i19][i5] > d3) {
                                        i21 = 0;
                                        while (i21 < i20) {
                                            double[] dArr113 = dArr4[i19];
                                            double[] dArr114 = dArr5[i19];
                                            dArr113[i21] = dArr114[i21] / dArr114[i20];
                                            i21++;
                                        }
                                    }
                                    i19++;
                                    i5 = 5;
                                }
                                i8++;
                                i6 = 6;
                                i5 = 5;
                            } else {
                                d3 = 0.0d;
                            }
                        }
                        dArr6 = new double[i6][];
                        while (i9 < i6) {
                            dArr6[i9] = new double[2];
                        }
                        while (i10 < 4096) {
                            int i413 = iArr2[i10];
                            double[] dArr25 = dArr6[i413];
                            dArr25[0] = Math.pow(((((double) (i10 % 64)) + 0.5d) / 64.0d) - dArr4[i413][3], 2.0d) + dArr25[0];
                            double[] dArr26 = dArr6[i413];
                            dArr26[i2] = Math.pow(((((double) (i10 / 64)) + 0.5d) / 64.0d) - dArr4[i413][4], 2.0d) + dArr26[i2];
                        }
                        s04 s04Var2 = new s04(0, 5, i2);
                        arrayList = new ArrayList(yb1.m12566V(s04Var2, 10));
                        it = s04Var2.iterator();
                        while (true) {
                            d4 = 4096.0d;
                            if (((r04) it).f29677k) {
                                listM12032L0 = xb1.m12032L0(arrayList, new j70(new c03((byte) 10), (byte) 0));
                                fArr = new float[24];
                                fArr2 = new float[24];
                                i11 = 0;
                                while (r3.hasNext()) {
                                    int i414 = i11 + 1;
                                    double d111 = e70Var.f7235a;
                                    double d112 = e70Var.f7238d;
                                    double d113 = d4;
                                    double dMin4 = Math.min(0.72d, d111 * (0.88d - (0.1d * d111)));
                                    double[] dArr27 = i70.f13933a;
                                    dArrM4894c = i70.m4894c(dMin4, e70Var.f7236b * 1.12d, e70Var.f7237c * 1.12d);
                                    while (i15 < 3) {
                                        fArr[(i11 << 2) + i15] = (float) dArrM4894c[i15];
                                    }
                                    int i415 = i11 << 2;
                                    int i51 = i415 + 3;
                                    fArr[i51] = (float) d112;
                                    fArr2[i415] = (float) e70Var.f7239e;
                                    fArr2[i415 + 1] = (float) e70Var.f7240f;
                                    fArr2[i415 + 2] = (float) nv4.m7750i((Math.sqrt(d112) * 0.06d) + (e70Var.f7241g * 1.35d) + 0.08d, 0.11d, 0.6d);
                                    fArr2[i51] = (float) nv4.m7750i((Math.sqrt(d112) * 0.06d) + (e70Var.f7242h * 1.35d) + 0.08d, 0.11d, 0.6d);
                                    i11 = i414;
                                    d4 = d113;
                                }
                                d5 = d4;
                                i13 = 0;
                                while (i12 < 4096) {
                                    if (dArr14[i12] < 0.28d) {
                                        i13++;
                                    }
                                }
                                d6 = ((double) i13) / d5;
                                it2 = r00.m9060L(iArr).iterator();
                                d7 = d3;
                                while (((r04) it2).f29677k) {
                                    d7 += dArr9[((l04) it2).nextInt() * 3];
                                }
                                d8 = d7 / d5;
                                it3 = listM12032L0.iterator();
                                if (it3.hasNext()) {
                                    bf2.m1136e();
                                    return null;
                                }
                                next = it3.next();
                                if (it3.hasNext()) {
                                    d9 = ((e70) next).f7235a;
                                    do {
                                        next2 = it3.next();
                                        d10 = ((e70) next2).f7235a;
                                        if (Double.compare(d9, d10) > 0) {
                                            next = next2;
                                            d9 = d10;
                                        }
                                    } while (it3.hasNext());
                                }
                                e70 e70Var3 = (e70) next;
                                double[] dArr28 = i70.f13933a;
                                double[] dArrM4894c3 = i70.m4894c(e70Var3.f7235a * 0.7d, e70Var3.f7236b * 0.65d, e70Var3.f7237c * 0.65d);
                                it4 = r00.m9060L(iArr).iterator();
                                dHypot = d3;
                                while (((r04) it4).f29677k) {
                                    int iNextInt3 = ((l04) it4).nextInt() * 3;
                                    dHypot += Math.hypot(dArr9[iNextInt3 + 1], dArr9[iNextInt3 + 2]);
                                }
                                float[] fArr5 = {(float) dArrM4894c3[0], (float) dArrM4894c3[1], (float) dArrM4894c3[2], (float) nv4.m7750i(((dHypot / d5) * 0.7d) + ((1.0d - d6) * 0.5d) + 0.18d, 0.18d, 0.85d)};
                                dArr7 = new double[]{0.1d, 0.5d, 0.9d, 0.99d};
                                arrayList2 = new ArrayList(4);
                                while (i14 < 4) {
                                    arrayList2.add(Double.valueOf(dArr14[(int) (4095.0d * dArr7[i14])]));
                                }
                                return new pq7(new pz1(c0765ulM11949Y, new b70(fArr, fArr2, fArr5, listM12032L0, d6, d8, xb1.m12037Q0(arrayList2))));
                            }
                            int iNextInt4 = ((l04) it).nextInt();
                            double[] dArr29 = dArr4[iNextInt4];
                            double d114 = dArr5[iNextInt4][5];
                            double d115 = d;
                            arrayList.add(new e70(dArr29[0], dArr29[1], dArr29[2], d114 / 4096.0d, dArr29[3], dArr29[4], Math.sqrt(dArr6[iNextInt4][0] / Math.max(d115, d114)), Math.sqrt(dArr6[iNextInt4][1] / Math.max(d115, d114))));
                            d = 1.0d;
                        }
                    }
                }
                break;
            case 12:
                yy4.m12769w(obj);
                az0 az0Var = (az0) this.f42955n;
                if (az0Var != null && (w73Var = az0Var.f1867b) != null) {
                    w73Var.mo240b();
                }
                return dc9.f5870a;
            case 13:
                yy4.m12769w(obj);
                ((r49) this.f42955n).m9203b(null);
                return dc9.f5870a;
            case 14:
                yy4.m12769w(obj);
                id4 id4Var = (id4) this.f42955n;
                mg8 mg8Var = id4Var.f14372b;
                do {
                    value = mg8Var.getValue();
                    hd4Var = (hd4) value;
                    if (hd4Var == null || !z14.m12812k(hd4Var.f12567a, id4Var.f14371a.mo240b())) {
                        hd4Var = null;
                    }
                } while (!mg8Var.m7179k(value, hd4Var));
                return dc9.f5870a;
            case 15:
                yy4.m12769w(obj);
                aw3 aw3Var = (aw3) this.f42955n;
                xf8 xf8Var = aw3Var.f1761q;
                if (xf8Var == null || !xf8Var.mo892g()) {
                    aw3Var.f1761q = e65.m2776G(r00.m9066R(aw3Var), null, null, new rv3(aw3Var, null, (byte) 1), 3);
                }
                return dc9.f5870a;
            case 16:
                yy4.m12769w(obj);
                ((C0432lm) ((zg5) this.f42955n).f43350a).reset();
                return dc9.f5870a;
            case 17:
                yy4.m12769w(obj);
                ((gy5) this.f42955n).m4325i(0.0f);
                return dc9.f5870a;
            case 18:
                yy4.m12769w(obj);
                a56 a56Var = (a56) this.f42955n;
                TextClassifier textClassifierM4180d = gn1.m4180d(a56Var.f175b, a56Var.f176c);
                a56Var.f179f = textClassifierM4180d;
                return textClassifierM4180d;
            case 19:
                yy4.m12769w(obj);
                al6 al6Var = (al6) this.f42955n;
                if (!al6Var.f1033k && (zk6Var = al6Var.f1029g) != null && !zk6Var.equals(al6Var.m375a())) {
                    al6Var.m376b();
                }
                return dc9.f5870a;
            case 20:
                yy4.m12769w(obj);
                ms6 ms6Var = (ms6) this.f42955n;
                se7 se7Var = ms6Var.f22716i;
                if (((fs6) se7Var.f32186i.getValue()).f9947y && !((fs6) se7Var.f32186i.getValue()).f9931i) {
                    ms6Var.m7327v();
                }
                return dc9.f5870a;
            case 21:
                yy4.m12769w(obj);
                ((n47) this.f42955n).m7413t();
                return dc9.f5870a;
            case 22:
                yy4.m12769w(obj);
                ((b87) this.f42955n).f2272b.m11923k();
                return dc9.f5870a;
            case 23:
                yy4.m12769w(obj);
                ((oi7) this.f42955n).m8041t();
                return dc9.f5870a;
            case 24:
                yy4.m12769w(obj);
                it7 it7Var = (it7) this.f42955n;
                if (!it7Var.f15205p) {
                    it7Var.f15205p = true;
                    id0 id0Var = it7Var.f15191b;
                    id0Var.f14323q = it7Var.f15204o;
                    t27 t27Var = it7Var.f15203n;
                    se7 se7Var2 = id0Var.f14322p;
                    mg8 mg8Var2 = it7Var.f15201l;
                    l86 l86Var = it7Var.f15194e;
                    se7 se7Var3 = l86Var.f19399y;
                    t17 t17Var = it7Var.f15193d;
                    se7 se7Var4 = t17Var.f33237j;
                    v71 v71Var = l86Var.f19304C;
                    se7 se7Var5 = id0Var.f14320n;
                    bs7 bs7Var = new bs7(0, t17Var, t17.class, "credentialsChanged", "credentialsChanged()V", 0, (byte) 7);
                    C0092cf c0092cf = new C0092cf(it7Var, null, (byte) 19);
                    et7 et7Var = new et7(it7Var, null, (byte) 0);
                    C0548or c0548or = new C0548or(it7Var, null, (byte) 1);
                    C0389kg c0389kg = new C0389kg(it7Var, null, (byte) 9);
                    C0383ka c0383ka = new C0383ka(it7Var, null, (byte) 4);
                    t27Var.getClass();
                    mg8Var2.getClass();
                    se7Var3.getClass();
                    v71Var.getClass();
                    xf8 xf8Var2 = t27Var.f33288g;
                    if (xf8Var2 == null || !xf8Var2.mo892g()) {
                        f11 f11VarM3814c = fy5.m3814c(Integer.MAX_VALUE, 6, null);
                        long j = t27Var.f33290i + 1;
                        t27Var.f33290i = j;
                        t27Var.f33289h = f11VarM3814c;
                        db1 db1Var = t27Var.f33283b;
                        s27 s27Var = new s27(t27Var, f11VarM3814c, se7Var2, mg8Var2, se7Var3, se7Var4, c0092cf, et7Var, c0548or, c0389kg, c0383ka, se7Var5, bs7Var, j, v71Var, null);
                        b = 3;
                        r3 = 0;
                        t27Var.f33288g = e65.m2776G(db1Var, null, null, s27Var, 3);
                    } else {
                        r3 = 0;
                        b = 3;
                    }
                    e65.m2776G(r00.m9066R(it7Var), r3, r3, new et7(it7Var, r3, (byte) 2), b);
                    e65.m2776G(r00.m9066R(it7Var), r3, r3, new et7(it7Var, r3, b), b);
                    e65.m2776G(r00.m9066R(it7Var), r3, r3, new et7(it7Var, r3, (byte) 4), b);
                }
                return dc9.f5870a;
            case 25:
                yy4.m12769w(obj);
                ((ad7) this.f42955n).m255g();
                return dc9.f5870a;
            case 26:
                dc9 dc9Var = dc9.f5870a;
                yy4.m12769w(obj);
                r39 r39Var = (r39) this.f42955n;
                LinkedHashMap linkedHashMap = r39Var.f29940r;
                r39Var.m9199m();
                if (!r39Var.f29945w && r39Var.f29944v.f17238a != null) {
                    for (s39 s39Var : xb1.m12040T0(r39Var.f29939q.keySet())) {
                        l39 l39Var = (l39) linkedHashMap.get(s39Var);
                        if (l39Var == null || !l39Var.f19098b) {
                            l39 l39Var2 = (l39) linkedHashMap.remove(s39Var);
                            if (l39Var2 != null) {
                                l39Var2.f19099c.mo895i(null);
                            }
                            mg8 mg8Var3 = r39Var.f29935m;
                            Map map2 = (Map) mg8Var3.getValue();
                            u39 u39Var = (u39) ((Map) mg8Var3.getValue()).get(s39Var);
                            if (u39Var == null) {
                                u39Var = new u39();
                            }
                            u39 u39VarM10602a = u39.m10602a(u39Var, false, false, false, false, null, 5);
                            map2.getClass();
                            if (map2.isEmpty()) {
                                mapSingletonMap = Collections.singletonMap(s39Var, u39VarM10602a);
                                mapSingletonMap.getClass();
                            } else {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                                linkedHashMap2.put(s39Var, u39VarM10602a);
                                mapSingletonMap = linkedHashMap2;
                            }
                            mg8Var3.m7181m(null, mapSingletonMap);
                            r39Var.m9197k(s39Var);
                        } else {
                            r39Var.f29941s.add(s39Var);
                        }
                    }
                }
                return dc9Var;
            default:
                yy4.m12769w(obj);
                mg8 mg8Var4 = ((op9) this.f42955n).f26054g;
                do {
                    value2 = mg8Var4.getValue();
                } while (!mg8Var4.m7179k(value2, kp9.m6375a((kp9) value2, null, null, 0L, null, false, false, false, false, null, false, false, null, null, false, null, 63487)));
                return dc9.f5870a;
        }
    }
}
