package p000;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t03 {

    /* JADX INFO: renamed from: a */
    public static final fv4 f33177a = new fv4(2);

    /* JADX INFO: renamed from: b */
    public static final C0878xn f33178b = new C0878xn((byte) 2);

    /* JADX INFO: renamed from: a */
    public static xa1 m9986a(Context context, List list) {
        xa1 xa1Var;
        String str;
        Typeface typefaceM10128c;
        f95.m3337e("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                u03 u03Var = (u03) list.get(i);
                if (Build.VERSION.SDK_INT < 31 || (typefaceM10128c = t99.m10128c((str = u03Var.f34935e))) == null || t99.m10129d(typefaceM10128c) == null) {
                    ProviderInfo providerInfoM9987b = m9987b(context.getPackageManager(), u03Var, context.getResources());
                    if (providerInfoM9987b == null) {
                        xa1Var = new xa1((byte) 3);
                        return xa1Var;
                    }
                    arrayList.add(m9988c(context, u03Var, providerInfoM9987b.authority));
                } else {
                    arrayList.add(new r13[]{new r13(str, u03Var.f34936f)});
                }
            }
            xa1Var = new xa1(arrayList);
            return xa1Var;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: b */
    public static ProviderInfo m9987b(PackageManager packageManager, u03 u03Var, Resources resources) {
        C0878xn c0878xn = f33178b;
        fv4 fv4Var = f33177a;
        f95.m3337e("FontProvider.getProvider");
        try {
            List listM6274K = u03Var.f34934d;
            String str = u03Var.f34931a;
            String str2 = u03Var.f34932b;
            if (listM6274K == null) {
                listM6274K = kg3.m6274K(resources, 0);
            }
            s03 s03Var = new s03();
            s03Var.f31380a = str;
            s03Var.f31381b = str2;
            s03Var.f31382c = listM6274K;
            ProviderInfo providerInfoResolveContentProvider = (ProviderInfo) fv4Var.m3681c(s03Var);
            if (providerInfoResolveContentProvider == null) {
                providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
                if (providerInfoResolveContentProvider == null) {
                    throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
                }
                if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
                    throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
                }
                Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                Collections.sort(arrayList, c0878xn);
                for (int i = 0; i < listM6274K.size(); i++) {
                    ArrayList arrayList2 = new ArrayList((Collection) listM6274K.get(i));
                    Collections.sort(arrayList2, c0878xn);
                    if (arrayList.size() == arrayList2.size()) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList.size()) {
                                fv4Var.m3682d(s03Var, providerInfoResolveContentProvider);
                            } else {
                                if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                }
                Trace.endSection();
                return null;
            }
            Trace.endSection();
            return providerInfoResolveContentProvider;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static r13[] m9988c(Context context, u03 u03Var, String str) {
        f95.m3337e("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
            Cursor cursorQuery = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                f95.m3337e("ContentQueryWrapper.query");
                try {
                    String[] strArr2 = {u03Var.f34933c};
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException e) {
                            Log.w("FontsProvider", "Unable to query the content provider", e);
                        }
                    }
                    Trace.endSection();
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                        while (cursorQuery.moveToNext()) {
                            int i = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                            arrayList2.add(new r13(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, u03Var.f34936f, i));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                    r13[] r13VarArr = (r13[]) arrayList.toArray(new r13[0]);
                    Trace.endSection();
                    return r13VarArr;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
