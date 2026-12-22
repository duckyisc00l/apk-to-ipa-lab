package com.google.android.gms.games;

/* JADX INFO: loaded from: classes.dex */
public final class Games {
    public static final java.lang.String EXTRA_PLAYER_IDS = "players";
    public static final java.lang.String EXTRA_STATUS = "status";
    static final com.google.android.gms.common.api.Api.zzf<com.google.android.gms.games.internal.GamesClientImpl> zzebf = new com.google.android.gms.common.api.Api.zzf<>();
    private static final com.google.android.gms.common.api.Api.zza<com.google.android.gms.games.internal.GamesClientImpl, com.google.android.gms.games.Games.GamesOptions> zzebg = new com.google.android.gms.games.zzi();
    private static final com.google.android.gms.common.api.Api.zza<com.google.android.gms.games.internal.GamesClientImpl, com.google.android.gms.games.Games.GamesOptions> zzhki = new com.google.android.gms.games.zzj();
    public static final com.google.android.gms.common.api.Scope SCOPE_GAMES = new com.google.android.gms.common.api.Scope(com.google.android.gms.common.Scopes.GAMES);
    public static final com.google.android.gms.common.api.Scope SCOPE_GAMES_LITE = new com.google.android.gms.common.api.Scope("https://www.googleapis.com/auth/games_lite");

    @java.lang.Deprecated
    public static final com.google.android.gms.common.api.Api<com.google.android.gms.games.Games.GamesOptions> API = new com.google.android.gms.common.api.Api<>("Games.API", zzebg, zzebf);
    public static final com.google.android.gms.common.api.Scope zzhkj = new com.google.android.gms.common.api.Scope("https://www.googleapis.com/auth/games.firstparty");
    private static com.google.android.gms.common.api.Api<com.google.android.gms.games.Games.GamesOptions> zzhkk = new com.google.android.gms.common.api.Api<>("Games.API_1P", zzhki, zzebf);

    @java.lang.Deprecated
    public static final com.google.android.gms.games.GamesMetadata GamesMetadata = new com.google.android.gms.games.internal.api.zzy();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.achievement.Achievements Achievements = new com.google.android.gms.games.internal.api.zza();
    private static com.google.android.gms.internal.zzcbd zzhkl = new com.google.android.gms.games.internal.api.zzo();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.event.Events Events = new com.google.android.gms.games.internal.api.zzq();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.leaderboard.Leaderboards Leaderboards = new com.google.android.gms.games.internal.api.zzah();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.multiplayer.Invitations Invitations = new com.google.android.gms.games.internal.api.zzad();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.multiplayer.turnbased.TurnBasedMultiplayer TurnBasedMultiplayer = new com.google.android.gms.games.internal.api.zzcw();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.multiplayer.realtime.RealTimeMultiplayer RealTimeMultiplayer = new com.google.android.gms.games.internal.api.zzbu();
    private static com.google.android.gms.games.multiplayer.Multiplayer zzhkm = new com.google.android.gms.games.internal.api.zzax();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.Players Players = new com.google.android.gms.games.internal.api.zzaz();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.Notifications Notifications = new com.google.android.gms.games.internal.api.zzay();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.quest.Quests Quests = new com.google.android.gms.games.internal.api.zzbj();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.request.Requests Requests = new com.google.android.gms.games.internal.api.zzbv();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.snapshot.Snapshots Snapshots = new com.google.android.gms.games.internal.api.zzcd();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.stats.Stats Stats = new com.google.android.gms.games.internal.api.zzcs();

    @java.lang.Deprecated
    public static final com.google.android.gms.games.video.Videos Videos = new com.google.android.gms.games.internal.api.zzdt();
    private static com.google.android.gms.internal.zzcbl zzhkn = new com.google.android.gms.games.internal.api.zzcr();

    @java.lang.Deprecated
    public static final class GamesOptions implements com.google.android.gms.auth.api.signin.GoogleSignInOptionsExtension, com.google.android.gms.common.api.Api.ApiOptions.HasGoogleSignInAccountOptions, com.google.android.gms.common.api.Api.ApiOptions.Optional {
        public final boolean zzhkp;
        public final boolean zzhkq;
        public final int zzhkr;
        public final boolean zzhks;
        public final int zzhkt;
        public final java.lang.String zzhku;
        public final java.util.ArrayList<java.lang.String> zzhkv;
        public final boolean zzhkw;
        public final boolean zzhkx;
        public final boolean zzhky;
        public final com.google.android.gms.auth.api.signin.GoogleSignInAccount zzhkz;

