package p000;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t55 extends MediaSession.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ u55 f33393a;

    public t55(u55 u55Var) {
        this.f33393a = u55Var;
    }

    /* JADX INFO: renamed from: b */
    public static void m10072b(w55 w55Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        MediaSession mediaSession = w55Var.f38235a;
        String str = null;
        try {
            str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
        } catch (Exception e) {
            C0863x8.m11927B("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        w55Var.mo11394c(new i75(-1, str, -1));
    }

    /* JADX INFO: renamed from: a */
    public final w55 m10073a() {
        w55 w55Var;
        u55 u55Var;
        synchronized (this.f33393a.f35129b) {
            w55Var = (w55) ((WeakReference) this.f33393a.f35131d).get();
        }
        if (w55Var == null) {
            return null;
        }
        u55 u55Var2 = this.f33393a;
        synchronized (w55Var.f38238d) {
            u55Var = w55Var.f38246l;
        }
        if (u55Var2 == u55Var) {
            return w55Var;
        }
        return null;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        hj9 hj9Var;
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    c65 c65Var = w55VarM10073a.f38237c;
                    cq3 cq3VarM1594a = c65Var.m1594a();
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", cq3VarM1594a == null ? null : cq3VarM1594a.asBinder());
                    synchronized (c65Var.f3762i) {
                        try {
                            hj9Var = c65Var.f3765l;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (hj9Var != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(hj9Var));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (bundleM3526a != null) {
                    this.f33393a.mo4411c((e45) r00.m9099m(bundleM3526a.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), e45.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (bundleM3526a != null) {
                    this.f33393a.mo4412d((e45) r00.m9099m(bundleM3526a.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), e45.CREATOR), bundleM3526a.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (bundleM3526a != null) {
                    this.f33393a.mo4426r((e45) r00.m9099m(bundleM3526a.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), e45.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = w55VarM10073a.f38242h;
                if (arrayList != null && bundleM3526a != null) {
                    int i = bundleM3526a.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    a65 a65Var = (i < 0 || i >= arrayList.size()) ? null : (a65) arrayList.get(i);
                    if (a65Var != null) {
                        this.f33393a.mo4426r(a65Var.f252i);
                    }
                }
            } else {
                this.f33393a.mo4413e(str, bundleM3526a, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            C0863x8.m11926A("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        try {
            boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
            u55 u55Var = this.f33393a;
            if (zEquals) {
                if (bundleM3526a != null) {
                    u55Var.mo4421m((Uri) bundleM3526a.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), fh9.m3526a(bundleM3526a.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                u55Var.mo4422n();
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                if (bundleM3526a != null) {
                    u55Var.mo4423o(bundleM3526a.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), fh9.m3526a(bundleM3526a.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                if (bundleM3526a != null) {
                    u55Var.mo4424p(bundleM3526a.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), fh9.m3526a(bundleM3526a.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                if (bundleM3526a != null) {
                    u55Var.mo4425q((Uri) bundleM3526a.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), fh9.m3526a(bundleM3526a.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                if (bundleM3526a != null) {
                    bundleM3526a.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                if (bundleM3526a != null) {
                    u55Var.mo4432x(bundleM3526a.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                if (bundleM3526a != null) {
                    u55Var.mo4433y(bundleM3526a.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                }
            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                if (bundleM3526a != null) {
                    fe7 fe7Var = (fe7) r00.m9099m(bundleM3526a.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), fe7.CREATOR);
                    fh9.m3526a(bundleM3526a.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                    u55Var.mo4431w(fe7Var);
                }
            } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                u55Var.mo4414f(str, bundleM3526a);
            } else if (bundleM3526a != null) {
                u55Var.mo4429u(bundleM3526a.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
            }
        } catch (BadParcelableException unused) {
            C0863x8.m11926A("MediaSessionCompat", "Could not unparcel the data.");
        }
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4415g();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return false;
        }
        m10072b(w55VarM10073a);
        boolean zMo4416h = this.f33393a.mo4416h(intent);
        w55VarM10073a.mo11394c(null);
        return zMo4416h || super.onMediaButtonEvent(intent);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4417i();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4418j();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        this.f33393a.mo4419k(str, bundleM3526a);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        this.f33393a.mo4420l(str, bundleM3526a);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        this.f33393a.mo4421m(uri, bundleM3526a);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4422n();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        this.f33393a.mo4423o(str, bundleM3526a);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        this.f33393a.mo4424p(str, bundleM3526a);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        Bundle bundleM3526a = fh9.m3526a(bundle);
        m10072b(w55VarM10073a);
        this.f33393a.mo4425q(uri, bundleM3526a);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4427s();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4428t(j);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4429u(f);
        w55VarM10073a.mo11394c(null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        fe7 fe7Var;
        fe7 fe7Var2;
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        if (rating != null) {
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        fe7Var = new fe7(ratingStyle, -1.0f);
                        break;
                    default:
                        fe7Var = null;
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        fe7Var2 = new fe7(1, rating.hasHeart() ? 1.0f : 0.0f);
                        fe7Var = fe7Var2;
                        break;
                    case 2:
                        fe7Var2 = new fe7(2, rating.isThumbUp() ? 1.0f : 0.0f);
                        fe7Var = fe7Var2;
                        break;
                    case 3:
                    case 4:
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        fe7Var = fe7.m3480d(ratingStyle, rating.getStarRating());
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        fe7Var = fe7.m3479c(rating.getPercentRating());
                        break;
                    default:
                        fe7Var = null;
                        break;
                }
            }
            fe7Var.getClass();
            fe7Var.f9287k = rating;
        } else {
            fe7Var = null;
        }
        this.f33393a.mo4430v(fe7Var);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4434z();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4397A();
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j) {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4398B(j);
        w55VarM10073a.mo11394c(null);
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        w55 w55VarM10073a = m10073a();
        if (w55VarM10073a == null) {
            return;
        }
        m10072b(w55VarM10073a);
        this.f33393a.mo4399C();
        w55VarM10073a.mo11394c(null);
    }
}
