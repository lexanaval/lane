package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.skiy.lane.R;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: zo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0953zo {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f43660a;

    /* JADX INFO: renamed from: b */
    public Object f43661b;

    /* JADX INFO: renamed from: c */
    public Object f43662c;

    /* JADX INFO: renamed from: d */
    public Object f43663d;

    /* JADX INFO: renamed from: e */
    public Object f43664e;

    /* JADX INFO: renamed from: f */
    public Object f43665f;

    /* JADX INFO: renamed from: g */
    public Object f43666g;

    public C0953zo(byte b) {
        this.f43660a = b;
        switch (b) {
            case 2:
                this.f43661b = new AtomicBoolean(false);
                this.f43662c = new CountDownLatch(1);
                this.f43666g = "PublicSuffixDatabase.list";
                break;
            case 3:
                break;
            default:
                this.f43661b = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
                this.f43662c = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.f43663d = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
                this.f43664e = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
                this.f43665f = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f43666g = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13075a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m13076b(Context context, int i) {
        int iM12344c = xx8.m12344c(context, R.attr.colorControlHighlight);
        int iM12343b = xx8.m12343b(context, R.attr.colorButtonNormal);
        int[] iArr = xx8.f41039b;
        int[] iArr2 = xx8.f41041d;
        int iM10997b = vc1.m10997b(iM12344c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, xx8.f41040c, xx8.f41043f}, new int[]{iM12343b, iM10997b, vc1.m10997b(iM12344c, i), i});
    }

    /* JADX INFO: renamed from: d */
    public static LayerDrawable m13077d(qo7 qo7Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableM8818c = qo7Var.m8818c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableM8818c2 = qo7Var.m8818c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableM8818c instanceof BitmapDrawable) && drawableM8818c.getIntrinsicWidth() == dimensionPixelSize && drawableM8818c.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableM8818c;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableM8818c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM8818c.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableM8818c2 instanceof BitmapDrawable) && drawableM8818c2.getIntrinsicWidth() == dimensionPixelSize && drawableM8818c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableM8818c2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableM8818c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM8818c2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m13078k(C0953zo c0953zo, s06 s06Var, u62 u62Var, int i, int i2, Integer num, int i3) {
        if ((i3 & 64) != 0) {
            num = null;
        }
        c0953zo.m13086j(s06Var, u62Var, i, i2, null, null, num);
    }

    /* JADX INFO: renamed from: n */
    public static void m13079n(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM8815e;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C0666rx.f31264b;
        }
        PorterDuff.Mode mode2 = C0666rx.f31264b;
        synchronized (C0666rx.class) {
            porterDuffColorFilterM8815e = qo7.m8815e(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterM8815e);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021e A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0221  */
    /* JADX WARN: Code duplicated, block: B:104:0x0225 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:105:0x023c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0240  */
    /* JADX WARN: Code duplicated, block: B:112:0x025f A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TRY_LEAVE, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0276 A[Catch: Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, m58 -> 0x0341, qa1 -> 0x035e, kd0 -> 0x037d, CancellationException -> 0x0386, TRY_ENTER, TRY_LEAVE, TryCatch #11 {m58 -> 0x0341, qa1 -> 0x035e, blocks: (B:129:0x02c2, B:132:0x02df, B:133:0x02e8, B:135:0x02ee, B:136:0x0304, B:137:0x030a, B:138:0x0311, B:139:0x0318, B:79:0x01cd, B:83:0x01e3, B:114:0x0276, B:122:0x0293, B:126:0x02a4, B:82:0x01de, B:58:0x0161, B:57:0x015c), top: B:168:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:116:0x027a A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TRY_ENTER, TRY_LEAVE, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0293 A[Catch: Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, m58 -> 0x0341, qa1 -> 0x035e, kd0 -> 0x037d, CancellationException -> 0x0386, TRY_ENTER, TRY_LEAVE, TryCatch #11 {m58 -> 0x0341, qa1 -> 0x035e, blocks: (B:129:0x02c2, B:132:0x02df, B:133:0x02e8, B:135:0x02ee, B:136:0x0304, B:137:0x030a, B:138:0x0311, B:139:0x0318, B:79:0x01cd, B:83:0x01e3, B:114:0x0276, B:122:0x0293, B:126:0x02a4, B:82:0x01de, B:58:0x0161, B:57:0x015c), top: B:168:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0170  */
    /* JADX WARN: Code duplicated, block: B:65:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0193 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TRY_LEAVE, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01db  */
    /* JADX WARN: Code duplicated, block: B:82:0x01de A[Catch: Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, m58 -> 0x0341, qa1 -> 0x035e, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #11 {m58 -> 0x0341, qa1 -> 0x035e, blocks: (B:129:0x02c2, B:132:0x02df, B:133:0x02e8, B:135:0x02ee, B:136:0x0304, B:137:0x030a, B:138:0x0311, B:139:0x0318, B:79:0x01cd, B:83:0x01e3, B:114:0x0276, B:122:0x0293, B:126:0x02a4, B:82:0x01de, B:58:0x0161, B:57:0x015c), top: B:168:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f7 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TRY_ENTER, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0204 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0208 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0210 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0214 A[Catch: m58 -> 0x0289, qa1 -> 0x028e, Exception -> 0x0319, m48 -> 0x0325, IOException -> 0x0339, kd0 -> 0x037d, CancellationException -> 0x0386, TryCatch #9 {m58 -> 0x0289, qa1 -> 0x028e, blocks: (B:15:0x0059, B:18:0x006a, B:69:0x018b, B:71:0x0193, B:89:0x01f7, B:91:0x01fb, B:92:0x0204, B:94:0x0208, B:95:0x0210, B:97:0x0214, B:98:0x0219, B:101:0x021e, B:104:0x0225, B:111:0x0248, B:112:0x025f, B:116:0x027a, B:66:0x0175), top: B:164:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:99:0x021a  */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02be, code lost:
    
        if (r5 != r11) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0354, code lost:
    
        if (r5 != r11) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0372, code lost:
    
        if (r5 == r11) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f5, code lost:
    
        if (r5 != r11) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011c, code lost:
    
        if (r5 != r11) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x014d, code lost:
    
        if (r5 != r11) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [t06] */
    /* JADX WARN: Type inference failed for: r18v0, types: [zo] */
    /* JADX WARN: Type inference failed for: r2v0, types: [t06] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6, types: [s06, t06, u62, v02] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v7, types: [s06, t06, u62, v02] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10, types: [u62] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [u62] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [u62] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [u62] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v4, types: [t06] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m13080c(p000.t06 r19, java.util.List r20, java.lang.String r21, p000.s06 r22, p000.u62 r23, p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0953zo.m13080c(t06, java.util.List, java.lang.String, s06, u62, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: e */
    public final ColorStateList m13081e(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return r00.m9059K(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return r00.m9059K(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return m13076b(context, xx8.m12344c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return m13076b(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return m13076b(context, xx8.m12344c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return r00.m9059K(context, R.color.abc_tint_spinner);
            }
            if (m13075a((int[]) this.f43662c, i)) {
                return xx8.m12345d(context, R.attr.colorControlNormal);
            }
            if (m13075a((int[]) this.f43665f, i)) {
                return r00.m9059K(context, R.color.abc_tint_default);
            }
            if (m13075a((int[]) this.f43666g, i)) {
                return r00.m9059K(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return r00.m9059K(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListM12345d = xx8.m12345d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListM12345d == null || !colorStateListM12345d.isStateful()) {
            iArr[0] = xx8.f41039b;
            iArr2[0] = xx8.m12343b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = xx8.f41042e;
            iArr2[1] = xx8.m12344c(context, R.attr.colorControlActivated);
            iArr[2] = xx8.f41043f;
            iArr2[2] = xx8.m12344c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = xx8.f41039b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListM12345d.getColorForState(iArr3, 0);
            iArr[1] = xx8.f41042e;
            iArr2[1] = xx8.m12344c(context, R.attr.colorControlActivated);
            iArr[2] = xx8.f41043f;
            iArr2[2] = colorStateListM12345d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public final jz3 m13082f() throws IOException {
        r36 r36Var = r36.f29918a;
        Object obj = r36.f29918a;
        fn1 fn1Var = obj != null ? (fn1) obj : null;
        Context contextMo3030b = fn1Var != null ? fn1Var.mo3030b() : null;
        AssetManager assets = contextMo3030b != null ? contextMo3030b.getAssets() : null;
        if (assets != null) {
            InputStream inputStreamOpen = assets.open((String) this.f43666g);
            inputStreamOpen.getClass();
            return m15.m7036A(inputStreamOpen);
        }
        if (Build.FINGERPRINT == null) {
            bf2.m1141l("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            return null;
        }
        bf2.m1141l("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final dc1 m13083g() {
        dc1 dc1Var = new dc1();
        dc1Var.f5823i = (mp3) this.f43661b;
        dc1Var.f5824j = (String) this.f43662c;
        dc1Var.f5826l = (rn7) this.f43664e;
        dc1Var.f5827m = (ko3) this.f43665f;
        dc1Var.f5825k = qp4.m8853l((af3) this.f43663d);
        return dc1Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX INFO: renamed from: h */
    public final Object m13084h(HashMap map, boolean z, pn1 pn1Var) {
        C0842wo c0842wo;
        Map map2;
        Map map3;
        long j;
        boolean z2;
        w73 w73Var;
        String strM11122h;
        String strM11122h2;
        boolean zM12051b0;
        String str;
        String str2;
        dc9 dc9Var;
        long jMin;
        long j2;
        boolean z3;
        w73 w73Var2;
        String str3;
        Bitmap bitmap;
        long j3;
        String str4;
        Map map4;
        long j4;
        w73 w73Var3;
        long j5;
        boolean z4;
        boolean z5;
        String str5;
        Map map5;
        String str6;
        C0879xo c0879xo;
        boolean z6 = z;
        so1 so1Var = (so1) this.f43663d;
        if (pn1Var instanceof C0842wo) {
            c0842wo = (C0842wo) pn1Var;
            int i = c0842wo.f39022v;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0842wo.f39022v = i - Integer.MIN_VALUE;
            } else {
                c0842wo = new C0842wo(this, pn1Var);
            }
        } else {
            c0842wo = new C0842wo(this, pn1Var);
        }
        C0842wo c0842wo2 = c0842wo;
        Object objM2782O = c0842wo2.f39020t;
        int i2 = c0842wo2.f39022v;
        dc9 dc9Var2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objM2782O);
            if (!z6) {
                C0935z6 c0935z6 = new C0935z6(this, null, (byte) 1);
                map2 = map;
                c0842wo2.f39012l = map2;
                c0842wo2.f39016p = z6;
                c0842wo2.f39022v = 1;
                objM2782O = e65.m2782O(so1Var, c0935z6, c0842wo2);
                if (objM2782O != ap1Var) {
                }
                return ap1Var;
            }
            return dc9Var2;
        }
        if (i2 == 1) {
            z6 = c0842wo2.f39016p;
            map2 = c0842wo2.f39012l;
            yy4.m12769w(objM2782O);
        } else {
            if (i2 == 2) {
                long j6 = c0842wo2.f39018r;
                z6 = c0842wo2.f39016p;
                Map map6 = c0842wo2.f39012l;
                yy4.m12769w(objM2782O);
                j = j6;
                map3 = map6;
                z2 = z6;
                w73Var = (w73) objM2782O;
                if (w73Var != null) {
                    strM11122h = vv6.m11122h((String) map3.get("actorLaneId"));
                    strM11122h2 = vv6.m11122h((String) map3.get("actorName"));
                    zM12051b0 = xb1.m12051b0(r00.m9108q0(new String[]{"COMMENT_LIKED", "COMMENT_REPLIED", "NEW_FOLLOWER"}), map3.get("eventType"));
                    str = (String) map3.get("actorAvatarUrl");
                    if (str != null || !zM12051b0 || strM11122h == null || strM11122h2 == null) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    dc9Var = dc9Var2;
                    jMin = Math.min(1500L, 2300 - (SystemClock.elapsedRealtime() - j));
                    if (str2 == null && jMin > 0) {
                        j4 = jMin;
                        Map map7 = map3;
                        w73Var3 = w73Var;
                        C0916yo c0916yo = new C0916yo(this, str2, j4, null, (byte) 1);
                        c0842wo2.f39012l = map7;
                        c0842wo2.f39013m = w73Var3;
                        c0842wo2.f39014n = strM11122h;
                        c0842wo2.f39015o = strM11122h2;
                        c0842wo2.f39016p = z2;
                        c0842wo2.f39018r = j;
                        c0842wo2.f39017q = zM12051b0;
                        c0842wo2.f39019s = j4;
                        c0842wo2.f39022v = 3;
                        objM2782O = s05.m9501P(j4, c0916yo, c0842wo2);
                        if (objM2782O != ap1Var) {
                            j5 = j;
                            z4 = zM12051b0;
                            z5 = z2;
                            str5 = strM11122h2;
                            map5 = map7;
                            str6 = strM11122h;
                        }
                        return ap1Var;
                    }
                    so1Var = so1Var;
                    j2 = j;
                    z3 = zM12051b0;
                    w73Var2 = w73Var;
                    str3 = strM11122h;
                    bitmap = null;
                    j3 = jMin;
                    str4 = strM11122h2;
                    map4 = map3;
                    c0879xo = new C0879xo(this, w73Var2, map4, str4, bitmap, z3, str3, (nn1) null);
                    c0842wo2.f39012l = null;
                    c0842wo2.f39013m = null;
                    c0842wo2.f39014n = null;
                    c0842wo2.f39015o = null;
                    c0842wo2.f39016p = z2;
                    c0842wo2.f39018r = j2;
                    c0842wo2.f39017q = z3;
                    c0842wo2.f39019s = j3;
                    c0842wo2.f39022v = 4;
                    if (e65.m2782O(so1Var, c0879xo, c0842wo2) == ap1Var) {
                        return ap1Var;
                    }
                    return dc9Var;
                }
                return dc9Var2;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Map map8 = c0842wo2.f39012l;
                yy4.m12769w(objM2782O);
                return dc9Var2;
            }
            j4 = c0842wo2.f39019s;
            z4 = c0842wo2.f39017q;
            j5 = c0842wo2.f39018r;
            z5 = c0842wo2.f39016p;
            str5 = c0842wo2.f39015o;
            str6 = c0842wo2.f39014n;
            w73Var3 = c0842wo2.f39013m;
            map5 = c0842wo2.f39012l;
            yy4.m12769w(objM2782O);
            dc9Var = dc9Var2;
        }
        Bitmap bitmap2 = (Bitmap) objM2782O;
        w73Var2 = w73Var3;
        j3 = j4;
        str4 = str5;
        map4 = map5;
        z2 = z5;
        str3 = str6;
        long j7 = j5;
        z3 = z4;
        bitmap = bitmap2;
        j2 = j7;
        c0879xo = new C0879xo(this, w73Var2, map4, str4, bitmap, z3, str3, (nn1) null);
        c0842wo2.f39012l = null;
        c0842wo2.f39013m = null;
        c0842wo2.f39014n = null;
        c0842wo2.f39015o = null;
        c0842wo2.f39016p = z2;
        c0842wo2.f39018r = j2;
        c0842wo2.f39017q = z3;
        c0842wo2.f39019s = j3;
        c0842wo2.f39022v = 4;
        if (e65.m2782O(so1Var, c0879xo, c0842wo2) == ap1Var) {
            return ap1Var;
        }
        return dc9Var;
        if (!((Boolean) objM2782O).booleanValue()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C0520o c0520o = new C0520o(this, map2, null, (byte) 9);
            c0842wo2.f39012l = map2;
            c0842wo2.f39016p = z6;
            c0842wo2.f39018r = jElapsedRealtime;
            c0842wo2.f39022v = 2;
            objM2782O = s05.m9501P(2000L, c0520o, c0842wo2);
            if (objM2782O != ap1Var) {
                map3 = map2;
                j = jElapsedRealtime;
                z2 = z6;
                w73Var = (w73) objM2782O;
                if (w73Var != null) {
                    strM11122h = vv6.m11122h((String) map3.get("actorLaneId"));
                    strM11122h2 = vv6.m11122h((String) map3.get("actorName"));
                    zM12051b0 = xb1.m12051b0(r00.m9108q0(new String[]{"COMMENT_LIKED", "COMMENT_REPLIED", "NEW_FOLLOWER"}), map3.get("eventType"));
                    str = (String) map3.get("actorAvatarUrl");
                    if (str != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    dc9Var = dc9Var2;
                    jMin = Math.min(1500L, 2300 - (SystemClock.elapsedRealtime() - j));
                    if (str2 == null) {
                    }
                    so1Var = so1Var;
                    j2 = j;
                    z3 = zM12051b0;
                    w73Var2 = w73Var;
                    str3 = strM11122h;
                    bitmap = null;
                    j3 = jMin;
                    str4 = strM11122h2;
                    map4 = map3;
                    c0879xo = new C0879xo(this, w73Var2, map4, str4, bitmap, z3, str3, (nn1) null);
                    c0842wo2.f39012l = null;
                    c0842wo2.f39013m = null;
                    c0842wo2.f39014n = null;
                    c0842wo2.f39015o = null;
                    c0842wo2.f39016p = z2;
                    c0842wo2.f39018r = j2;
                    c0842wo2.f39017q = z3;
                    c0842wo2.f39019s = j3;
                    c0842wo2.f39022v = 4;
                    if (e65.m2782O(so1Var, c0879xo, c0842wo2) == ap1Var) {
                        return ap1Var;
                    }
                    return dc9Var;
                }
            }
            return ap1Var;
        }
        return dc9Var2;
    }

    /* JADX INFO: renamed from: i */
    public final void m13085i() {
        try {
            ue7 ue7Var = new ue7(m13082f());
            try {
                k41 k41VarM10702g = ue7Var.m10702g(ue7Var.m10703i());
                k41 k41VarM10702g2 = ue7Var.m10702g(ue7Var.m10703i());
                ue7Var.close();
                synchronized (this) {
                    k41VarM10702g.getClass();
                    this.f43663d = k41VarM10702g;
                    k41VarM10702g2.getClass();
                    this.f43664e = k41VarM10702g2;
                }
                ((CountDownLatch) this.f43662c).countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    b04.m775m(ue7Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ((CountDownLatch) this.f43662c).countDown();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m13086j(s06 s06Var, u62 u62Var, int i, int i2, Integer num, String str, Integer num2) {
        if (s06Var == null || u62Var == null) {
            return;
        }
        rq4.m9403u((c82) this.f43666g, u62Var, s06Var.f31384a, s06Var.f31387d, ((Number) ((v44) this.f43663d).mo240b()).longValue(), s06Var.f31389f, i, i2, num, str, num2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:105:0x01df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0211  */
    /* JADX WARN: Code duplicated, block: B:124:0x0219  */
    /* JADX WARN: Code duplicated, block: B:126:0x0223  */
    /* JADX WARN: Code duplicated, block: B:130:0x0239  */
    /* JADX WARN: Code duplicated, block: B:132:0x0241  */
    /* JADX WARN: Code duplicated, block: B:134:0x0249  */
    /* JADX WARN: Code duplicated, block: B:135:0x024c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0265  */
    /* JADX WARN: Code duplicated, block: B:65:0x0151  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:69:0x016b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x017c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:81:0x019f  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:90:0x01be  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Object, zo] */
    /* JADX WARN: Type inference failed for: r2v13, types: [s06] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18, types: [s06] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v29, types: [s06] */
    /* JADX WARN: Type inference failed for: r2v3, types: [s06] */
    /* JADX WARN: Type inference failed for: r2v30, types: [s06] */
    /* JADX WARN: Type inference failed for: r2v33, types: [s06] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r3v1, types: [g84] */
    /* JADX WARN: Type inference failed for: r3v10, types: [u62] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [u62] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [u62] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v5, types: [u62] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [s06] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [u62] */
    /* JADX INFO: renamed from: l */
    public final Object m13087l(String str, List list, pn1 pn1Var) {
        sa4 sa4Var;
        ?? r2;
        String str2;
        tp4 tp4VarM780r;
        Object obj;
        ap1 ap1Var;
        t06 t06Var;
        ?? r4;
        Object obj2;
        ?? r5;
        Object obj3;
        ?? r3;
        qq7 qq7Var;
        ?? r6;
        ?? r7;
        t06 t06Var2;
        uk5 uk5Var;
        ?? r8;
        int i;
        ?? r9;
        int i2;
        long jLongValue;
        long jLongValue2;
        ?? r10;
        ?? M9381A = (g84) this.f43665f;
        if (pn1Var instanceof sa4) {
            sa4Var = (sa4) pn1Var;
            int i3 = sa4Var.f32000r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sa4Var.f32000r = i3 - Integer.MIN_VALUE;
            } else {
                sa4Var = new sa4(this, pn1Var);
            }
        } else {
            sa4Var = new sa4(this, pn1Var);
        }
        sa4 sa4Var2 = sa4Var;
        Object obj4 = sa4Var2.f31998p;
        ?? r11 = sa4Var2.f32000r;
        try {
            if (r11 == 0) {
                yy4.m12769w(obj4);
                if (z14.m12812k(M9381A.mo240b(), str) && (str2 = (String) ((g84) this.f43662c).mo240b()) != null && z14.m12812k(M9381A.mo240b(), str)) {
                    t06 t06Var3 = (t06) xb1.m12058i0(list);
                    s06 s06Var = t06Var3 instanceof s06 ? (s06) t06Var3 : null;
                    if (s06Var == null) {
                        tp4VarM780r = null;
                        M9381A = 0;
                    } else {
                        if (!z14.m12812k(s06Var.f31391h, (String) this.f43664e)) {
                            return new C0195f6("ACTIVITY_LISTEN_ORIGIN_MISMATCH");
                        }
                        M9381A = rq4.m9381A((c82) this.f43666g, str);
                        tp4VarM780r = b04.m780r(s06Var, ((Number) ((v44) this.f43663d).mo240b()).longValue());
                    }
                    if (tp4VarM780r != null && tp4VarM780r.f34485a <= 0) {
                        m13078k(this, s06Var, M9381A, 18, 4, new Integer(8), 48);
                        return new C0195f6(tp4VarM780r.f34486b);
                    }
                    ?? r12 = 0;
                    r2 = s06Var;
                    ?? r13 = 1;
                    obj = null;
                    m13078k(this, r2, M9381A, 18, 1, null, 112);
                    ap1 ap1Var2 = ap1.f1423i;
                    try {
                        try {
                            if (tp4VarM780r == null) {
                                sa4Var2.f31994l = t06Var3;
                                sa4Var2.f31995m = r2;
                                sa4Var2.f31996n = M9381A;
                                sa4Var2.f31997o = tp4VarM780r;
                                sa4Var2.f32000r = 1;
                                ap1Var = ap1Var2;
                                ?? r14 = r2;
                                ?? r15 = M9381A;
                                Object objM13080c = m13080c(t06Var3, list, str2, r14, r15, sa4Var2);
                                ?? r16 = r14;
                                r2 = r16;
                                M9381A = objM13080c;
                                r13 = r14;
                                r12 = r15;
                                if (objM13080c != ap1Var) {
                                    r5 = r16;
                                    obj3 = objM13080c;
                                    r3 = r15;
                                    t06Var = t06Var3;
                                    qq7Var = (qq7) obj3;
                                    r7 = r3;
                                    r6 = r5;
                                    t06Var2 = t06Var;
                                    if (qq7Var == null) {
                                        m13078k(this, r6, r7, 19, 4, new Integer(8), 48);
                                        if (tp4VarM780r != null) {
                                            return new C0195f6(tp4VarM780r.f34486b);
                                        }
                                        fr2.m3618q("Required value was null.");
                                        return obj;
                                    }
                                    if (qq7Var instanceof pq7) {
                                        return (InterfaceC0379k6) ((pq7) qq7Var).f27693a;
                                    }
                                    if (qq7Var instanceof nq7) {
                                        fr2.m3615n();
                                        return obj;
                                    }
                                    uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                                    if (uk5Var instanceof pk5) {
                                        r9 = r6;
                                        m13078k(this, r9, r7, 19, 3, new Integer(6), 48);
                                        if (r9 == 0) {
                                            pk5 pk5Var = (pk5) uk5Var;
                                            Long l = pk5Var.f27408k;
                                            i2 = pk5Var.f27406i;
                                            if (i2 != 401) {
                                                if (i2 != 403) {
                                                    if (i2 == 413) {
                                                        return C0306i6.f13816a;
                                                    }
                                                    if (i2 == 429) {
                                                        if (r9 != 0) {
                                                            jLongValue2 = 0;
                                                        } else {
                                                            jLongValue2 = 0;
                                                        }
                                                        return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                                    }
                                                    if (i2 == 408) {
                                                    }
                                                    if (r9 != 0) {
                                                        jLongValue = 0;
                                                    } else {
                                                        jLongValue = 0;
                                                    }
                                                    return new C0269h6(jLongValue, 2);
                                                }
                                                if (t06Var2 instanceof p06) {
                                                    return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                                                }
                                                if (t06Var2 instanceof s06) {
                                                    return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                                                }
                                                if (!(t06Var2 instanceof m06)) {
                                                    fr2.m3615n();
                                                    return obj;
                                                }
                                            }
                                        } else {
                                            pk5 pk5Var2 = (pk5) uk5Var;
                                            Long l2 = pk5Var2.f27408k;
                                            i2 = pk5Var2.f27406i;
                                            if (i2 != 401) {
                                                if (i2 != 403) {
                                                    if (i2 == 413) {
                                                        return C0306i6.f13816a;
                                                    }
                                                    if (i2 == 429) {
                                                        if (r9 != 0) {
                                                            jLongValue2 = 0;
                                                        } else {
                                                            jLongValue2 = 0;
                                                        }
                                                        return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                                    }
                                                    if (i2 == 408) {
                                                    }
                                                    if (r9 != 0) {
                                                        jLongValue = 0;
                                                    } else {
                                                        jLongValue = 0;
                                                    }
                                                    return new C0269h6(jLongValue, 2);
                                                }
                                                if (t06Var2 instanceof p06) {
                                                    return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                                                }
                                                if (t06Var2 instanceof s06) {
                                                    return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                                                }
                                                if (!(t06Var2 instanceof m06)) {
                                                    fr2.m3615n();
                                                    return obj;
                                                }
                                            }
                                        }
                                    } else {
                                        r8 = r6;
                                        if (z14.m12812k(uk5Var, sk5.f32500i)) {
                                            if (z14.m12812k(uk5Var, qk5.f28926i)) {
                                                i = 14;
                                            } else {
                                                i = 24;
                                            }
                                            m13078k(this, r8, r7, 19, 3, new Integer(i), 48);
                                            return new C0269h6(0L, 3);
                                        }
                                        m13078k(this, r8, r7, 19, 4, new Integer(15), 48);
                                        if (r8 == 0) {
                                            return new C0269h6(0L, 3);
                                        }
                                    }
                                }
                            } else {
                                ap1Var = ap1Var2;
                                r12 = M9381A;
                                try {
                                    long j = tp4VarM780r.f34485a;
                                    tp4 tp4Var = tp4VarM780r;
                                    ?? r17 = r2;
                                    C0879xo c0879xo = new C0879xo((Object) this, t06Var3, list, str2, (Object) r17, (Object) r12, (nn1) null, (byte) 8);
                                    ?? r18 = r17;
                                    ?? r19 = r12;
                                    sa4Var2.f31994l = t06Var3;
                                    sa4Var2.f31995m = r18;
                                    sa4Var2.f31996n = r19;
                                    sa4Var2.f31997o = tp4Var;
                                    sa4Var2.f32000r = 2;
                                    Object objM9501P = s05.m9501P(j, c0879xo, sa4Var2);
                                    r2 = r18;
                                    M9381A = r19;
                                    r13 = r17;
                                    r12 = r12;
                                    if (objM9501P != ap1Var) {
                                        t06Var = t06Var3;
                                        r4 = r18;
                                        obj2 = objM9501P;
                                        tp4VarM780r = tp4Var;
                                        r10 = r19;
                                        qq7Var = (qq7) obj2;
                                        r7 = r10;
                                        r6 = r4;
                                        t06Var2 = t06Var;
                                        if (qq7Var == null) {
                                            m13078k(this, r6, r7, 19, 4, new Integer(8), 48);
                                            if (tp4VarM780r != null) {
                                                return new C0195f6(tp4VarM780r.f34486b);
                                            }
                                            fr2.m3618q("Required value was null.");
                                            return obj;
                                        }
                                        if (qq7Var instanceof pq7) {
                                            return (InterfaceC0379k6) ((pq7) qq7Var).f27693a;
                                        }
                                        if (qq7Var instanceof nq7) {
                                            fr2.m3615n();
                                            return obj;
                                        }
                                        uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                                        if (uk5Var instanceof pk5) {
                                            r9 = r6;
                                            m13078k(this, r9, r7, 19, 3, new Integer(6), 48);
                                            if (r9 == 0) {
                                                pk5 pk5Var3 = (pk5) uk5Var;
                                                Long l3 = pk5Var3.f27408k;
                                                i2 = pk5Var3.f27406i;
                                                if (i2 != 401) {
                                                    if (i2 != 403) {
                                                        if (i2 == 413) {
                                                            return C0306i6.f13816a;
                                                        }
                                                        if (i2 == 429) {
                                                            if (r9 != 0) {
                                                                jLongValue2 = 0;
                                                            } else {
                                                                jLongValue2 = 0;
                                                            }
                                                            return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                                        }
                                                        if (i2 == 408) {
                                                        }
                                                        if (r9 != 0) {
                                                            jLongValue = 0;
                                                        } else {
                                                            jLongValue = 0;
                                                        }
                                                        return new C0269h6(jLongValue, 2);
                                                    }
                                                    if (t06Var2 instanceof p06) {
                                                        return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                                                    }
                                                    if (t06Var2 instanceof s06) {
                                                        return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                                                    }
                                                    if (!(t06Var2 instanceof m06)) {
                                                        fr2.m3615n();
                                                        return obj;
                                                    }
                                                }
                                            } else {
                                                pk5 pk5Var4 = (pk5) uk5Var;
                                                Long l4 = pk5Var4.f27408k;
                                                i2 = pk5Var4.f27406i;
                                                if (i2 != 401) {
                                                    if (i2 != 403) {
                                                        if (i2 == 413) {
                                                            return C0306i6.f13816a;
                                                        }
                                                        if (i2 == 429) {
                                                            if (r9 != 0) {
                                                                jLongValue2 = 0;
                                                            } else {
                                                                jLongValue2 = 0;
                                                            }
                                                            return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                                        }
                                                        if (i2 == 408) {
                                                        }
                                                        if (r9 != 0) {
                                                            jLongValue = 0;
                                                        } else {
                                                            jLongValue = 0;
                                                        }
                                                        return new C0269h6(jLongValue, 2);
                                                    }
                                                    if (t06Var2 instanceof p06) {
                                                        return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                                                    }
                                                    if (t06Var2 instanceof s06) {
                                                        return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                                                    }
                                                    if (!(t06Var2 instanceof m06)) {
                                                        fr2.m3615n();
                                                        return obj;
                                                    }
                                                }
                                            }
                                        } else {
                                            r8 = r6;
                                            if (z14.m12812k(uk5Var, sk5.f32500i)) {
                                                if (z14.m12812k(uk5Var, qk5.f28926i)) {
                                                    i = 14;
                                                } else {
                                                    i = 24;
                                                }
                                                m13078k(this, r8, r7, 19, 3, new Integer(i), 48);
                                                return new C0269h6(0L, 3);
                                            }
                                            m13078k(this, r8, r7, 19, 4, new Integer(15), 48);
                                            if (r8 == 0) {
                                                return new C0269h6(0L, 3);
                                            }
                                        }
                                    }
                                } catch (CancellationException e) {
                                    e = e;
                                    M9381A = r12;
                                    m13078k(this, r2, M9381A, 19, 4, new Integer(8), 48);
                                    throw e;
                                }
                            }
                            return ap1Var;
                        } catch (CancellationException e2) {
                            e = e2;
                            r2 = r13;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        m13078k(this, r2, M9381A, 19, 4, new Integer(8), 48);
                        throw e;
                    }
                }
            } else if (r11 == 1) {
                tp4VarM780r = sa4Var2.f31997o;
                u62 u62Var = sa4Var2.f31996n;
                s06 s06Var2 = sa4Var2.f31995m;
                t06Var = sa4Var2.f31994l;
                yy4.m12769w(obj4);
                obj = null;
                obj3 = obj4;
                r3 = u62Var;
                r5 = s06Var2;
                qq7Var = (qq7) obj3;
                r7 = r3;
                r6 = r5;
                t06Var2 = t06Var;
                if (qq7Var == null) {
                    m13078k(this, r6, r7, 19, 4, new Integer(8), 48);
                    if (tp4VarM780r != null) {
                        return new C0195f6(tp4VarM780r.f34486b);
                    }
                    fr2.m3618q("Required value was null.");
                    return obj;
                }
                if (qq7Var instanceof pq7) {
                    return (InterfaceC0379k6) ((pq7) qq7Var).f27693a;
                }
                if (qq7Var instanceof nq7) {
                    fr2.m3615n();
                    return obj;
                }
                uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                if (uk5Var instanceof pk5) {
                    r9 = r6;
                    m13078k(this, r9, r7, 19, 3, new Integer(6), 48);
                    if (r9 == 0) {
                        pk5 pk5Var5 = (pk5) uk5Var;
                        Long l5 = pk5Var5.f27408k;
                        i2 = pk5Var5.f27406i;
                        if (i2 != 401) {
                            if (i2 != 403) {
                                if (i2 == 413) {
                                    return C0306i6.f13816a;
                                }
                                if (i2 == 429) {
                                    if (r9 != 0) {
                                        jLongValue2 = 0;
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                }
                                if (i2 == 408) {
                                }
                                if (r9 != 0) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = 0;
                                }
                                return new C0269h6(jLongValue, 2);
                            }
                            if (t06Var2 instanceof p06) {
                                return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                            }
                            if (t06Var2 instanceof s06) {
                                return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                            }
                            if (!(t06Var2 instanceof m06)) {
                                fr2.m3615n();
                                return obj;
                            }
                        }
                    } else {
                        pk5 pk5Var6 = (pk5) uk5Var;
                        Long l6 = pk5Var6.f27408k;
                        i2 = pk5Var6.f27406i;
                        if (i2 != 401) {
                            if (i2 != 403) {
                                if (i2 == 413) {
                                    return C0306i6.f13816a;
                                }
                                if (i2 == 429) {
                                    if (r9 != 0) {
                                        jLongValue2 = 0;
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                }
                                if (i2 == 408) {
                                }
                                if (r9 != 0) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = 0;
                                }
                                return new C0269h6(jLongValue, 2);
                            }
                            if (t06Var2 instanceof p06) {
                                return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                            }
                            if (t06Var2 instanceof s06) {
                                return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                            }
                            if (!(t06Var2 instanceof m06)) {
                                fr2.m3615n();
                                return obj;
                            }
                        }
                    }
                } else {
                    r8 = r6;
                    if (z14.m12812k(uk5Var, sk5.f32500i)) {
                        if (z14.m12812k(uk5Var, qk5.f28926i)) {
                            i = 14;
                        } else {
                            i = 24;
                        }
                        m13078k(this, r8, r7, 19, 3, new Integer(i), 48);
                        return new C0269h6(0L, 3);
                    }
                    m13078k(this, r8, r7, 19, 4, new Integer(15), 48);
                    if (r8 == 0) {
                        return new C0269h6(0L, 3);
                    }
                }
            } else {
                if (r11 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tp4VarM780r = sa4Var2.f31997o;
                u62 u62Var2 = sa4Var2.f31996n;
                s06 s06Var3 = sa4Var2.f31995m;
                t06Var = sa4Var2.f31994l;
                yy4.m12769w(obj4);
                obj = null;
                obj2 = obj4;
                r10 = u62Var2;
                r4 = s06Var3;
                qq7Var = (qq7) obj2;
                r7 = r10;
                r6 = r4;
                t06Var2 = t06Var;
                if (qq7Var == null) {
                    m13078k(this, r6, r7, 19, 4, new Integer(8), 48);
                    if (tp4VarM780r != null) {
                        return new C0195f6(tp4VarM780r.f34486b);
                    }
                    fr2.m3618q("Required value was null.");
                    return obj;
                }
                if (qq7Var instanceof pq7) {
                    return (InterfaceC0379k6) ((pq7) qq7Var).f27693a;
                }
                if (qq7Var instanceof nq7) {
                    fr2.m3615n();
                    return obj;
                }
                uk5Var = (uk5) ((nq7) qq7Var).f24238a;
                if (uk5Var instanceof pk5) {
                    r9 = r6;
                    m13078k(this, r9, r7, 19, 3, new Integer(6), 48);
                    if (r9 == 0 || ((pk5) uk5Var).f27406i != 403) {
                        pk5 pk5Var7 = (pk5) uk5Var;
                        Long l7 = pk5Var7.f27408k;
                        i2 = pk5Var7.f27406i;
                        if (i2 != 401) {
                            if (i2 != 403) {
                                if (i2 == 413) {
                                    return C0306i6.f13816a;
                                }
                                if (i2 == 429) {
                                    if (r9 != 0 || l7 == null) {
                                        jLongValue2 = 0;
                                    } else {
                                        jLongValue2 = l7.longValue();
                                    }
                                    return new C0269h6(jLongValue2, t06Var2 instanceof s06);
                                }
                                if (i2 == 408 && (500 > i2 || i2 >= 600)) {
                                    return new C0195f6(ov6.m8185m(i2, "ACTIVITY_HTTP_"));
                                }
                                if (r9 != 0 || l7 == null) {
                                    jLongValue = 0;
                                } else {
                                    jLongValue = l7.longValue();
                                }
                                return new C0269h6(jLongValue, 2);
                            }
                            if (t06Var2 instanceof p06) {
                                return new C0195f6("ACTIVITY_SEARCH_TOKEN_REJECTED");
                            }
                            if (t06Var2 instanceof s06) {
                                return new C0195f6("ACTIVITY_PLAYBACK_TOKEN_REJECTED");
                            }
                            if (!(t06Var2 instanceof m06)) {
                                fr2.m3615n();
                                return obj;
                            }
                        }
                    }
                } else {
                    r8 = r6;
                    if (z14.m12812k(uk5Var, sk5.f32500i)) {
                        if (z14.m12812k(uk5Var, qk5.f28926i)) {
                            i = 14;
                        } else {
                            i = 24;
                        }
                        m13078k(this, r8, r7, 19, 3, new Integer(i), 48);
                        return new C0269h6(0L, 3);
                    }
                    m13078k(this, r8, r7, 19, 4, new Integer(15), 48);
                    if (r8 == 0) {
                        return new C0269h6(0L, 3);
                    }
                }
            }
            return C0341j6.f15757a;
        } catch (CancellationException e4) {
            e = e4;
            r2 = r11;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m13088m(String str, Bundle bundle, boolean z) {
        String str2;
        String strEncodeToString;
        boolean zM6801e;
        int i;
        char c;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        iv2 iv2Var = (iv2) this.f43661b;
        iv2Var.m5318a();
        bundle.putString("gmp_app_id", iv2Var.f15255c.f3331b);
        bundle.putString("gmsv", Integer.toString(((fa5) this.f43662c).m3369c()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((fa5) this.f43662c).m3368a());
        fa5 fa5Var = (fa5) this.f43662c;
        synchronized (fa5Var) {
            if (fa5Var.f9076c == null) {
                fa5Var.m3372f();
            }
            str2 = fa5Var.f9076c;
        }
        bundle.putString("app_ver_name", str2);
        iv2 iv2Var2 = (iv2) this.f43661b;
        iv2Var2.m5318a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(iv2Var2.f15254b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        if (z) {
            iv2 iv2Var3 = (iv2) this.f43661b;
            iv2Var3.m5318a();
            bundle.putString("Goog-Api-Key", iv2Var3.f15255c.f3330a);
        }
        try {
            String str3 = ((qf0) du4.m2550j(((tv2) ((uv2) this.f43666g)).m10415d())).f28696a;
            if (TextUtils.isEmpty(str3)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str3);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) du4.m2550j(((tv2) ((uv2) this.f43666g)).m10414c()));
        bundle.putString("cliv", "fcm-26.0.2");
        jf3 jf3Var = (jf3) ((gb7) this.f43665f).get();
        x22 x22Var = (x22) ((gb7) this.f43664e).get();
        if (jf3Var == null || x22Var == null) {
            return;
        }
        s02 s02Var = (s02) jf3Var;
        synchronized (s02Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            lf3 lf3Var = (lf3) s02Var.f31375a.get();
            synchronized (lf3Var) {
                try {
                    zM6801e = lf3Var.m6801e(lf3.f19675b, jCurrentTimeMillis);
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = 1;
            if (zM6801e) {
                synchronized (lf3Var) {
                    lf3Var.f19678a.m6523a(new C0712t5(lf3Var, lf3.m6797b(System.currentTimeMillis()), (byte) 22));
                }
                c = 3;
            } else {
                c = 1;
            }
        }
        if (c != 1) {
            if (c == 1) {
                i = 0;
            } else if (c != 2) {
                if (c != 3) {
                    throw null;
                }
                i = 2;
            }
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(i));
            bundle.putString("Firebase-Client", x22Var.m11813a());
        }
    }

    /* JADX INFO: renamed from: o */
    public final z3a m13089o(String str, Bundle bundle, boolean z) {
        int i;
        try {
            m13088m(str, bundle, z);
            fu7 fu7Var = (fu7) this.f43663d;
            m0a m0aVar = m0a.f20652j;
            a4a a4aVar = fu7Var.f10039c;
            if (a4aVar.m121b() < 12000000) {
                return a4aVar.m120a() != 0 ? fu7Var.m3671b(bundle).m12877e(m0aVar, new aq9(fu7Var, bundle)) : du4.m2561u(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            y3a y3aVarM12429g = y3a.m12429g(fu7Var.f10038b);
            synchronized (y3aVarM12429g) {
                i = y3aVarM12429g.f41258b;
                y3aVarM12429g.f41258b = i + 1;
            }
            return y3aVarM12429g.m12433h(new w3a(i, 1, bundle, (byte) 1)).m12876d(m0aVar, de7.f6020l);
        } catch (InterruptedException | ExecutionException e) {
            return du4.m2561u(e);
        }
    }

    public final String toString() {
        switch (this.f43660a) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ko3 ko3Var = (ko3) this.f43665f;
                StringBuilder sb = new StringBuilder(32);
                sb.append("Request{method=");
                sb.append((String) this.f43662c);
                sb.append(", url=");
                sb.append((mp3) this.f43661b);
                af3 af3Var = (af3) this.f43663d;
                if (af3Var.size() != 0) {
                    sb.append(", headers=[");
                    Iterator it = af3Var.iterator();
                    int i = 0;
                    while (true) {
                        C0002a1 c0002a1 = (C0002a1) it;
                        if (c0002a1.hasNext()) {
                            Object next = c0002a1.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                zl5.m13018R();
                                throw null;
                            }
                            ox5 ox5Var = (ox5) next;
                            String str = (String) ox5Var.f26456i;
                            String str2 = (String) ox5Var.f26457j;
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            if (ux9.m10828k(str)) {
                                str2 = "██";
                            }
                            sb.append(str2);
                            i = i2;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!z14.m12812k(ko3Var, ko3.f18362r)) {
                    sb.append(", tags=");
                    sb.append(ko3Var);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C0953zo(dc1 dc1Var) {
        this.f43660a = (byte) 6;
        mp3 mp3Var = (mp3) dc1Var.f5823i;
        if (mp3Var != null) {
            this.f43661b = mp3Var;
            this.f43662c = (String) dc1Var.f5824j;
            C0333iz c0333iz = (C0333iz) dc1Var.f5825k;
            c0333iz.getClass();
            this.f43663d = qp4.m8851j(c0333iz);
            this.f43664e = (rn7) dc1Var.f5826l;
            this.f43665f = (ko3) dc1Var.f5827m;
            return;
        }
        fr2.m3619r("url == null");
        throw null;
    }

    public C0953zo(tx9 tx9Var, g84 g84Var, v44 v44Var, String str, g84 g84Var2, c82 c82Var) {
        this.f43660a = (byte) 5;
        str.getClass();
        this.f43661b = tx9Var;
        this.f43662c = g84Var;
        this.f43663d = v44Var;
        this.f43664e = str;
        this.f43665f = g84Var2;
        this.f43666g = c82Var;
    }

    public C0953zo(Context context) {
        this.f43660a = (byte) 0;
        C0768uo c0768uo = new C0768uo(2, (nn1) null, (byte) 0);
        C0805vo c0805vo = new C0805vo(3, null);
        f22 f22Var = p92.f26968a;
        ge3 ge3Var = sv4.f32931a.f10964n;
        b12 b12Var = b12.f1947k;
        C0731to c0731to = new C0731to(context, (byte) 0);
        ge3Var.getClass();
        b12Var.getClass();
        this.f43661b = c0768uo;
        this.f43662c = c0805vo;
        this.f43663d = ge3Var;
        this.f43664e = b12Var;
        this.f43665f = c0731to;
        this.f43666g = context.getApplicationContext();
    }

    public C0953zo(iv2 iv2Var, fa5 fa5Var, gb7 gb7Var, gb7 gb7Var2, uv2 uv2Var) {
        this.f43660a = (byte) 4;
        iv2Var.m5318a();
        fu7 fu7Var = new fu7(iv2Var.f15253a);
        this.f43661b = iv2Var;
        this.f43662c = fa5Var;
        this.f43663d = fu7Var;
        this.f43664e = gb7Var;
        this.f43665f = gb7Var2;
        this.f43666g = uv2Var;
    }
}