        @java.lang.Deprecated
        public static final class Builder {
            private boolean zzhkp;
            private boolean zzhkq;
            private int zzhkr;
            private boolean zzhks;
            private int zzhkt;
            private java.lang.String zzhku;
            private java.util.ArrayList<java.lang.String> zzhkv;
            private boolean zzhkw;
            private boolean zzhkx;
            private boolean zzhky;
            com.google.android.gms.auth.api.signin.GoogleSignInAccount zzhkz;

            private Builder() {
                this.zzhkp = false;
                this.zzhkq = true;
                this.zzhkr = 17;
                this.zzhks = false;
                this.zzhkt = 4368;
                this.zzhku = null;
                this.zzhkv = new java.util.ArrayList<>();
                this.zzhkw = false;
                this.zzhkx = false;
                this.zzhky = false;
                this.zzhkz = null;
            }

            private Builder(com.google.android.gms.games.Games.GamesOptions gamesOptions) {
                this.zzhkp = false;
                this.zzhkq = true;
                this.zzhkr = 17;
                this.zzhks = false;
                this.zzhkt = 4368;
                this.zzhku = null;
                this.zzhkv = new java.util.ArrayList<>();
                this.zzhkw = false;
                this.zzhkx = false;
                this.zzhky = false;
                this.zzhkz = null;
                if (gamesOptions != null) {
                    this.zzhkp = gamesOptions.zzhkp;
                    this.zzhkq = gamesOptions.zzhkq;
                    this.zzhkr = gamesOptions.zzhkr;
                    this.zzhks = gamesOptions.zzhks;
                    this.zzhkt = gamesOptions.zzhkt;
                    this.zzhku = gamesOptions.zzhku;
                    this.zzhkv = gamesOptions.zzhkv;
                    this.zzhkw = gamesOptions.zzhkw;
                    this.zzhkx = gamesOptions.zzhkx;
                    this.zzhky = gamesOptions.zzhky;
                    this.zzhkz = gamesOptions.zzhkz;
                }
            }

            /* synthetic */ Builder(com.google.android.gms.games.Games.GamesOptions gamesOptions, com.google.android.gms.games.zzi zziVar) {
                this((com.google.android.gms.games.Games.GamesOptions) null);
            }

            /* synthetic */ Builder(com.google.android.gms.games.zzi zziVar) {
                this();
            }

            public final com.google.android.gms.games.Games.GamesOptions build() {
                return new com.google.android.gms.games.Games.GamesOptions(this.zzhkp, this.zzhkq, this.zzhkr, this.zzhks, this.zzhkt, this.zzhku, this.zzhkv, this.zzhkw, this.zzhkx, this.zzhky, this.zzhkz, null);
            }

            public final com.google.android.gms.games.Games.GamesOptions.Builder setSdkVariant(int i) {
                this.zzhkt = i;
                return this;
            }

            public final com.google.android.gms.games.Games.GamesOptions.Builder setShowConnectingPopup(boolean z) {
                this.zzhkq = z;
                this.zzhkr = 17;
                return this;
            }

            public final com.google.android.gms.games.Games.GamesOptions.Builder setShowConnectingPopup(boolean z, int i) {
                this.zzhkq = z;
                this.zzhkr = i;
                return this;
            }
        }

        private GamesOptions(boolean z, boolean z2, int i, boolean z3, int i2, java.lang.String str, java.util.ArrayList<java.lang.String> arrayList, boolean z4, boolean z5, boolean z6, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
            this.zzhkp = z;
            this.zzhkq = z2;
            this.zzhkr = i;
            this.zzhks = z3;
            this.zzhkt = i2;
            this.zzhku = str;
            this.zzhkv = arrayList;
            this.zzhkw = z4;
            this.zzhkx = z5;
            this.zzhky = z6;
            this.zzhkz = googleSignInAccount;
        }

        /* synthetic */ GamesOptions(boolean z, boolean z2, int i, boolean z3, int i2, java.lang.String str, java.util.ArrayList arrayList, boolean z4, boolean z5, boolean z6, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, com.google.android.gms.games.zzi zziVar) {
            this(z, z2, i, z3, i2, str, arrayList, z4, z5, z6, googleSignInAccount);
        }

