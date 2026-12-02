package p000;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vf0 {

    /* JADX INFO: renamed from: a */
    public final long f36990a;

    public vf0(long j) {
        this.f36990a = j;
    }

    /* JADX INFO: renamed from: a */
    public static vf0 m11011a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    vf0 vf0Var = jsonReader.peek() == JsonToken.STRING ? new vf0(Long.parseLong(jsonReader.nextString())) : new vf0(jsonReader.nextLong());
                    jsonReader.close();
                    return vf0Var;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof vf0) && this.f36990a == ((vf0) obj).f36990a;
    }

    public final int hashCode() {
        long j = this.f36990a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return ml1.m7223k(this.f36990a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
