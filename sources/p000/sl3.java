package p000;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sl3 implements Closeable {

    /* JADX INFO: renamed from: l */
    public static final Logger f32509l;

    /* JADX INFO: renamed from: i */
    public final ue7 f32510i;

    /* JADX INFO: renamed from: j */
    public final rl3 f32511j;

    /* JADX INFO: renamed from: k */
    public final zk3 f32512k;

    static {
        Logger logger = Logger.getLogger(il3.class.getName());
        logger.getClass();
        f32509l = logger;
    }

    public sl3(ue7 ue7Var) {
        this.f32510i = ue7Var;
        rl3 rl3Var = new rl3(ue7Var);
        this.f32511j = rl3Var;
        this.f32512k = new zk3(rl3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f32510i.close();
    }

    /* JADX WARN: Code duplicated, block: B:179:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02df  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e6 A[Catch: all -> 0x02ed, TRY_LEAVE, TryCatch #7 {, blocks: (B:188:0x02e0, B:190:0x02e6), top: B:233:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:224:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105  */
    /* JADX WARN: Code duplicated, block: B:75:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x015b  */
    /* JADX INFO: renamed from: f */
    public final boolean m9889f(boolean z, C0199fa c0199fa) throws Exception {
        pl3 pl3Var;
        wl3 wl3VarM8444i;
        k41 k41VarM10702g;
        pl3 pl3Var2;
        try {
            this.f32510i.m10700V(9L);
            int iM10830m = ux9.m10830m(this.f32510i);
            if (iM10830m > 16384) {
                bf2.m1141l(ov6.m8185m(iM10830m, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i = this.f32510i.readByte() & 255;
            byte b = this.f32510i.readByte();
            int i2 = b & 255;
            int iM10703i = this.f32510i.m10703i();
            int i3 = Integer.MAX_VALUE & iM10703i;
            if (i != 8) {
                Logger logger = f32509l;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(il3.m5139b(true, i3, iM10830m, i, i2));
                }
            }
            if (z && i != 4) {
                bf2.m1144o(il3.m5138a(i), "Expected a SETTINGS frame but was ");
                return false;
            }
            zq2 zq2Var = null;
            switch (i) {
                case 0:
                    m9890g(c0199fa, iM10830m, i2, i3);
                    return true;
                case 1:
                    m9892j(c0199fa, iM10830m, i2, i3);
                    return true;
                case 2:
                    if (iM10830m != 5) {
                        bf2.m1141l(tc5.m10168k(iM10830m, "TYPE_PRIORITY length: ", " != 5"));
                        return false;
                    }
                    if (i3 == 0) {
                        bf2.m1141l("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    ue7 ue7Var = this.f32510i;
                    ue7Var.m10703i();
                    ue7Var.readByte();
                    return true;
                case 3:
                    if (iM10830m != 4) {
                        bf2.m1141l(tc5.m10168k(iM10830m, "TYPE_RST_STREAM length: ", " != 4"));
                        return false;
                    }
                    if (i3 == 0) {
                        bf2.m1141l("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int iM10703i2 = this.f32510i.m10703i();
                    zq2.f43745j.getClass();
                    for (zq2 zq2Var2 : zq2.values()) {
                        if (zq2Var2.f43753i == iM10703i2) {
                            zq2Var = zq2Var2;
                            if (zq2Var != null) {
                                bf2.m1141l(ov6.m8185m(iM10703i2, "TYPE_RST_STREAM unexpected error code: "));
                                return false;
                            }
                            pl3Var = (pl3) c0199fa.f9055k;
                            if (i3 == 0 && (iM10703i & 1) == 0) {
                                yq8.m12711c(pl3Var.f27441q, pl3Var.f27435k + '[' + i3 + "] onReset", 0L, new jl3(pl3Var, i3, zq2Var, (byte) 2), 6);
                                return true;
                            }
                            wl3VarM8444i = pl3Var.m8444i(i3);
                            if (wl3VarM8444i != null) {
                                synchronized (wl3VarM8444i) {
                                    if (wl3VarM8444i.m11582h() == null) {
                                        wl3VarM8444i.f38931t = zq2Var;
                                        wl3VarM8444i.notifyAll();
                                    }
                                    break;
                                }
                                return true;
                            }
                            return true;
                        }
                    }
                    if (zq2Var != null) {
                        bf2.m1141l(ov6.m8185m(iM10703i2, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    pl3Var = (pl3) c0199fa.f9055k;
                    if (i3 == 0) {
                    }
                    wl3VarM8444i = pl3Var.m8444i(i3);
                    if (wl3VarM8444i != null) {
                        synchronized (wl3VarM8444i) {
                            if (wl3VarM8444i.m11582h() == null) {
                                wl3VarM8444i.f38931t = zq2Var;
                                wl3VarM8444i.notifyAll();
                                break;
                            }
                            return true;
                        }
                    }
                    return true;
                case 4:
                    ue7 ue7Var2 = this.f32510i;
                    if (i3 != 0) {
                        bf2.m1141l("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) != 0) {
                        if (iM10830m != 0) {
                            bf2.m1141l("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (iM10830m % 6 != 0) {
                        bf2.m1141l(ov6.m8185m(iM10830m, "TYPE_SETTINGS length % 6 != 0: "));
                        return false;
                    }
                    s68 s68Var = new s68();
                    q04 q04VarM7739C = nv4.m7739C(6, nv4.m7740D(0, iM10830m));
                    int i4 = q04VarM7739C.f28185i;
                    int i5 = q04VarM7739C.f28186j;
                    int i6 = q04VarM7739C.f28187k;
                    if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                        while (true) {
                            short sM10706p = ue7Var2.m10706p();
                            byte[] bArr = ux9.f36267a;
                            int i7 = sM10706p & 65535;
                            int iM10703i3 = ue7Var2.m10703i();
                            if (i7 != 2) {
                                if (i7 != 4) {
                                    if (i7 == 5 && (iM10703i3 < 16384 || iM10703i3 > 16777215)) {
                                        bf2.m1141l(ov6.m8185m(iM10703i3, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                        return false;
                                    }
                                } else if (iM10703i3 < 0) {
                                    bf2.m1141l("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (iM10703i3 != 0 && iM10703i3 != 1) {
                                bf2.m1141l("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            s68Var.m9639b(i7, iM10703i3);
                            if (i4 != i5) {
                                i4 += i6;
                            }
                        }
                    }
                    pl3 pl3Var3 = (pl3) c0199fa.f9055k;
                    yq8.m12711c(pl3Var3.f27440p, ov6.m8187o(new StringBuilder(), pl3Var3.f27435k, " applyAndAckSettings"), 0L, new ee1(c0199fa, s68Var, (byte) 27), 6);
                    return true;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    m9893l(c0199fa, iM10830m, i2, i3);
                    return true;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    if (iM10830m != 8) {
                        bf2.m1141l(ov6.m8185m(iM10830m, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i3 != 0) {
                        bf2.m1141l("TYPE_PING streamId != 0");
                        return false;
                    }
                    final int iM10703i4 = this.f32510i.m10703i();
                    final int iM10703i5 = this.f32510i.m10703i();
                    i = (b & 1) != 0 ? 1 : 0;
                    pl3 pl3Var4 = (pl3) c0199fa.f9055k;
                    if (i == 0) {
                        yq8 yq8Var = pl3Var4.f27440p;
                        String strM8187o = ov6.m8187o(new StringBuilder(), ((pl3) c0199fa.f9055k).f27435k, " ping");
                        final pl3 pl3Var5 = (pl3) c0199fa.f9055k;
                        yq8.m12711c(yq8Var, strM8187o, 0L, new w73() { // from class: ol3
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                pl3 pl3Var6 = pl3Var5;
                                try {
                                    pl3Var6.f27430E.m12229p(iM10703i4, iM10703i5, true);
                                } catch (IOException e) {
                                    zq2 zq2Var3 = zq2.f43747l;
                                    pl3Var6.m8442f(zq2Var3, zq2Var3, e);
                                }
                                return dc9.f5870a;
                            }
                        }, 6);
                        return true;
                    }
                    synchronized (pl3Var4) {
                        try {
                            if (iM10703i4 == 1) {
                                pl3Var4.f27444t++;
                            } else if (iM10703i4 == 2) {
                                pl3Var4.f27446v++;
                            } else if (iM10703i4 == 3) {
                                pl3Var4.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (iM10830m < 8) {
                        bf2.m1141l(ov6.m8185m(iM10830m, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i3 != 0) {
                        bf2.m1141l("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int iM10703i6 = this.f32510i.m10703i();
                    int iM10703i7 = this.f32510i.m10703i();
                    int i8 = iM10830m - 8;
                    zq2.f43745j.getClass();
                    for (zq2 zq2Var3 : zq2.values()) {
                        if (zq2Var3.f43753i == iM10703i7) {
                            zq2Var = zq2Var3;
                            if (zq2Var != null) {
                                bf2.m1141l(ov6.m8185m(iM10703i7, "TYPE_GOAWAY unexpected error code: "));
                                return false;
                            }
                            k41VarM10702g = k41.f17258l;
                            if (i8 > 0) {
                                k41VarM10702g = this.f32510i.m10702g(i8);
                            }
                            k41VarM10702g.getClass();
                            k41VarM10702g.mo1486d();
                            pl3Var2 = (pl3) c0199fa.f9055k;
                            synchronized (pl3Var2) {
                                Object[] array = pl3Var2.f27434j.values().toArray(new wl3[0]);
                                pl3Var2.f27438n = true;
                            }
                            for (wl3 wl3Var : (wl3[]) array) {
                                if (wl3Var.f38920i <= iM10703i6 && wl3Var.m11583i()) {
                                    zq2 zq2Var4 = zq2.f43750o;
                                    synchronized (wl3Var) {
                                        if (wl3Var.m11582h() == null) {
                                            wl3Var.f38931t = zq2Var4;
                                            wl3Var.notifyAll();
                                        }
                                        break;
                                    }
                                    ((pl3) c0199fa.f9055k).m8444i(wl3Var.f38920i);
                                }
                            }
                            return true;
                        }
                    }
                    if (zq2Var != null) {
                        bf2.m1141l(ov6.m8185m(iM10703i7, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    k41VarM10702g = k41.f17258l;
                    if (i8 > 0) {
                        k41VarM10702g = this.f32510i.m10702g(i8);
                    }
                    k41VarM10702g.getClass();
                    k41VarM10702g.mo1486d();
                    pl3Var2 = (pl3) c0199fa.f9055k;
                    synchronized (pl3Var2) {
                        Object[] array2 = pl3Var2.f27434j.values().toArray(new wl3[0]);
                        pl3Var2.f27438n = true;
                        while (i < r13) {
                            if (wl3Var.f38920i <= iM10703i6) {
                            }
                        }
                        return true;
                    }
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    try {
                        if (iM10830m != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + iM10830m);
                        }
                        long jM10703i = ((long) this.f32510i.m10703i()) & 2147483647L;
                        if (jM10703i == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        Logger logger2 = f32509l;
                        if (logger2.isLoggable(Level.FINE)) {
                            logger2.fine(il3.m5140c(i3, iM10830m, jM10703i, true));
                        }
                        pl3 pl3Var6 = (pl3) c0199fa.f9055k;
                        if (i3 == 0) {
                            synchronized (pl3Var6) {
                                pl3Var6.f27428C += jM10703i;
                                pl3Var6.notifyAll();
                            }
                            return true;
                        }
                        wl3 wl3VarM8443g = pl3Var6.m8443g(i3);
                        if (wl3VarM8443g != null) {
                            synchronized (wl3VarM8443g) {
                                wl3VarM8443g.f38924m += jM10703i;
                                if (jM10703i > 0) {
                                    wl3VarM8443g.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        f32509l.fine(il3.m5139b(true, i3, iM10830m, 8, i2));
                        throw e;
                    }
                default:
                    this.f32510i.m10711y(iM10830m);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9890g(C0199fa c0199fa, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            bf2.m1141l("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = true;
        if ((i2 & 1) == 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            bf2.m1141l("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.f32510i.readByte();
            byte[] bArr = ux9.f36267a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int iM11838G = C0860x5.m11838G(i, i2, i4);
        ue7 ue7Var = this.f32510i;
        pl3 pl3Var = (pl3) c0199fa.f9055k;
        if (i3 != 0 && (i3 & 1) == 0) {
            s01 s01Var = new s01();
            long j = iM11838G;
            ue7Var.m10700V(j);
            ue7Var.mo1811L(j, s01Var);
            yq8.m12711c(pl3Var.f27441q, pl3Var.f27435k + '[' + i3 + "] onData", 0L, new ll3(pl3Var, i3, s01Var, iM11838G, z3), 6);
        } else {
            wl3 wl3VarM8443g = pl3Var.m8443g(i3);
            if (wl3VarM8443g == null) {
                ((pl3) c0199fa.f9055k).m8448t(i3, zq2.f43747l);
                long j2 = iM11838G;
                ((pl3) c0199fa.f9055k).m8446l(j2);
                ue7Var.m10711y(j2);
            } else {
                TimeZone timeZone = wx9.f39436a;
                ul3 ul3Var = wl3VarM8443g.f38927p;
                long j3 = iM11838G;
                ul3Var.getClass();
                long j4 = j3;
                while (true) {
                    wl3 wl3Var = ul3Var.f35839n;
                    if (j4 <= 0) {
                        TimeZone timeZone2 = wx9.f39436a;
                        wl3Var.f38921j.m8446l(j3);
                        ul3Var.f35839n.f38921j.f27448x.getClass();
                        break;
                    }
                    synchronized (wl3Var) {
                        z = ul3Var.f35835j;
                        z2 = ul3Var.f35837l.f31374j + j4 > ul3Var.f35834i;
                    }
                    if (z2) {
                        ue7Var.m10711y(j4);
                        ul3Var.f35839n.m11581g(zq2.f43749n);
                        break;
                    }
                    if (z) {
                        ue7Var.m10711y(j4);
                        break;
                    }
                    long jMo1811L = ue7Var.mo1811L(j4, ul3Var.f35836k);
                    if (jMo1811L == -1) {
                        throw new EOFException();
                    }
                    j4 -= jMo1811L;
                    wl3 wl3Var2 = ul3Var.f35839n;
                    synchronized (wl3Var2) {
                        if (ul3Var.f35838m) {
                            ul3Var.f35836k.m9472f();
                        } else {
                            s01 s01Var2 = ul3Var.f35837l;
                            boolean z4 = s01Var2.f31374j == 0;
                            s01Var2.m9465Y(ul3Var.f35836k);
                            if (z4) {
                                wl3Var2.notifyAll();
                            }
                        }
                    }
                }
                if (z3) {
                    wl3VarM8443g.m11585k(af3.f691j, true);
                }
            }
        }
        this.f32510i.m10711y(i4);
    }

    /* JADX INFO: renamed from: i */
    public final List m9891i(int i, int i2, int i3, int i4) throws IOException {
        rl3 rl3Var = this.f32511j;
        rl3Var.f30697m = i;
        rl3Var.f30694j = i;
        rl3Var.f30698n = i2;
        rl3Var.f30695k = i3;
        rl3Var.f30696l = i4;
        zk3 zk3Var = this.f32512k;
        ue7 ue7Var = zk3Var.f43496c;
        ArrayList arrayList = zk3Var.f43495b;
        while (!ue7Var.m10707r()) {
            byte b = ue7Var.readByte();
            byte[] bArr = ux9.f36267a;
            int i5 = b & 255;
            if (i5 == 128) {
                bf2.m1141l("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iM12990e = zk3Var.m12990e(i5, 127);
                int i6 = iM12990e - 1;
                if (i6 >= 0) {
                    te3[] te3VarArr = bl3.f2909a;
                    if (i6 <= te3VarArr.length - 1) {
                        arrayList.add(te3VarArr[i6]);
                    }
                }
                int length = zk3Var.f43498e + 1 + (i6 - bl3.f2909a.length);
                if (length >= 0) {
                    te3[] te3VarArr2 = zk3Var.f43497d;
                    if (length < te3VarArr2.length) {
                        te3 te3Var = te3VarArr2[length];
                        te3Var.getClass();
                        arrayList.add(te3Var);
                    }
                }
                bf2.m1141l(ov6.m8185m(iM12990e, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                te3[] te3VarArr3 = bl3.f2909a;
                k41 k41VarM12989d = zk3Var.m12989d();
                bl3.m1211a(k41VarM12989d);
                zk3Var.m12988c(new te3(k41VarM12989d, zk3Var.m12989d()));
            } else if ((b & 64) == 64) {
                zk3Var.m12988c(new te3(zk3Var.m12987b(zk3Var.m12990e(i5, 63) - 1), zk3Var.m12989d()));
            } else if ((b & 32) == 32) {
                int iM12990e2 = zk3Var.m12990e(i5, 31);
                zk3Var.f43494a = iM12990e2;
                if (iM12990e2 < 0 || iM12990e2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + zk3Var.f43494a);
                }
                int i7 = zk3Var.f43500g;
                if (iM12990e2 < i7) {
                    if (iM12990e2 == 0) {
                        te3[] te3VarArr4 = zk3Var.f43497d;
                        r00.m9052D(0, te3VarArr4.length, null, te3VarArr4);
                        zk3Var.f43498e = zk3Var.f43497d.length - 1;
                        zk3Var.f43499f = 0;
                        zk3Var.f43500g = 0;
                    } else {
                        zk3Var.m12986a(i7 - iM12990e2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                te3[] te3VarArr5 = bl3.f2909a;
                k41 k41VarM12989d2 = zk3Var.m12989d();
                bl3.m1211a(k41VarM12989d2);
                arrayList.add(new te3(k41VarM12989d2, zk3Var.m12989d()));
            } else {
                arrayList.add(new te3(zk3Var.m12987b(zk3Var.m12990e(i5, 15) - 1), zk3Var.m12989d()));
            }
        }
        List listM12040T0 = xb1.m12040T0(arrayList);
        arrayList.clear();
        return listM12040T0;
    }

    /* JADX INFO: renamed from: j */
    public final void m9892j(C0199fa c0199fa, int i, int i2, int i3) throws Throwable {
        int i4;
        int i5;
        pl3 pl3Var;
        if (i3 == 0) {
            bf2.m1141l("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = true;
        if ((i2 & 1) == 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            byte b = this.f32510i.readByte();
            byte[] bArr = ux9.f36267a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            ue7 ue7Var = this.f32510i;
            ue7Var.m10703i();
            ue7Var.readByte();
            byte[] bArr2 = ux9.f36267a;
            i5 = i - 5;
        } else {
            i5 = i;
        }
        List listM9891i = m9891i(C0860x5.m11838G(i5, i2, i4), i4, i2, i3);
        pl3 pl3Var2 = (pl3) c0199fa.f9055k;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            yq8.m12711c(pl3Var2.f27441q, pl3Var2.f27435k + '[' + i3 + "] onHeaders", 0L, new jl3(pl3Var2, i3, listM9891i, z2), 6);
            return;
        }
        synchronized (pl3Var2) {
            try {
                wl3 wl3VarM8443g = pl3Var2.m8443g(i3);
                if (wl3VarM8443g != null) {
                    wl3VarM8443g.m11585k(wx9.m11721g(listM9891i), z2);
                    return;
                }
                if (pl3Var2.f27438n || i3 <= pl3Var2.f27436l || i3 % 2 == pl3Var2.f27437m % 2) {
                    return;
                }
                pl3Var = pl3Var2;
                try {
                    wl3 wl3Var = new wl3(i3, pl3Var, false, z2, wx9.m11721g(listM9891i));
                    pl3Var.f27436l = i3;
                    pl3Var.f27434j.put(Integer.valueOf(i3), wl3Var);
                    yq8.m12711c(pl3Var.f27439o.m13093d(), pl3Var.f27435k + '[' + i3 + "] onStream", 0L, new ee1(pl3Var, wl3Var, (byte) 26), 6);
                    return;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                pl3Var = pl3Var2;
            }
            Throwable th3 = th;
            throw th3;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m9893l(C0199fa c0199fa, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            bf2.m1141l("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.f32510i.readByte();
            byte[] bArr = ux9.f36267a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int iM10703i = this.f32510i.m10703i() & Integer.MAX_VALUE;
        List listM9891i = m9891i(C0860x5.m11838G(i - 4, i2, i4), i4, i2, i3);
        pl3 pl3Var = (pl3) c0199fa.f9055k;
        synchronized (pl3Var) {
            if (pl3Var.f27432G.contains(Integer.valueOf(iM10703i))) {
                pl3Var.m8448t(iM10703i, zq2.f43747l);
                return;
            }
            pl3Var.f27432G.add(Integer.valueOf(iM10703i));
            yq8.m12711c(pl3Var.f27441q, pl3Var.f27435k + '[' + iM10703i + "] onRequest", 0L, new jl3(pl3Var, iM10703i, listM9891i, (byte) 1), 6);
        }
    }
}