        public static com.google.android.gms.games.Games.GamesOptions.Builder builder() {
            return new com.google.android.gms.games.Games.GamesOptions.Builder((com.google.android.gms.games.zzi) null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static com.google.android.gms.games.Games.GamesOptions.Builder zza(com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, com.google.android.gms.games.Games.GamesOptions gamesOptions) {
            com.google.android.gms.games.Games.GamesOptions.Builder builder = new com.google.android.gms.games.Games.GamesOptions.Builder(null, 0 == true ? 1 : 0);
            builder.zzhkz = googleSignInAccount;
            return builder;
        }

        public final boolean equals(java.lang.Object obj) {
            java.lang.String str;
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.android.gms.games.Games.GamesOptions)) {
                return false;
            }
            com.google.android.gms.games.Games.GamesOptions gamesOptions = (com.google.android.gms.games.Games.GamesOptions) obj;
            if (this.zzhkp == gamesOptions.zzhkp && this.zzhkq == gamesOptions.zzhkq && this.zzhkr == gamesOptions.zzhkr && this.zzhks == gamesOptions.zzhks && this.zzhkt == gamesOptions.zzhkt && ((str = this.zzhku) != null ? str.equals(gamesOptions.zzhku) : gamesOptions.zzhku == null) && this.zzhkv.equals(gamesOptions.zzhkv) && this.zzhkw == gamesOptions.zzhkw && this.zzhkx == gamesOptions.zzhkx && this.zzhky == gamesOptions.zzhky) {
                com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = this.zzhkz;
                com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount2 = gamesOptions.zzhkz;
                if (googleSignInAccount != null ? googleSignInAccount.equals(googleSignInAccount2) : googleSignInAccount2 == null) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.gms.auth.api.signin.GoogleSignInOptionsExtension
        public final int getExtensionType() {
            return 1;
        }

        @Override // com.google.android.gms.common.api.Api.ApiOptions.HasGoogleSignInAccountOptions
        public final com.google.android.gms.auth.api.signin.GoogleSignInAccount getGoogleSignInAccount() {
            return this.zzhkz;
        }

        @Override // com.google.android.gms.auth.api.signin.GoogleSignInOptionsExtension
        public final java.util.List<com.google.android.gms.common.api.Scope> getImpliedScopes() {
            return java.util.Collections.singletonList(this.zzhkw ? com.google.android.gms.games.Games.SCOPE_GAMES : com.google.android.gms.games.Games.SCOPE_GAMES_LITE);
        }

        public final int hashCode() {
            int i = ((((((((((this.zzhkp ? 1 : 0) + 527) * 31) + (this.zzhkq ? 1 : 0)) * 31) + this.zzhkr) * 31) + (this.zzhks ? 1 : 0)) * 31) + this.zzhkt) * 31;
            java.lang.String str = this.zzhku;
            int iHashCode = (((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.zzhkv.hashCode()) * 31) + (this.zzhkw ? 1 : 0)) * 31) + (this.zzhkx ? 1 : 0)) * 31) + (this.zzhky ? 1 : 0)) * 31;
            com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = this.zzhkz;
            return iHashCode + (googleSignInAccount != null ? googleSignInAccount.hashCode() : 0);
        }

        @Override // com.google.android.gms.auth.api.signin.GoogleSignInOptionsExtension
        public final android.os.Bundle toBundle() {
            return zzari();
        }

        public final android.os.Bundle zzari() {
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putBoolean("com.google.android.gms.games.key.isHeadless", this.zzhkp);
            bundle.putBoolean("com.google.android.gms.games.key.showConnectingPopup", this.zzhkq);
            bundle.putInt("com.google.android.gms.games.key.connectingPopupGravity", this.zzhkr);
            bundle.putBoolean("com.google.android.gms.games.key.retryingSignIn", this.zzhks);
            bundle.putInt("com.google.android.gms.games.key.sdkVariant", this.zzhkt);
            bundle.putString("com.google.android.gms.games.key.forceResolveAccountKey", this.zzhku);
            bundle.putStringArrayList("com.google.android.gms.games.key.proxyApis", this.zzhkv);
            bundle.putBoolean("com.google.android.gms.games.key.requireGooglePlus", this.zzhkw);
            bundle.putBoolean("com.google.android.gms.games.key.unauthenticated", this.zzhkx);
            bundle.putBoolean("com.google.android.gms.games.key.skipWelcomePopup", this.zzhky);
            return bundle;
        }
    }

    @java.lang.Deprecated
    public interface GetServerAuthCodeResult extends com.google.android.gms.common.api.Result {
        java.lang.String getCode();
    }

    public static abstract class zza<R extends com.google.android.gms.common.api.Result> extends com.google.android.gms.common.api.internal.zzm<R, com.google.android.gms.games.internal.GamesClientImpl> {
        public zza(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
            super(com.google.android.gms.games.Games.zzebf, googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.zzm, com.google.android.gms.common.api.internal.zzn
        public final /* bridge */ /* synthetic */ void setResult(java.lang.Object obj) {
            super.setResult((com.google.android.gms.common.api.Result) obj);
        }
    }

    static abstract class zzb extends com.google.android.gms.common.api.Api.zza<com.google.android.gms.games.internal.GamesClientImpl, com.google.android.gms.games.Games.GamesOptions> {
        private zzb() {
        }

        /* synthetic */ zzb(com.google.android.gms.games.zzi zziVar) {
            this();
        }

        @Override // com.google.android.gms.common.api.Api.zzd
        public final int getPriority() {
            return 1;
        }

        @Override // com.google.android.gms.common.api.Api.zza
        public final /* synthetic */ com.google.android.gms.common.api.Api.zze zza(android.content.Context context, android.os.Looper looper, com.google.android.gms.common.internal.zzr zzrVar, com.google.android.gms.games.Games.GamesOptions gamesOptions, com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks connectionCallbacks, com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            com.google.android.gms.games.Games.GamesOptions gamesOptionsBuild = gamesOptions;
            if (gamesOptionsBuild == null) {
                gamesOptionsBuild = new com.google.android.gms.games.Games.GamesOptions.Builder((com.google.android.gms.games.zzi) null).build();
            }
            return new com.google.android.gms.games.internal.GamesClientImpl(context, looper, zzrVar, gamesOptionsBuild, connectionCallbacks, onConnectionFailedListener);
        }
    }

    static abstract class zzc extends com.google.android.gms.games.Games.zza<com.google.android.gms.games.Games.GetServerAuthCodeResult> {
        private zzc(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* synthetic */ zzc(com.google.android.gms.common.api.GoogleApiClient googleApiClient, com.google.android.gms.games.zzi zziVar) {
            this(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final /* synthetic */ com.google.android.gms.common.api.Result zzb(com.google.android.gms.common.api.Status status) {
            return new com.google.android.gms.games.zzm(this, status);
        }
    }

    static abstract class zzd extends com.google.android.gms.games.Games.zza<com.google.android.gms.common.api.Status> {
        private zzd(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* synthetic */ zzd(com.google.android.gms.common.api.GoogleApiClient googleApiClient, com.google.android.gms.games.zzi zziVar) {
            this(googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final /* synthetic */ com.google.android.gms.common.api.Result zzb(com.google.android.gms.common.api.Status status) {
            return status;
        }
    }

    private Games() {
    }

    public static com.google.android.gms.games.AchievementsClient getAchievementsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.AchievementsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.AchievementsClient getAchievementsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.AchievementsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    @java.lang.Deprecated
    public static java.lang.String getAppId(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
        return zza(googleApiClient, true).zzaso();
    }

    @java.lang.Deprecated
    public static java.lang.String getCurrentAccountName(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
        return zza(googleApiClient, true).zzart();
    }

    public static com.google.android.gms.games.EventsClient getEventsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.EventsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.EventsClient getEventsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.EventsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.GamesClient getGamesClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.GamesClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.GamesClient getGamesClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.GamesClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.GamesMetadataClient getGamesMetadataClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.GamesMetadataClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.GamesMetadataClient getGamesMetadataClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.GamesMetadataClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    @java.lang.Deprecated
    public static com.google.android.gms.common.api.PendingResult<com.google.android.gms.games.Games.GetServerAuthCodeResult> getGamesServerAuthCode(com.google.android.gms.common.api.GoogleApiClient googleApiClient, java.lang.String str) {
        com.google.android.gms.common.internal.zzbq.zzh(str, "Please provide a valid serverClientId");
        return googleApiClient.zze(new com.google.android.gms.games.zzk(googleApiClient, str));
    }

    public static com.google.android.gms.games.InvitationsClient getInvitationsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.InvitationsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.InvitationsClient getInvitationsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.InvitationsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.LeaderboardsClient getLeaderboardsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.LeaderboardsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.LeaderboardsClient getLeaderboardsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.LeaderboardsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.NotificationsClient getNotificationsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.NotificationsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.NotificationsClient getNotificationsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.NotificationsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.PlayerStatsClient getPlayerStatsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.PlayerStatsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.PlayerStatsClient getPlayerStatsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.PlayerStatsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.PlayersClient getPlayersClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.PlayersClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.PlayersClient getPlayersClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.PlayersClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.RealTimeMultiplayerClient getRealTimeMultiplayerClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.RealTimeMultiplayerClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.RealTimeMultiplayerClient getRealTimeMultiplayerClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.RealTimeMultiplayerClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    @java.lang.Deprecated
    public static int getSdkVariant(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
        return zza(googleApiClient, true).zzasn();
    }

    @java.lang.Deprecated
    public static android.content.Intent getSettingsIntent(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
        return zza(googleApiClient, true).zzasl();
    }

    public static com.google.android.gms.games.SnapshotsClient getSnapshotsClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.SnapshotsClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.SnapshotsClient getSnapshotsClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.SnapshotsClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.TurnBasedMultiplayerClient getTurnBasedMultiplayerClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.TurnBasedMultiplayerClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.TurnBasedMultiplayerClient getTurnBasedMultiplayerClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.TurnBasedMultiplayerClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.VideosClient getVideosClient(android.app.Activity activity, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.VideosClient(activity, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    public static com.google.android.gms.games.VideosClient getVideosClient(android.content.Context context, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(googleSignInAccount, "GoogleSignInAccount must not be null");
        return new com.google.android.gms.games.VideosClient(context, com.google.android.gms.games.Games.GamesOptions.zza(googleSignInAccount, null).build());
    }

    @java.lang.Deprecated
    public static void setGravityForPopups(com.google.android.gms.common.api.GoogleApiClient googleApiClient, int i) {
        com.google.android.gms.games.internal.GamesClientImpl gamesClientImplZza = zza(googleApiClient, false);
        if (gamesClientImplZza != null) {
            gamesClientImplZza.zzdi(i);
        }
    }

    @java.lang.Deprecated
    public static void setViewForPopups(com.google.android.gms.common.api.GoogleApiClient googleApiClient, android.view.View view) {
        com.google.android.gms.common.internal.zzbq.checkNotNull(view);
        com.google.android.gms.games.internal.GamesClientImpl gamesClientImplZza = zza(googleApiClient, false);
        if (gamesClientImplZza != null) {
            gamesClientImplZza.zzz(view);
        }
    }

    @java.lang.Deprecated
    public static com.google.android.gms.common.api.PendingResult<com.google.android.gms.common.api.Status> signOut(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
        return googleApiClient.zze(new com.google.android.gms.games.zzl(googleApiClient));
    }

    public static com.google.android.gms.games.internal.GamesClientImpl zza(com.google.android.gms.common.api.GoogleApiClient googleApiClient, boolean z) {
        com.google.android.gms.common.internal.zzbq.checkArgument(googleApiClient != null, "GoogleApiClient parameter is required.");
        com.google.android.gms.common.internal.zzbq.zza(googleApiClient.isConnected(), "GoogleApiClient must be connected.");
        return zzb(googleApiClient, z);
    }

    public static com.google.android.gms.games.internal.GamesClientImpl zzb(com.google.android.gms.common.api.GoogleApiClient googleApiClient, boolean z) {
        com.google.android.gms.common.internal.zzbq.zza(googleApiClient.zza(API), "GoogleApiClient is not configured to use the Games Api. Pass Games.API into GoogleApiClient.Builder#addApi() to use this feature.");
        boolean zHasConnectedApi = googleApiClient.hasConnectedApi(API);
        if (z && !zHasConnectedApi) {
            throw new java.lang.IllegalStateException("GoogleApiClient has an optional Games.API and is not connected to Games. Use GoogleApiClient.hasConnectedApi(Games.API) to guard this call.");
        }
        if (zHasConnectedApi) {
            return (com.google.android.gms.games.internal.GamesClientImpl) googleApiClient.zza(zzebf);
        }
        return null;
    }

    public static com.google.android.gms.games.internal.GamesClientImpl zzg(com.google.android.gms.common.api.GoogleApiClient googleApiClient) {
        return zza(googleApiClient, true);
    }
}
