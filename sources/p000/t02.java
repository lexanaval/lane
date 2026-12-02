package p000;

import android.net.TrafficStats;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t02 extends fv0 {

    /* JADX INFO: renamed from: b */
    public final d65 f33169b;

    /* JADX INFO: renamed from: c */
    public final d65 f33170c;

    /* JADX INFO: renamed from: d */
    public HttpURLConnection f33171d;

    /* JADX INFO: renamed from: e */
    public InputStream f33172e;

    /* JADX INFO: renamed from: f */
    public boolean f33173f;

    /* JADX INFO: renamed from: g */
    public int f33174g;

    /* JADX INFO: renamed from: h */
    public long f33175h;

    /* JADX INFO: renamed from: i */
    public long f33176i;

    public t02(d65 d65Var) {
        super(true);
        this.f33169b = d65Var;
        this.f33170c = new d65((byte) 12);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7 A[Catch: NumberFormatException -> 0x00f6, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x00f6, blocks: (B:25:0x00b1, B:30:0x00d7), top: B:99:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0168  */
    /* JADX WARN: Code duplicated, block: B:99:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00d7, please report this as an issue */
    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) throws ut2 {
        boolean z;
        long jMax;
        Matcher matcher;
        long j;
        long j2 = 0;
        this.f33176i = 0L;
        this.f33175h = 0L;
        m3674e();
        try {
            Thread threadCurrentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId()));
            HttpURLConnection httpURLConnectionM9985h = m9985h(new URL(fv1Var.f10059a.toString()), false, true, fv1Var.f10060b);
            this.f33171d = httpURLConnectionM9985h;
            this.f33174g = httpURLConnectionM9985h.getResponseCode();
            httpURLConnectionM9985h.getResponseMessage();
            int i = this.f33174g;
            long j3 = -1;
            if (i < 200 || i > 299) {
                httpURLConnectionM9985h.getHeaderFields();
                if (this.f33174g == 416) {
                    String headerField = httpURLConnectionM9985h.getHeaderField("Content-Range");
                    Pattern pattern = np3.f24187a;
                    if (TextUtils.isEmpty(headerField)) {
                        z = true;
                    } else {
                        Matcher matcher2 = np3.f24188b.matcher(headerField);
                        if (matcher2.matches()) {
                            z = true;
                            String strGroup = matcher2.group(1);
                            strGroup.getClass();
                            j3 = Long.parseLong(strGroup);
                        } else {
                            z = true;
                        }
                    }
                    if (0 == j3) {
                        this.f33173f = z;
                        m3675f(fv1Var);
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM9985h.getErrorStream();
                try {
                    if (errorStream != null) {
                        int i2 = e41.f7092a;
                        ArrayDeque arrayDeque = new ArrayDeque(20);
                        int i3 = 128;
                        int i4 = 0;
                        loop0: while (true) {
                            if (i4 >= 2147483639) {
                                if (errorStream.read() != -1) {
                                    throw new OutOfMemoryError("input is too large to fit in a byte array");
                                }
                                e41.m2760a(arrayDeque, 2147483639);
                                break;
                            }
                            int iMin = Math.min(i3, 2147483639 - i4);
                            byte[] bArr = new byte[iMin];
                            arrayDeque.add(bArr);
                            int i5 = 0;
                            while (i5 < iMin) {
                                int i6 = errorStream.read(bArr, i5, iMin - i5);
                                if (i6 == -1) {
                                    e41.m2760a(arrayDeque, i4);
                                    break loop0;
                                }
                                i5 += i6;
                                i4 += i6;
                            }
                            long j4 = ((long) i3) * ((long) (i3 < 4096 ? 4 : 2));
                            if (j4 > 2147483647L) {
                                i3 = Integer.MAX_VALUE;
                            } else {
                                i3 = j4 < -2147483648L ? Integer.MIN_VALUE : (int) j4;
                            }
                        }
                    } else {
                        String str = fh9.f9454a;
                    }
                } catch (IOException unused) {
                    String str2 = fh9.f9454a;
                }
                m9984g();
                throw new bn3(ov6.m8185m(this.f33174g, "Response code: "), this.f33174g == 416 ? new eb1() : null);
            }
            httpURLConnectionM9985h.getContentType();
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionM9985h.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase) {
                this.f33175h = -1L;
            } else {
                String headerField2 = httpURLConnectionM9985h.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionM9985h.getHeaderField("Content-Range");
                Pattern pattern2 = np3.f24187a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j2 = 0;
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        C0863x8.m11926A("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                        jMax = -1;
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        matcher = np3.f24187a.matcher(headerField3);
                        if (matcher.matches()) {
                            try {
                                String strGroup2 = matcher.group(2);
                                strGroup2.getClass();
                                long j5 = Long.parseLong(strGroup2);
                                String strGroup3 = matcher.group(1);
                                strGroup3.getClass();
                                j = (j5 - Long.parseLong(strGroup3)) + 1;
                                if (jMax < j2) {
                                    jMax = j;
                                } else if (jMax != j) {
                                    C0863x8.m11952a0("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j);
                                }
                            } catch (NumberFormatException unused3) {
                                C0863x8.m11926A("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                            }
                        }
                    }
                    this.f33175h = jMax != -1 ? jMax : -1L;
                }
                jMax = -1;
                if (!TextUtils.isEmpty(headerField3)) {
                    matcher = np3.f24187a.matcher(headerField3);
                    if (matcher.matches()) {
                        String strGroup4 = matcher.group(2);
                        strGroup4.getClass();
                        long j6 = Long.parseLong(strGroup4);
                        String strGroup5 = matcher.group(1);
                        strGroup5.getClass();
                        j = (j6 - Long.parseLong(strGroup5)) + 1;
                        if (jMax < j2) {
                            jMax = j;
                        } else if (jMax != j) {
                            C0863x8.m11952a0("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                            jMax = Math.max(jMax, j);
                        }
                    }
                }
                this.f33175h = jMax != -1 ? jMax : -1L;
            }
            try {
                this.f33172e = httpURLConnectionM9985h.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f33172e = new GZIPInputStream(this.f33172e);
                }
                this.f33173f = true;
                m3675f(fv1Var);
                return this.f33175h;
            } catch (IOException e) {
                m9984g();
                throw new ut2(e);
            }
        } catch (IOException e2) {
            m9984g();
            throw ut2.m10801a(e2);
        }
    }

    @Override // p000.dv1
    public final void close() {
        try {
            InputStream inputStream = this.f33172e;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = fh9.f9454a;
                    throw new ut2(e);
                }
            }
            this.f33172e = null;
            m9984g();
            if (this.f33173f) {
                this.f33173f = false;
                m3673d();
            }
            this.f33171d = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            this.f33172e = null;
            m9984g();
            if (this.f33173f) {
                this.f33173f = false;
                m3673d();
            }
            this.f33171d = null;
            TrafficStats.clearThreadStatsTag();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9984g() {
        HttpURLConnection httpURLConnection = this.f33171d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C0863x8.m11927B("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final HttpURLConnection m9985h(URL url, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(8000);
        httpURLConnection.setReadTimeout(8000);
        HashMap map2 = new HashMap();
        map2.putAll(this.f33169b.m2258n());
        map2.putAll(this.f33170c.m2258n());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = np3.f24187a;
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(false);
        int i = fv1.f10058c;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 A[Catch: IOException -> 0x0031, TRY_LEAVE, TryCatch #0 {IOException -> 0x0031, blocks: (B:5:0x0004, B:7:0x000d, B:9:0x0016, B:10:0x001c, B:13:0x0027), top: B:18:0x0004 }] */
    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) throws ut2 {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.f33175h;
            if (j != -1) {
                long j2 = j - this.f33176i;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.f33172e;
                    String str = fh9.f9454a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.f33176i += (long) i3;
                        m3672c();
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.f33172e;
                String str2 = fh9.f9454a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                    this.f33176i += (long) i3;
                    m3672c();
                    return i3;
                }
            }
            return -1;
        } catch (IOException e) {
            String str3 = fh9.f9454a;
            throw ut2.m10801a(e);
        }
    }
}
