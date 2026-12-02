package p000;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r02 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f29670a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s02 f29671b;

    public /* synthetic */ r02(s02 s02Var, byte b) {
        this.f29670a = b;
        this.f29671b = s02Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f29670a) {
            case 0:
                s02 s02Var = this.f29671b;
                synchronized (s02Var) {
                    lf3 lf3Var = (lf3) s02Var.f31375a.get();
                    ArrayList arrayListM6800a = lf3Var.m6800a();
                    synchronized (lf3Var) {
                        try {
                            lf3Var.f19678a.m6523a(new va3(lf3Var, (byte) 9));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < arrayListM6800a.size(); i++) {
                        of0 of0Var = (of0) arrayListM6800a.get(i);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("agent", of0Var.f25286a);
                        jSONObject.put("dates", new JSONArray((Collection) of0Var.f25287b));
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("heartbeats", jSONArray);
                    jSONObject2.put("version", "2");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                    try {
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                        try {
                            gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                            gZIPOutputStream.close();
                            base64OutputStream.close();
                            string = byteArrayOutputStream.toString("UTF-8");
                        } catch (Throwable th2) {
                            try {
                                gZIPOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            base64OutputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                }
                return string;
            default:
                s02 s02Var2 = this.f29671b;
                synchronized (s02Var2) {
                    lf3 lf3Var2 = (lf3) s02Var2.f31375a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM11813a = ((x22) s02Var2.f31377c.get()).m11813a();
                    synchronized (lf3Var2) {
                        try {
                            lf3Var2.f19678a.m6523a(new kf3(lf3Var2, lf3.m6797b(jCurrentTimeMillis), strM11813a, new fv6(strM11813a), (byte) 0));
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
                return null;
        }
    }
}
