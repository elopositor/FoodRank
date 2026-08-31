package com.foodrankchallenge.di;

import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes11.dex */
public final class FirebaseModule_ProvideFirebaseFirestoreFactory implements Factory<FirebaseFirestore> {

    private static final class InstanceHolder {
        private static final FirebaseModule_ProvideFirebaseFirestoreFactory INSTANCE = new FirebaseModule_ProvideFirebaseFirestoreFactory();

        private InstanceHolder() {
        }
    }

    public static FirebaseModule_ProvideFirebaseFirestoreFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FirebaseFirestore provideFirebaseFirestore() {
        return (FirebaseFirestore) Preconditions.checkNotNullFromProvides(FirebaseModule.INSTANCE.provideFirebaseFirestore());
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FirebaseFirestore get() {
        return provideFirebaseFirestore();
    }
}
