package com.foodrankchallenge.ui.screens.digestive;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SaveKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ExposedDropdownMenuBoxScope;
import androidx.compose.material3.ExposedDropdownMenuDefaults;
import androidx.compose.material3.ExposedDropdownMenu_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuAnchorType;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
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
import com.google.firebase.storage.internal.ExponentialBackoffSender;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a7\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001aM\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"DigestivePrivacyScreen", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Lcom/foodrankchallenge/ui/screens/digestive/DigestivePrivacyViewModel;", "(Lkotlin/jvm/functions/Function0;Lcom/foodrankchallenge/ui/screens/digestive/DigestivePrivacyViewModel;Landroidx/compose/runtime/Composer;II)V", "PartnerPicker", "selectedId", "", "users", "", "Lcom/foodrankchallenge/domain/model/User;", "onSelect", "Lkotlin/Function1;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "PrivacyToggleRow", Constants.ScionAnalytics.PARAM_LABEL, "description", Values.VECTOR_MAP_VECTORS_KEY, "", "bold", "warningColor", "onChange", "(Ljava/lang/String;Ljava/lang/String;ZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app_debug", "state", "Lcom/foodrankchallenge/ui/screens/digestive/DigestivePrivacyUiState;", "expanded"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DigestivePrivacyScreenKt {

    /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$PartnerPicker$2, reason: invalid class name */
    /* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ExposedDropdownMenuBoxScope, Composer, Integer, Unit> {
        final /* synthetic */ String $displayText;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ Function1<String, Unit> $onSelect;
        final /* synthetic */ List<User> $users;

        /* JADX INFO: renamed from: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$PartnerPicker$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: DigestivePrivacyScreen.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $expanded$delegate;
            final /* synthetic */ Function1<String, Unit> $onSelect;
            final /* synthetic */ List<User> $users;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(List<User> list, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState) {
                this.$users = list;
                this.$onSelect = function1;
                this.$expanded$delegate = mutableState;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, User user, MutableState mutableState) {
                function1.invoke(user.getId());
                DigestivePrivacyScreenKt.PartnerPicker$lambda$7(mutableState, false);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope ExposedDropdownMenu, Composer composer, int i) {
                Object obj;
                Intrinsics.checkNotNullParameter(ExposedDropdownMenu, "$this$ExposedDropdownMenu");
                ComposerKt.sourceInformation(composer, "C*202@9920L19,203@9971L39,201@9875L238:DigestivePrivacyScreen.kt#f9gjzf");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1152003939, i, -1, "com.foodrankchallenge.ui.screens.digestive.PartnerPicker.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:200)");
                }
                List<User> list = this.$users;
                final Function1<String, Unit> function1 = this.$onSelect;
                final MutableState<Boolean> mutableState = this.$expanded$delegate;
                for (final User user : list) {
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(172887977, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$PartnerPicker$2$4$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            ComposerKt.sourceInformation(composer2, "C202@9922L15:DigestivePrivacyScreen.kt#f9gjzf");
                            if ((i2 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(172887977, i2, -1, "com.foodrankchallenge.ui.screens.digestive.PartnerPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:202)");
                            }
                            TextKt.m2717Text4IGK_g(user.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54);
                    composer.startReplaceGroup(1318013505);
                    ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(function1) | composer.changedInstance(user);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        obj = new Function0() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$PartnerPicker$2$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DigestivePrivacyScreenKt.AnonymousClass2.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(function1, user, mutableState);
                            }
                        };
                        composer.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue;
                    }
                    composer.endReplaceGroup();
                    AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) obj, null, null, null, false, null, ExposedDropdownMenuDefaults.INSTANCE.getItemContentPadding(), null, composer, 6, 380);
                    function1 = function1;
                    mutableState = mutableState;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<User> list, String str, MutableState<Boolean> mutableState, Function1<? super String, Unit> function1) {
            this.$users = list;
            this.$displayText = str;
            this.$expanded$delegate = mutableState;
            this.$onSelect = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
            DigestivePrivacyScreenKt.PartnerPicker$lambda$7(mutableState, false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope, Composer composer, Integer num) {
            invoke(exposedDropdownMenuBoxScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ExposedDropdownMenuBoxScope ExposedDropdownMenuBox, Composer composer, int i) {
            Object obj;
            Object obj2;
            Intrinsics.checkNotNullParameter(ExposedDropdownMenuBox, "$this$ExposedDropdownMenuBox");
            ComposerKt.sourceInformation(composer, "C192@9331L2,195@9436L65,190@9251L479,199@9799L20,199@9821L316,199@9739L398:DigestivePrivacyScreen.kt#f9gjzf");
            int i2 = i;
            if ((i & 6) == 0) {
                i2 |= (i & 8) == 0 ? composer.changed(ExposedDropdownMenuBox) : composer.changedInstance(ExposedDropdownMenuBox) ? 4 : 2;
            }
            int i3 = i2;
            if ((i3 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(65633121, i3, -1, "com.foodrankchallenge.ui.screens.digestive.PartnerPicker.<anonymous> (DigestivePrivacyScreen.kt:190)");
            }
            Modifier modifierM2103menuAnchorfsE2BvY$default = ExposedDropdownMenuBoxScope.m2103menuAnchorfsE2BvY$default(ExposedDropdownMenuBox, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MenuAnchorType.INSTANCE.m2249getPrimaryNotEditableMg6Rgbw(), false, 2, null);
            Function2<Composer, Integer, Unit> function2M7216getLambda4$app_debug = this.$users.isEmpty() ? ComposableSingletons$DigestivePrivacyScreenKt.INSTANCE.m7216getLambda4$app_debug() : null;
            String str = this.$displayText;
            composer.startReplaceGroup(-1832488802);
            ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$PartnerPicker$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return DigestivePrivacyScreenKt.AnonymousClass2.invoke$lambda$1$lambda$0((String) obj3);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue;
            }
            composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M7217getLambda5$app_debug = ComposableSingletons$DigestivePrivacyScreenKt.INSTANCE.m7217getLambda5$app_debug();
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1<? super String, Unit>) obj, modifierM2103menuAnchorfsE2BvY$default, false, true, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) function2M7217getLambda5$app_debug, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(8932170, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt.PartnerPicker.2.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    ComposerKt.sourceInformation(composer2, "C195@9466L33:DigestivePrivacyScreen.kt#f9gjzf");
                    if ((i4 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(8932170, i4, -1, "com.foodrankchallenge.ui.screens.digestive.PartnerPicker.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:195)");
                    }
                    ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(DigestivePrivacyScreenKt.PartnerPicker$lambda$6(mutableState), null, composer2, ExposedDropdownMenuDefaults.$stable << 6, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) function2M7216getLambda4$app_debug, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 806903856, 0, 0, 8383912);
            boolean zPartnerPicker$lambda$6 = DigestivePrivacyScreenKt.PartnerPicker$lambda$6(this.$expanded$delegate);
            composer.startReplaceGroup(-1832473808);
            ComposerKt.sourceInformation(composer, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState2 = this.$expanded$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj2 = new Function0() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$PartnerPicker$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DigestivePrivacyScreenKt.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2);
                    }
                };
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue2;
            }
            composer.endReplaceGroup();
            ExposedDropdownMenuBox.m2105ExposedDropdownMenuvNxi1II(zPartnerPicker$lambda$6, (Function0) obj2, null, null, false, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1152003939, true, new AnonymousClass4(this.$users, this.$onSelect, this.$expanded$delegate), composer, 54), composer, 48, (ExposedDropdownMenuBoxScope.$stable << 3) | 6 | ((i3 << 3) & 112), PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void DigestivePrivacyScreen(final Function0<Unit> onNavigateBack, DigestivePrivacyViewModel digestivePrivacyViewModel, Composer composer, final int i, final int i2) {
        final DigestivePrivacyViewModel digestivePrivacyViewModel2;
        final DigestivePrivacyViewModel digestivePrivacyViewModel3;
        int i3;
        Object snackbarHostState;
        DigestivePrivacyScreenKt$DigestivePrivacyScreen$1$1 digestivePrivacyScreenKt$DigestivePrivacyScreen$1$1;
        Object digestivePrivacyScreenKt$DigestivePrivacyScreen$2$1;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1148526939);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DigestivePrivacyScreen)56@2535L29,57@2584L32,59@2659L86,59@2622L123,60@2778L87,60@2750L115,63@2898L266,69@3189L26,70@3222L5476,62@2871L5827:DigestivePrivacyScreen.kt#f9gjzf");
        int i4 = i;
        if ((i2 & 1) != 0) {
            i4 |= 6;
        } else if ((i & 6) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateBack) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                digestivePrivacyViewModel2 = digestivePrivacyViewModel;
                int i5 = composerStartRestartGroup.changedInstance(digestivePrivacyViewModel2) ? 32 : 16;
                i4 |= i5;
            } else {
                digestivePrivacyViewModel2 = digestivePrivacyViewModel;
            }
            i4 |= i5;
        } else {
            digestivePrivacyViewModel2 = digestivePrivacyViewModel;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "54@2480L15");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    digestivePrivacyViewModel3 = digestivePrivacyViewModel2;
                    i3 = i6 & (-113);
                } else {
                    digestivePrivacyViewModel3 = digestivePrivacyViewModel2;
                    i3 = i6;
                }
            } else if ((i2 & 2) != 0) {
                composerStartRestartGroup.startReplaceableGroup(1890788296);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(hiltViewModel)P(1)*45@1969L7,50@2112L47,51@2171L54:HiltViewModel.kt#9mcars");
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalViewModelStoreOwner.$stable);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                ViewModelProvider.Factory factoryCreateHiltViewModelFactory = HiltViewModelKt.createHiltViewModelFactory(current, composerStartRestartGroup, 0 & 14);
                int i7 = (0 & 14) | (0 & 112);
                composerStartRestartGroup.startReplaceableGroup(1729797275);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(viewModel)P(3,2,1)*80@3834L7,90@4209L68:ViewModel.kt#3tja67");
                ViewModel viewModel = ViewModelKt.viewModel((Class<ViewModel>) DigestivePrivacyViewModel.class, current, (String) null, factoryCreateHiltViewModelFactory, current instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE, composerStartRestartGroup, ((i7 << 3) & 896) | 36936, 0);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                digestivePrivacyViewModel3 = (DigestivePrivacyViewModel) viewModel;
                i3 = i6 & (-113);
            } else {
                digestivePrivacyViewModel3 = digestivePrivacyViewModel2;
                i3 = i6;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1148526939, i3, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen (DigestivePrivacyScreen.kt:55)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(digestivePrivacyViewModel3.getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            composerStartRestartGroup.startReplaceGroup(-1383009511);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                snackbarHostState = new SnackbarHostState();
                composerStartRestartGroup.updateRememberedValue(snackbarHostState);
            } else {
                snackbarHostState = objRememberedValue;
            }
            final SnackbarHostState snackbarHostState2 = (SnackbarHostState) snackbarHostState;
            composerStartRestartGroup.endReplaceGroup();
            String successMessage = DigestivePrivacyScreen$lambda$0(stateCollectAsStateWithLifecycle).getSuccessMessage();
            composerStartRestartGroup.startReplaceGroup(-1383007057);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(digestivePrivacyViewModel3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                digestivePrivacyScreenKt$DigestivePrivacyScreen$1$1 = new DigestivePrivacyScreenKt$DigestivePrivacyScreen$1$1(stateCollectAsStateWithLifecycle, snackbarHostState2, digestivePrivacyViewModel3, null);
                composerStartRestartGroup.updateRememberedValue(digestivePrivacyScreenKt$DigestivePrivacyScreen$1$1);
            } else {
                digestivePrivacyScreenKt$DigestivePrivacyScreen$1$1 = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(successMessage, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) digestivePrivacyScreenKt$DigestivePrivacyScreen$1$1, composerStartRestartGroup, 0);
            String error = DigestivePrivacyScreen$lambda$0(stateCollectAsStateWithLifecycle).getError();
            composerStartRestartGroup.startReplaceGroup(-1383003248);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(digestivePrivacyViewModel3);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                digestivePrivacyScreenKt$DigestivePrivacyScreen$2$1 = new DigestivePrivacyScreenKt$DigestivePrivacyScreen$2$1(stateCollectAsStateWithLifecycle, snackbarHostState2, digestivePrivacyViewModel3, null);
                composerStartRestartGroup.updateRememberedValue(digestivePrivacyScreenKt$DigestivePrivacyScreen$2$1);
            } else {
                digestivePrivacyScreenKt$DigestivePrivacyScreen$2$1 = objRememberedValue3;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(error, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) digestivePrivacyScreenKt$DigestivePrivacyScreen$2$1, composerStartRestartGroup, 0);
            DigestivePrivacyViewModel digestivePrivacyViewModel4 = digestivePrivacyViewModel3;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m2432ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(780496415, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt.DigestivePrivacyScreen.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    ComposerKt.sourceInformation(composer3, "C66@3044L96,64@2912L242:DigestivePrivacyScreen.kt#f9gjzf");
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(780496415, i8, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous> (DigestivePrivacyScreen.kt:64)");
                    }
                    Function2<Composer, Integer, Unit> function2M7213getLambda1$app_debug = ComposableSingletons$DigestivePrivacyScreenKt.INSTANCE.m7213getLambda1$app_debug();
                    final Function0<Unit> function0 = onNavigateBack;
                    AppBarKt.m1797TopAppBarGHTll3U(function2M7213getLambda1$app_debug, null, ComposableLambdaKt.rememberComposableLambda(1771871897, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt.DigestivePrivacyScreen.3.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i9) {
                            ComposerKt.sourceInformation(composer4, "C66@3046L92:DigestivePrivacyScreen.kt#f9gjzf");
                            if ((i9 & 3) == 2 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1771871897, i9, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:66)");
                            }
                            IconButtonKt.IconButton(function0, null, false, null, null, ComposableSingletons$DigestivePrivacyScreenKt.INSTANCE.m7214getLambda2$app_debug(), composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), null, 0.0f, null, null, null, composer3, 390, ExponentialBackoffSender.RND_MAX);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2110601695, true, new Function2<Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt.DigestivePrivacyScreen.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    ComposerKt.sourceInformation(composer3, "C69@3191L22:DigestivePrivacyScreen.kt#f9gjzf");
                    if ((i8 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2110601695, i8, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous> (DigestivePrivacyScreen.kt:69)");
                    }
                    SnackbarHostKt.SnackbarHost(snackbarHostState2, null, null, composer3, 6, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(608655082, true, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt.DigestivePrivacyScreen.5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer3, Integer num) {
                    invoke(paddingValues, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(PaddingValues padding, Composer composer3, int i8) {
                    Function0<ComposeUiNode> function0;
                    Object obj;
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    ComposerKt.sourceInformation(composer3, "C75@3380L21,71@3243L5449:DigestivePrivacyScreen.kt#f9gjzf");
                    int i9 = i8;
                    if ((i8 & 6) == 0) {
                        i9 |= composer3.changed(padding) ? 4 : 2;
                    }
                    if ((i9 & 19) == 18 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(608655082, i9, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous> (DigestivePrivacyScreen.kt:71)");
                    }
                    Modifier modifierM684padding3ABfNKs = PaddingKt.m684padding3ABfNKs(ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null), Dp.m6666constructorimpl(16));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM564spacedBy0680j_4 = Arrangement.INSTANCE.m564spacedBy0680j_4(Dp.m6666constructorimpl(16));
                    DigestivePrivacyViewModel digestivePrivacyViewModel5 = digestivePrivacyViewModel3;
                    final State<DigestivePrivacyUiState> state = stateCollectAsStateWithLifecycle;
                    ComposerKt.sourceInformationMarkerStart(composer3, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM564spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM684padding3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int i10 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function0 = constructor;
                        composer3.createNode(function0);
                    } else {
                        function0 = constructor;
                        composer3.useNode();
                    }
                    Composer composerM3677constructorimpl = Updater.m3677constructorimpl(composer3);
                    Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = (i10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i12 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1647294440, "C81@3628L11,81@3586L71,80@3542L724,94@4354L844,94@4313L885,159@8169L15,162@8308L331,158@8135L504,170@8652L30:DigestivePrivacyScreen.kt#f9gjzf");
                    CardKt.Card(null, null, CardDefaults.INSTANCE.m1853cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimaryContainer(), 0L, 0L, 0L, composer3, CardDefaults.$stable << 12, 14), null, null, ComposableSingletons$DigestivePrivacyScreenKt.INSTANCE.m7215getLambda3$app_debug(), composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 27);
                    CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2135659115, true, new DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$1(digestivePrivacyViewModel5, state), composer3, 54), composer3, 196614, 30);
                    composer3.startReplaceGroup(1470935502);
                    ComposerKt.sourceInformation(composer3, "115@5378L2729,115@5337L2770");
                    if (DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).getSettings().getShareWithPartner()) {
                        CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(422034375, true, new DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$2(digestivePrivacyViewModel5, state), composer3, 54), composer3, 196614, 30);
                    }
                    composer3.endReplaceGroup();
                    composer3.startReplaceGroup(1471025062);
                    ComposerKt.sourceInformation(composer3, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
                    boolean zChangedInstance = composer3.changedInstance(digestivePrivacyViewModel5);
                    Object objRememberedValue4 = composer3.rememberedValue();
                    if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        obj = (KFunction) new DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$3$1(digestivePrivacyViewModel5);
                        composer3.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue4;
                    }
                    composer3.endReplaceGroup();
                    ButtonKt.Button((Function0) ((KFunction) obj), SizeKt.m715height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6666constructorimpl(52)), !DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).isSaving(), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-708842300, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$DigestivePrivacyScreen$5$1$4
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer4, Integer num) {
                            invoke(rowScope, composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope Button, Composer composer4, int i13) {
                            Intrinsics.checkNotNullParameter(Button, "$this$Button");
                            ComposerKt.sourceInformation(composer4, "C:DigestivePrivacyScreen.kt#f9gjzf");
                            if ((i13 & 17) == 16 && composer4.getSkipping()) {
                                composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-708842300, i13, -1, "com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreen.<anonymous>.<anonymous>.<anonymous> (DigestivePrivacyScreen.kt:163)");
                            }
                            if (DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$0(state).isSaving()) {
                                composer4.startReplaceGroup(-1544262279);
                                ComposerKt.sourceInformation(composer4, "163@8346L67");
                                ProgressIndicatorKt.m2391CircularProgressIndicatorLxG7B9w(SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(20)), 0L, Dp.m6666constructorimpl(2), 0L, 0, composer4, 390, 26);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-627398290);
                                ComposerKt.sourceInformation(composer4, "165@8457L51,166@8529L28,167@8578L29");
                                IconKt.m2174Iconww6aTOc(SaveKt.getSave(Icons.Filled.INSTANCE), (String) null, SizeKt.m729size3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(18)), 0L, composer4, 432, 8);
                                SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(8)), composer4, 6);
                                TextKt.m2717Text4IGK_g("Guardar configuración", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 6, 0, 131070);
                                composer4.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer3, 54), composer3, 805306416, 504);
                    SpacerKt.Spacer(SizeKt.m715height3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composer3, 6);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, 805309488, 501);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            digestivePrivacyViewModel2 = digestivePrivacyViewModel4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DigestivePrivacyScreenKt.DigestivePrivacyScreen$lambda$4(onNavigateBack, digestivePrivacyViewModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DigestivePrivacyUiState DigestivePrivacyScreen$lambda$0(State<DigestivePrivacyUiState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DigestivePrivacyScreen$lambda$4(Function0 function0, DigestivePrivacyViewModel digestivePrivacyViewModel, int i, int i2, Composer composer, int i3) {
        DigestivePrivacyScreen(function0, digestivePrivacyViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PartnerPicker(final String str, final List<User> list, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        Object objMutableStateOf$default;
        String name;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(2134905783);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PartnerPicker)P(1,2)182@8918L34,188@9210L24,189@9241L902,186@9130L1013:DigestivePrivacyScreen.kt#f9gjzf");
        int i2 = i;
        if ((i & 6) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2134905783, i3, -1, "com.foodrankchallenge.ui.screens.digestive.PartnerPicker (DigestivePrivacyScreen.kt:181)");
            }
            composerStartRestartGroup.startReplaceGroup(1418047135);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Object obj2 = null;
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = objRememberedValue;
            }
            final MutableState mutableState = (MutableState) objMutableStateOf$default;
            composerStartRestartGroup.endReplaceGroup();
            for (Object obj3 : list) {
                if (Intrinsics.areEqual(((User) obj3).getId(), str)) {
                    obj2 = obj3;
                    break;
                }
            }
            User user = (User) obj2;
            if (user == null || (name = user.getName()) == null) {
                name = str.length() > 0 ? str : "Selecciona compañero/a";
            }
            String str2 = name;
            boolean zPartnerPicker$lambda$6 = PartnerPicker$lambda$6(mutableState);
            composerStartRestartGroup.startReplaceGroup(1418056469);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):DigestivePrivacyScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                obj = new Function1() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return DigestivePrivacyScreenKt.PartnerPicker$lambda$10$lambda$9(mutableState, ((Boolean) obj4).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue2;
            }
            composerStartRestartGroup.endReplaceGroup();
            ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(zPartnerPicker$lambda$6, (Function1) obj, null, ComposableLambdaKt.rememberComposableLambda(65633121, true, new AnonymousClass2(list, str2, mutableState, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return DigestivePrivacyScreenKt.PartnerPicker$lambda$11(str, list, function1, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartnerPicker$lambda$10$lambda$9(MutableState mutableState, boolean z) {
        PartnerPicker$lambda$7(mutableState, !PartnerPicker$lambda$6(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartnerPicker$lambda$11(String str, List list, Function1 function1, int i, Composer composer, int i2) {
        PartnerPicker(str, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PartnerPicker$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PartnerPicker$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:114:0x0354  */
    /* JADX WARN: Code duplicated, block: B:115:0x0359  */
    /* JADX WARN: Code duplicated, block: B:120:0x037b  */
    /* JADX WARN: Code duplicated, block: B:123:0x046d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0299  */
    public static final void PrivacyToggleRow(final String str, final String str2, final boolean z, boolean z2, boolean z3, final Function1<? super Boolean, Unit> function1, Composer composer, final int i, final int i2) {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        MeasurePolicy measurePolicy;
        Arrangement.HorizontalOrVertical horizontalOrVertical;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer composerM3677constructorimpl;
        FontWeight.Companion companion;
        FontWeight normal;
        long onSurface;
        Composer composerStartRestartGroup = composer.startRestartGroup(-383268756);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PrivacyToggleRow)P(2,1,4!1,5)220@10355L802:DigestivePrivacyScreen.kt#f9gjzf");
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 |= 6;
        } else if ((i & 6) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 4 : 2;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            z4 = z2;
        } else if ((i & 3072) == 0) {
            z4 = z2;
            i3 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 |= 24576;
            z5 = z3;
        } else if ((i & 24576) == 0) {
            z5 = z3;
            i3 |= composerStartRestartGroup.changed(z5) ? 16384 : 8192;
        } else {
            z5 = z3;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        int i6 = i3;
        if ((74899 & i6) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z6 = z4;
            z7 = z5;
        } else {
            z6 = i4 != 0 ? false : z4;
            z7 = i5 != 0 ? false : z5;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-383268756, i6, -1, "com.foodrankchallenge.ui.screens.digestive.PrivacyToggleRow (DigestivePrivacyScreen.kt:219)");
            }
            Modifier modifierM686paddingVpY3zN4$default = PaddingKt.m686paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6666constructorimpl(6), 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM686paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3677constructorimpl2 = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl2, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3677constructorimpl2.getInserting()) {
                measurePolicy = measurePolicyRowMeasurePolicy;
                horizontalOrVertical = spaceBetween;
            } else {
                measurePolicy = measurePolicyRowMeasurePolicy;
                horizontalOrVertical = spaceBetween;
                if (!Intrinsics.areEqual(composerM3677constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                }
                Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                int i9 = ((438 >> 6) & 112) | 6;
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1738017092, "C225@10558L495,234@11062L29,235@11100L51:DigestivePrivacyScreen.kt#f9gjzf");
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    function0 = constructor;
                    composerStartRestartGroup.createNode(function0);
                } else {
                    function0 = constructor;
                    composerStartRestartGroup.useNode();
                }
                composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
                Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3677constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3677constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                }
                Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i12 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2144141182, "C228@10678L10,226@10611L306,232@10970L10,232@11014L11,232@10930L113:DigestivePrivacyScreen.kt#f9gjzf");
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium();
                companion = FontWeight.INSTANCE;
                if (z6) {
                    normal = companion.getBold();
                } else {
                    normal = companion.getNormal();
                }
                FontWeight fontWeight = normal;
                if (z7 || !z) {
                    composerStartRestartGroup.startReplaceGroup(623363806);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "230@10882L11");
                    onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
                } else {
                    composerStartRestartGroup.startReplaceGroup(623362618);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "230@10845L11");
                    onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getError();
                }
                composerStartRestartGroup.endReplaceGroup();
                TextKt.m2717Text4IGK_g(str, (Modifier) null, onSurface, 0L, (FontStyle) null, fontWeight, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, composerStartRestartGroup, i6 & 14, 0, 65498);
                TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, (i6 >> 3) & 14, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composerStartRestartGroup, 6);
                SwitchKt.Switch(z, function1, null, null, false, null, null, composerStartRestartGroup, ((i6 >> 6) & 14) | ((i6 >> 12) & 112), 124);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composerM3677constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3677constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash);
            Updater.m3684setimpl(composerM3677constructorimpl2, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = (i7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int i14 = ((438 >> 6) & 112) | 6;
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1738017092, "C225@10558L495,234@11062L29,235@11100L51:DigestivePrivacyScreen.kt#f9gjzf");
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i15 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                function0 = constructor;
                composerStartRestartGroup.createNode(function0);
            } else {
                function0 = constructor;
                composerStartRestartGroup.useNode();
            }
            composerM3677constructorimpl = Updater.m3677constructorimpl(composerStartRestartGroup);
            Updater.m3684setimpl(composerM3677constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3684setimpl(composerM3677constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3677constructorimpl.getInserting()) {
            }
            composerM3677constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3677constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash3);
            Updater.m3684setimpl(composerM3677constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = (i15 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i17 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2144141182, "C228@10678L10,226@10611L306,232@10970L10,232@11014L11,232@10930L113:DigestivePrivacyScreen.kt#f9gjzf");
            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodyMedium();
            companion = FontWeight.INSTANCE;
            if (z6) {
                normal = companion.getBold();
            } else {
                normal = companion.getNormal();
            }
            FontWeight fontWeight2 = normal;
            if (z7) {
                composerStartRestartGroup.startReplaceGroup(623363806);
                ComposerKt.sourceInformation(composerStartRestartGroup, "230@10882L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
            } else {
                composerStartRestartGroup.startReplaceGroup(623363806);
                ComposerKt.sourceInformation(composerStartRestartGroup, "230@10882L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurface();
            }
            composerStartRestartGroup.endReplaceGroup();
            TextKt.m2717Text4IGK_g(str, (Modifier) null, onSurface, 0L, (FontStyle) null, fontWeight2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium2, composerStartRestartGroup, i6 & 14, 0, 65498);
            TextKt.m2717Text4IGK_g(str2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, MaterialTheme.$stable).getBodySmall(), composerStartRestartGroup, (i6 >> 3) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m734width3ABfNKs(Modifier.INSTANCE, Dp.m6666constructorimpl(16)), composerStartRestartGroup, 6);
            SwitchKt.Switch(z, function1, null, null, false, null, null, composerStartRestartGroup, ((i6 >> 6) & 14) | ((i6 >> 12) & 112), 124);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z8 = z6;
            final boolean z9 = z7;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.foodrankchallenge.ui.screens.digestive.DigestivePrivacyScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DigestivePrivacyScreenKt.PrivacyToggleRow$lambda$14(str, str2, z, z8, z9, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyToggleRow$lambda$14(String str, String str2, boolean z, boolean z2, boolean z3, Function1 function1, int i, int i2, Composer composer, int i3) {
        PrivacyToggleRow(str, str2, z, z2, z3, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
