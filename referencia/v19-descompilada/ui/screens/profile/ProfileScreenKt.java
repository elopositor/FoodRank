package com.foodrankchallenge.ui.screens.profile;

import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TimePickerKt;
import androidx.compose.material3.TimePickerState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.hilt.navigation.compose.HiltViewModelKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.profileinstaller.ProfileVerifier;
import com.foodrankchallenge.domain.model.User;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ag\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u0081\u0001\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003¢\u0006\u0002\u0010\u001a\u001aM\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00042\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003¢\u0006\u0002\u0010\"\u001a!\u0010#\u001a\u00020\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0%H\u0003¢\u0006\u0002\u0010'\u001a\u001d\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010+¨\u0006,²\u0006\n\u0010-\u001a\u00020.X\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"ProfileScreen", "", "onOpenHistory", "Lkotlin/Function1;", "", "onOpenParameters", "Lkotlin/Function0;", "onOpenStats", "onOpenAdmin", "onSignOut", "viewModel", "Lcom/foodrankchallenge/ui/screens/profile/ProfileViewModel;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/profile/ProfileViewModel;Landroidx/compose/runtime/Composer;II)V", "NotificationSettingsCard", "wellnessEnabled", "", "wellnessHour", "", "wellnessMinute", "moodEnabled", "moodHour", "moodMinute", "onWellnessToggle", "onWellnessTimeClick", "onMoodToggle", "onMoodTimeClick", "(ZIIZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TimePickerDialog", "initialHour", "initialMinute", "title", "onConfirm", "Lkotlin/Function2;", "onDismiss", "(IILjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StatsGrid", "stats", "", "", "(Ljava/util/Map;Landroidx/compose/runtime/Composer;I)V", "StatItem", Constants.ScionAnalytics.PARAM_LABEL, Values.VECTOR_MAP_VECTORS_KEY, "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_debug", "uiState", "Lcom/foodrankchallenge/ui/screens/profile/ProfileUiState;", "showSignOutDialog", "showWellnessTimePicker", "showMoodTimePicker"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ProfileScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass11 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onOpenAdmin;
        final /* synthetic */ Function1<String, Unit> $onOpenHistory;
        final /* synthetic */ Function0<Unit> $onOpenParameters;
        final /* synthetic */ Function0<Unit> $onOpenStats;
        final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $photoPickerLauncher;
        final /* synthetic */ MutableState<Boolean> $showMoodTimePicker$delegate;
        final /* synthetic */ MutableState<Boolean> $showWellnessTimePicker$delegate;
        final /* synthetic */ State<ProfileUiState> $uiState$delegate;
        final /* synthetic */ ProfileViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass11(State<ProfileUiState> state, ProfileViewModel profileViewModel, ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, Function0<Unit> function0, Function1<? super String, Unit> function1, Function0<Unit> function2, Function0<Unit> function3, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$uiState$delegate = state;
            this.$viewModel = profileViewModel;
            this.$photoPickerLauncher = managedActivityResultLauncher;
            this.$onOpenStats = function0;
            this.$onOpenHistory = function1;
            this.$onOpenParameters = function2;
            this.$onOpenAdmin = function3;
            this.$showWellnessTimePicker$delegate = mutableState;
            this.$showMoodTimePicker$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$8$lambda$1$lambda$0(ProfileViewModel profileViewModel, MutableState mutableState, State state, boolean z) {
            if (z) {
                ProfileScreenKt.ProfileScreen$lambda$10(mutableState, true);
            } else {
                profileViewModel.setWellnessNotification(false, ProfileScreenKt.ProfileScreen$lambda$4(state).getWellnessHour(), ProfileScreenKt.ProfileScreen$lambda$4(state).getWellnessMinute());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$8$lambda$3$lambda$2(MutableState mutableState) {
            ProfileScreenKt.ProfileScreen$lambda$10(mutableState, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$8$lambda$5$lambda$4(ProfileViewModel profileViewModel, MutableState mutableState, State state, boolean z) {
            if (z) {
                ProfileScreenKt.ProfileScreen$lambda$13(mutableState, true);
            } else {
                profileViewModel.setMoodNotification(false, ProfileScreenKt.ProfileScreen$lambda$4(state).getMoodHour(), ProfileScreenKt.ProfileScreen$lambda$4(state).getMoodMinute());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$8$lambda$7$lambda$6(MutableState mutableState) {
            ProfileScreenKt.ProfileScreen$lambda$13(mutableState, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer composer, int i) {
            Function0<ComposeUiNode> function0;
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Unit unit;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation(composer, "C103@3789L21,99@3652L7584:ProfileScreen.kt#yfurbq");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= composer.changed(padding) ? 4 : 2;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-977426431, i2, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen.<anonymous> (ProfileScreen.kt:99)");
            }
            Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dp.m6666constructorimpl(16));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
            final State<ProfileUiState> state = this.$uiState$delegate;
            final ProfileViewModel profileViewModel = this.$viewModel;
            ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$photoPickerLauncher;
            Function0<Unit> function1 = this.$onOpenStats;
            Function1<String, Unit> function2 = this.$onOpenHistory;
            Function0<Unit> function3 = this.$onOpenParameters;
            Function0<Unit> function4 = this.$onOpenAdmin;
            final MutableState<Boolean> mutableState = this.$showWellnessTimePicker$delegate;
            final MutableState<Boolean> mutableState2 = this.$showMoodTimePicker$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function0 = constructor;
                composer.createNode(function0);
            } else {
                function0 = constructor;
                composer.useNode();
            }
            Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, 15393813, "C:ProfileScreen.kt#yfurbq");
            User user = ProfileScreenKt.ProfileScreen$lambda$4(state).getUser();
            composer.startReplaceGroup(-553692493);
            ComposerKt.sourceInformation(composer, "*109@4053L3672,109@4012L3713,180@7768L32,183@7899L2065,183@7858L2106,225@10419L217,229@10680L33,230@10750L201,234@10991L29,218@10016L1022");
            if (user == null) {
                unit = null;
            } else {
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-666399530, true, new ProfileScreenKt$ProfileScreen$11$1$1$1(managedActivityResultLauncher, user, state), composer, 54), composer, 196614, 30);
                ProfileScreenKt.StatsGrid(ProfileScreenKt.ProfileScreen$lambda$4(state).getStats(), composer, 0);
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(279413645, true, new ProfileScreenKt$ProfileScreen$11$1$1$2(function1, function2, state, function3, user, function4), composer, 54), composer, 196614, 30);
                boolean wellnessEnabled = ProfileScreenKt.ProfileScreen$lambda$4(state).getWellnessEnabled();
                int wellnessHour = ProfileScreenKt.ProfileScreen$lambda$4(state).getWellnessHour();
                int wellnessMinute = ProfileScreenKt.ProfileScreen$lambda$4(state).getWellnessMinute();
                boolean moodEnabled = ProfileScreenKt.ProfileScreen$lambda$4(state).getMoodEnabled();
                int moodHour = ProfileScreenKt.ProfileScreen$lambda$4(state).getMoodHour();
                int moodMinute = ProfileScreenKt.ProfileScreen$lambda$4(state).getMoodMinute();
                composer.startReplaceGroup(-365403001);
                ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(profileViewModel) | composer.changed(state);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return ProfileScreenKt.AnonymousClass11.invoke$lambda$11$lambda$8$lambda$1$lambda$0(profileViewModel, mutableState, state, ((Boolean) obj5).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                Function1 function5 = (Function1) obj;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-365394833);
                ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileScreenKt.AnonymousClass11.invoke$lambda$11$lambda$8$lambda$3$lambda$2(mutableState);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                } else {
                    obj2 = objRememberedValue2;
                }
                Function0 function6 = (Function0) obj2;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-365392425);
                ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(profileViewModel) | composer.changed(state);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    obj3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return ProfileScreenKt.AnonymousClass11.invoke$lambda$11$lambda$8$lambda$5$lambda$4(profileViewModel, mutableState2, state, ((Boolean) obj5).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(obj3);
                } else {
                    obj3 = objRememberedValue3;
                }
                Function1 function7 = (Function1) obj3;
                composer.endReplaceGroup();
                composer.startReplaceGroup(-365384885);
                ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    obj4 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$11$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileScreenKt.AnonymousClass11.invoke$lambda$11$lambda$8$lambda$7$lambda$6(mutableState2);
                        }
                    };
                    composer.updateRememberedValue(obj4);
                } else {
                    obj4 = objRememberedValue4;
                }
                composer.endReplaceGroup();
                ProfileScreenKt.NotificationSettingsCard(wellnessEnabled, wellnessHour, wellnessMinute, moodEnabled, moodHour, moodMinute, function5, function6, function7, (Function0) obj4, composer, 817889280);
                Unit unit2 = Unit.INSTANCE;
                unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-553692754);
            ComposerKt.sourceInformation(composer, "*238@11079L133");
            if (unit == null) {
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int i6 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer);
                Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = (i6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i8 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, 1607289531, "C239@11167L27:ProfileScreen.kt#yfurbq");
                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Unit unit3 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onSignOut;
        final /* synthetic */ ProfileViewModel $viewModel;

        AnonymousClass4(ProfileViewModel profileViewModel, Function0<Unit> function0) {
            this.$viewModel = profileViewModel;
            this.$onSignOut = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ProfileViewModel profileViewModel, Function0 function0) {
            profileViewModel.signOut();
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C52@2107L36,52@2090L72:ProfileScreen.kt#yfurbq");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1605161597, i, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen.<anonymous> (ProfileScreen.kt:52)");
            }
            composer.startReplaceGroup(-1887025324);
            ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$viewModel) | composer.changed(this.$onSignOut);
            final ProfileViewModel profileViewModel = this.$viewModel;
            final Function0<Unit> function0 = this.$onSignOut;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProfileScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(profileViewModel, function0);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.Button((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7360getLambda1$app_debug(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: ProfileScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $showSignOutDialog$delegate;

        AnonymousClass5(MutableState<Boolean> mutableState) {
            this.$showSignOutDialog$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            ProfileScreenKt.ProfileScreen$lambda$7(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C55@2245L29,55@2224L72:ProfileScreen.kt#yfurbq");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1597162623, i, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen.<anonymous> (ProfileScreen.kt:55)");
            }
            composer.startReplaceGroup(-1887020915);
            ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showSignOutDialog$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProfileScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7371getLambda2$app_debug(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$TimePickerDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProfileScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07891 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<Integer, Integer, Unit> $onConfirm;
        final /* synthetic */ TimePickerState $state;

        /* JADX WARN: Multi-variable type inference failed */
        C07891(Function2<? super Integer, ? super Integer, Unit> function2, TimePickerState timePickerState) {
            this.$onConfirm = function2;
            this.$state = timePickerState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function2 function2, TimePickerState timePickerState) {
            function2.invoke(Integer.valueOf(timePickerState.getHour()), Integer.valueOf(timePickerState.getMinute()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            Object obj;
            ComposerKt.sourceInformation(composer, "C336@14976L39,336@14959L77:ProfileScreen.kt#yfurbq");
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1926931899, i, -1, "com.foodrankchallenge.ui.screens.profile.TimePickerDialog.<anonymous> (ProfileScreen.kt:336)");
            }
            composer.startReplaceGroup(-1522486483);
            ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
            boolean zChanged = composer.changed(this.$onConfirm) | composer.changedInstance(this.$state);
            final Function2<Integer, Integer, Unit> function2 = this.$onConfirm;
            final TimePickerState timePickerState = this.$state;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$TimePickerDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProfileScreenKt.C07891.invoke$lambda$1$lambda$0(function2, timePickerState);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            ButtonKt.Button((Function0) obj, null, false, null, null, null, null, null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7370getLambda19$app_debug(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NotificationSettingsCard(final boolean z, final int i, final int i2, final boolean z2, final int i3, final int i4, final Function1<? super Boolean, Unit> function1, final Function0<Unit> function0, final Function1<? super Boolean, Unit> function2, final Function0<Unit> function3, Composer composer, final int i5) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1221589801);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NotificationSettingsCard)P(7,8,9!3,6,5,4)259@11636L2661,259@11595L2702:ProfileScreen.kt#yfurbq");
        int i6 = i5;
        if ((i5 & 6) == 0) {
            i6 |= composerStartRestartGroup.changed(z) ? 4 : 2;
        }
        if ((i5 & 48) == 0) {
            i6 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= composerStartRestartGroup.changed(i2) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= composerStartRestartGroup.changed(i3) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= composerStartRestartGroup.changed(i4) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i5) == 0) {
            i6 |= composerStartRestartGroup.changedInstance(function3) ? 536870912 : 268435456;
        }
        if ((306783379 & i6) == 306783378 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1221589801, i6, -1, "com.foodrankchallenge.ui.screens.profile.NotificationSettingsCard (ProfileScreen.kt:258)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1727211483, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.NotificationSettingsCard.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r22v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
                    	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
                    	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                    */
                public final void invoke(androidx.compose.foundation.layout.ColumnScope r131, androidx.compose.runtime.Composer r132, int r133) {
                    /*
                        Method dump skipped, instruction units count: 2766
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.AnonymousClass1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProfileScreenKt.NotificationSettingsCard$lambda$28(z, i, i2, z2, i3, i4, function1, function0, function2, function3, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsCard$lambda$28(boolean z, int i, int i2, boolean z2, int i3, int i4, Function1 function1, Function0 function0, Function1 function2, Function0 function3, int i5, Composer composer, int i6) {
        NotificationSettingsCard(z, i, i2, z2, i3, i4, function1, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
        return Unit.INSTANCE;
    }

    public static final void ProfileScreen(final Function1<? super String, Unit> onOpenHistory, final Function0<Unit> onOpenParameters, Function0<Unit> function0, Function0<Unit> function1, final Function0<Unit> onSignOut, ProfileViewModel profileViewModel, Composer composer, final int i, final int i2) {
        Function0<Unit> function2;
        Function0<Unit> function3;
        ProfileViewModel profileViewModel2;
        Function0<Unit> function4;
        Function0<Unit> function5;
        Function0<Unit> function6;
        final ProfileViewModel profileViewModel3;
        int i3;
        Function0<Unit> function7;
        Object obj;
        Object obj2;
        Object objMutableStateOf$default;
        Object objMutableStateOf$default2;
        Object objMutableStateOf$default3;
        Object obj3;
        MutableState mutableState;
        boolean z;
        final MutableState mutableState2;
        ProfileViewModel profileViewModel4;
        Composer composer2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Intrinsics.checkNotNullParameter(onOpenHistory, "onOpenHistory");
        Intrinsics.checkNotNullParameter(onOpenParameters, "onOpenParameters");
        Intrinsics.checkNotNullParameter(onSignOut, "onSignOut");
        Composer composerStartRestartGroup = composer.startRestartGroup(1230478576);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ProfileScreen)P(1,2,3)35@1385L29,36@1444L34,39@1547L34,40@1612L34,44@1775L49,42@1678L146,87@3221L403,98@3631L7611,86@3194L8048:ProfileScreen.kt#yfurbq");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onOpenHistory) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onOpenParameters) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 |= 384;
            function2 = function0;
        } else if ((i & 384) == 0) {
            function2 = function0;
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i4 |= 3072;
            function3 = function1;
        } else if ((i & 3072) == 0) {
            function3 = function1;
            i4 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if ((i2 & 16) != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onSignOut) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                profileViewModel2 = profileViewModel;
                int i7 = composerStartRestartGroup.changedInstance(profileViewModel2) ? 131072 : 65536;
                i4 |= i7;
            } else {
                profileViewModel2 = profileViewModel;
            }
            i4 |= i7;
        } else {
            profileViewModel2 = profileViewModel;
        }
        int i8 = i4;
        if ((i8 & 74899) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            function6 = function2;
            function7 = function3;
            composer2 = composerStartRestartGroup;
            profileViewModel4 = profileViewModel2;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "30@1229L2,31@1263L2,33@1328L15");
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i5 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-103413517);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj2);
                    } else {
                        obj2 = objRememberedValue;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) obj2;
                } else {
                    function4 = function2;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-103412429);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue2;
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function0) obj;
                } else {
                    function5 = function3;
                }
                if ((i2 & 32) != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1890788296);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModelProvider.Factory factoryCreateHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, composerStartRestartGroup, 0 & 14);
                    int i9 = (0 & 14) | (0 & 112);
                    composerStartRestartGroup.startReplaceableGroup(1729797275);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                    ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) ProfileViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i9 << 3) & 896) | 36936, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    profileViewModel3 = (ProfileViewModel) viewModel;
                    function6 = function4;
                    i3 = i8 & (-458753);
                    function7 = function5;
                } else {
                    function6 = function4;
                    profileViewModel3 = profileViewModel2;
                    i3 = i8;
                    function7 = function5;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 32) != 0) {
                    i8 &= -458753;
                }
                function6 = function2;
                function7 = function3;
                profileViewModel3 = profileViewModel2;
                i3 = i8;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1230478576, i3, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen (ProfileScreen.kt:34)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(profileViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(-103406605);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue3;
            }
            final MutableState mutableState3 = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-103403309);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default2);
            } else {
                objMutableStateOf$default2 = objRememberedValue4;
            }
            final MutableState mutableState4 = (MutableState) objMutableStateOf$default2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-103401229);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default3);
            } else {
                objMutableStateOf$default3 = objRememberedValue5;
            }
            MutableState mutableState5 = (MutableState) objMutableStateOf$default3;
            composerStartRestartGroup.endReplaceGroup();
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            composerStartRestartGroup.startReplaceGroup(-103395998);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(profileViewModel3);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                obj3 = new Function1() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj8) {
                        return ProfileScreenKt.ProfileScreen$lambda$16$lambda$15(profileViewModel3, (Uri) obj8);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue6;
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) obj3, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-103393791);
            ComposerKt.sourceInformation(composerStartRestartGroup, "48@1907L29,51@2072L104,54@2206L104,47@1863L457");
            if (ProfileScreen$lambda$6(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(-103391794);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    obj7 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileScreenKt.ProfileScreen$lambda$18$lambda$17(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj7);
                } else {
                    obj7 = objRememberedValue7;
                }
                composerStartRestartGroup.endReplaceGroup();
                AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0((Function0) obj7, ComposableLambdaKt.rememberComposableLambda(1605161597, true, new AnonymousClass4(profileViewModel3, onSignOut), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1597162623, true, new AnonymousClass5(mutableState3), composerStartRestartGroup, 54), null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7373getLambda3$app_debug(), ComposableSingletons$ProfileScreenKt.INSTANCE.m7374getLambda4$app_debug(), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-103377784);
            ComposerKt.sourceInformation(composerStartRestartGroup, "65@2563L132,69@2721L34,61@2370L395");
            if (ProfileScreen$lambda$9(mutableState4)) {
                int wellnessHour = ProfileScreen$lambda$4(stateCollectAsStateWithLifecycle).getWellnessHour();
                int wellnessMinute = ProfileScreen$lambda$4(stateCollectAsStateWithLifecycle).getWellnessMinute();
                composerStartRestartGroup.startReplaceGroup(-103370699);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(profileViewModel3);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            return ProfileScreenKt.ProfileScreen$lambda$20$lambda$19(profileViewModel3, mutableState4, ((Integer) obj8).intValue(), ((Integer) obj9).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                Function2 function8 = (Function2) objRememberedValue8;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-103365741);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    obj6 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileScreenKt.ProfileScreen$lambda$22$lambda$21(mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj6);
                } else {
                    obj6 = objRememberedValue9;
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableState = mutableState5;
                z = false;
                TimePickerDialog(wellnessHour, wellnessMinute, "Hora recordatorio bienestar", function8, (Function0) obj6, composerStartRestartGroup, 24960);
            } else {
                mutableState = mutableState5;
                z = false;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-103363572);
            ComposerKt.sourceInformation(composerStartRestartGroup, "78@2992L124,82@3142L30,74@2811L371");
            if (ProfileScreen$lambda$12(mutableState)) {
                int moodHour = ProfileScreen$lambda$4(stateCollectAsStateWithLifecycle).getMoodHour();
                int moodMinute = ProfileScreen$lambda$4(stateCollectAsStateWithLifecycle).getMoodMinute();
                composerStartRestartGroup.startReplaceGroup(-103356979);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(profileViewModel3);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState;
                    obj4 = new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            return ProfileScreenKt.ProfileScreen$lambda$24$lambda$23(profileViewModel3, mutableState2, ((Integer) obj8).intValue(), ((Integer) obj9).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj4);
                } else {
                    mutableState2 = mutableState;
                    obj4 = objRememberedValue10;
                }
                Function2 function9 = (Function2) obj4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-103352273);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProfileScreen.kt#9igjgp");
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    obj5 = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProfileScreenKt.ProfileScreen$lambda$26$lambda$25(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj5);
                } else {
                    obj5 = objRememberedValue11;
                }
                composerStartRestartGroup.endReplaceGroup();
                TimePickerDialog(moodHour, moodMinute, "Hora recordatorio animo", function9, (Function0) obj5, composerStartRestartGroup, 24960);
            } else {
                mutableState2 = mutableState;
            }
            composerStartRestartGroup.endReplaceGroup();
            profileViewModel4 = profileViewModel3;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(375549356, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.ProfileScreen.10

                /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$10$1, reason: invalid class name */
                /* JADX INFO: compiled from: ProfileScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<Boolean> $showSignOutDialog$delegate;

                    AnonymousClass1(MutableState<Boolean> mutableState) {
                        this.$showSignOutDialog$delegate = mutableState;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
                        ProfileScreenKt.ProfileScreen$lambda$7(mutableState, true);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TopAppBar, Composer composer, int i) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
                        ComposerKt.sourceInformation(composer, "C91@3392L28,91@3371L211:ProfileScreen.kt#yfurbq");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1044194341, i, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen.<anonymous>.<anonymous> (ProfileScreen.kt:91)");
                        }
                        composer.startReplaceGroup(-553717269);
                        ComposerKt.sourceInformation(composer, "CC(remember):ProfileScreen.kt#9igjgp");
                        final MutableState<Boolean> mutableState = this.$showSignOutDialog$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$ProfileScreen$10$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ProfileScreenKt.AnonymousClass10.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            composer.updateRememberedValue(obj);
                        } else {
                            obj = objRememberedValue;
                        }
                        composer.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) obj, null, false, null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7376getLambda6$app_debug(), composer, 196614, 30);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i10) {
                    ComposerKt.sourceInformation(composer3, "C90@3349L251,88@3235L379:ProfileScreen.kt#yfurbq");
                    if ((i10 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(375549356, i10, -1, "com.foodrankchallenge.ui.screens.profile.ProfileScreen.<anonymous> (ProfileScreen.kt:88)");
                    }
                    AppBarKt.m1797TopAppBarGHTll3U(ComposableSingletons$ProfileScreenKt.INSTANCE.m7375getLambda5$app_debug(), null, null, ComposableLambdaKt.rememberComposableLambda(-1044194341, true, new AnonymousClass1(mutableState3), composer3, 54), 0.0f, null, null, null, composer3, 3078, 246);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-977426431, true, new AnonymousClass11(stateCollectAsStateWithLifecycle, profileViewModel3, managedActivityResultLauncherRememberLauncherForActivityResult, function6, onOpenHistory, onOpenParameters, function7, mutableState4, mutableState2), composer2, 54), composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function10 = function6;
            final Function0<Unit> function11 = function7;
            final ProfileViewModel profileViewModel5 = profileViewModel4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj8, Object obj9) {
                    return ProfileScreenKt.ProfileScreen$lambda$27(onOpenHistory, onOpenParameters, function10, function11, onSignOut, profileViewModel5, i, i2, (Composer) obj8, ((Integer) obj9).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileScreen$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProfileScreen$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$16$lambda$15(ProfileViewModel profileViewModel, Uri uri) {
        if (uri != null) {
            profileViewModel.updatePhoto(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$18$lambda$17(MutableState mutableState) {
        ProfileScreen$lambda$7(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$20$lambda$19(ProfileViewModel profileViewModel, MutableState mutableState, int i, int i2) {
        profileViewModel.setWellnessNotification(true, i, i2);
        ProfileScreen$lambda$10(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$22$lambda$21(MutableState mutableState) {
        ProfileScreen$lambda$10(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$24$lambda$23(ProfileViewModel profileViewModel, MutableState mutableState, int i, int i2) {
        profileViewModel.setMoodNotification(true, i, i2);
        ProfileScreen$lambda$13(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$26$lambda$25(MutableState mutableState) {
        ProfileScreen$lambda$13(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfileScreen$lambda$27(Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, ProfileViewModel profileViewModel, int i, int i2, Composer composer, int i3) {
        ProfileScreen(function1, function0, function2, function3, function4, profileViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProfileUiState ProfileScreen$lambda$4(State<ProfileUiState> state) {
        return state.getValue();
    }

    private static final boolean ProfileScreen$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProfileScreen$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ProfileScreen$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatItem(final String str, final String str2, Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1834306346);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatItem)370@16185L336:ProfileScreen.kt#yfurbq");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1834306346, i3, -1, "com.foodrankchallenge.ui.screens.profile.StatItem (ProfileScreen.kt:369)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i4 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 257434740, "C371@16288L10,372@16379L11,371@16254L145,373@16442L10,373@16486L11,373@16408L107:ProfileScreen.kt#yfurbq");
            TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getHeadlineMedium(), composerStartRestartGroup, ((i3 >> 3) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
            composer2 = composerStartRestartGroup;
            TextKt.m2717Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, i3 & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProfileScreenKt.StatItem$lambda$32(str, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatItem$lambda$32(String str, String str2, int i, Composer composer, int i2) {
        StatItem(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatsGrid(final Map<String, ? extends Object> map, Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2001121028);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatsGrid)346@15264L848,346@15223L889:ProfileScreen.kt#yfurbq");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(map) ? 4 : 2;
        }
        int i3 = i2;
        if ((i3 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2001121028, i3, -1, "com.foodrankchallenge.ui.screens.profile.StatsGrid (ProfileScreen.kt:345)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-173169554, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.StatsGrid.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope Card, Composer composer2, int i4) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    String string;
                    Intrinsics.checkNotNullParameter(Card, "$this$Card");
                    ComposerKt.sourceInformation(composer2, "C347@15274L832:ProfileScreen.kt#yfurbq");
                    if ((i4 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-173169554, i4, -1, "com.foodrankchallenge.ui.screens.profile.StatsGrid.<anonymous> (ProfileScreen.kt:347)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16));
                    Map<String, Object> map2 = map;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i5 = ((((6 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function0 = constructor;
                        composer2.createNode(function0);
                    } else {
                        function0 = constructor;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = (i5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i7 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 824195911, "C348@15378L10,348@15331L100,349@15444L30,350@15487L609:ProfileScreen.kt#yfurbq");
                    TextKt.m2717Text4IGK_g("Mis estadisticas", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 196614, 0, 65502);
                    SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(12)), composer2, 6);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceEvenly, Alignment.INSTANCE.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int i8 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        function1 = constructor2;
                        composer2.createNode(function1);
                    } else {
                        function1 = constructor2;
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i10 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -827877059, "C351@15594L143,355@15754L157,359@15928L154:ProfileScreen.kt#yfurbq");
                    Object obj = map2.get("totalMeals");
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    if (num == null || (string = num.toString()) == null) {
                        string = "0";
                    }
                    ProfileScreenKt.StatItem("Comidas", string, composer2, 6);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    Object obj2 = map2.get("averageScore");
                    Double d = obj2 instanceof Double ? (Double) obj2 : null;
                    String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d != null ? d.doubleValue() : 0.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    ProfileScreenKt.StatItem("Media", str, composer2, 6);
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    Object obj3 = map2.get("bestScore");
                    Double d2 = obj3 instanceof Double ? (Double) obj3 : null;
                    String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    ProfileScreenKt.StatItem("Mejor", str2, composer2, 6);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProfileScreenKt.StatsGrid$lambda$30(map, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatsGrid$lambda$30(Map map, int i, Composer composer, int i2) {
        StatsGrid(map, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TimePickerDialog(final int i, final int i2, final String str, final Function2<? super Integer, ? super Integer, Unit> function2, final Function0<Unit> function0, Composer composer, final int i3) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1756582003);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimePickerDialog)P(!2,4)326@14529L98,335@14945L101,338@15072L76,329@14699L45,330@14761L158,327@14632L522:ProfileScreen.kt#yfurbq");
        int i4 = i3;
        if ((i3 & 6) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 4 : 2;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1756582003, i4, -1, "com.foodrankchallenge.ui.screens.profile.TimePickerDialog (ProfileScreen.kt:325)");
            }
            final TimePickerState timePickerStateRememberTimePickerState = TimePickerKt.rememberTimePickerState(i, i2, true, composerStartRestartGroup, (i4 & 14) | 384 | (i4 & 112), 0);
            AndroidAlertDialog_androidKt.m1785AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-1926931899, true, new C07891(function2, timePickerStateRememberTimePickerState), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1044856451, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.TimePickerDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    ComposerKt.sourceInformation(composer2, "C339@15086L52:ProfileScreen.kt#yfurbq");
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1044856451, i5, -1, "com.foodrankchallenge.ui.screens.profile.TimePickerDialog.<anonymous> (ProfileScreen.kt:339)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ProfileScreenKt.INSTANCE.m7372getLambda20$app_debug(), composer2, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-278322495, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.TimePickerDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    ComposerKt.sourceInformation(composer2, "C329@14701L41:ProfileScreen.kt#yfurbq");
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-278322495, i5, -1, "com.foodrankchallenge.ui.screens.profile.TimePickerDialog.<anonymous> (ProfileScreen.kt:329)");
                    }
                    TextKt.m2717Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131038);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-939911968, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt.TimePickerDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i5) {
                    ComposerKt.sourceInformation(composer2, "C331@14775L134:ProfileScreen.kt#yfurbq");
                    if ((i5 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-939911968, i5, -1, "com.foodrankchallenge.ui.screens.profile.TimePickerDialog.<anonymous> (ProfileScreen.kt:331)");
                    }
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    TimePickerState timePickerState = timePickerStateRememberTimePickerState;
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i6 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer2);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = (i6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i8 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -944616219, "C332@14870L25:ProfileScreen.kt#yfurbq");
                    TimePickerKt.m2744TimePickermT9BvqQ(timePickerState, null, null, 0, composer2, 0, 14);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, ((i4 >> 12) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.profile.ProfileScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProfileScreenKt.TimePickerDialog$lambda$29(i, i2, str, function2, function0, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimePickerDialog$lambda$29(int i, int i2, String str, Function2 function2, Function0 function0, int i3, Composer composer, int i4) {
        TimePickerDialog(i, i2, str, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
