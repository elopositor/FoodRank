package com.foodrankchallenge.di;

import com.foodrankchallenge.data.repository.AiEvaluationRepositoryImpl;
import com.foodrankchallenge.data.repository.DigestiveRepositoryImpl;
import com.foodrankchallenge.data.repository.EvaluationRepositoryImpl;
import com.foodrankchallenge.data.repository.MealRepositoryImpl;
import com.foodrankchallenge.data.repository.ParameterRepositoryImpl;
import com.foodrankchallenge.data.repository.SkinRepositoryImpl;
import com.foodrankchallenge.data.repository.UserParameterRepositoryImpl;
import com.foodrankchallenge.data.repository.UserRepositoryImpl;
import com.foodrankchallenge.data.repository.WellnessRepositoryImpl;
import com.foodrankchallenge.domain.repository.AiEvaluationRepository;
import com.foodrankchallenge.domain.repository.DigestiveRepository;
import com.foodrankchallenge.domain.repository.EvaluationRepository;
import com.foodrankchallenge.domain.repository.MealRepository;
import com.foodrankchallenge.domain.repository.ParameterRepository;
import com.foodrankchallenge.domain.repository.SkinRepository;
import com.foodrankchallenge.domain.repository.UserParameterRepository;
import com.foodrankchallenge.domain.repository.UserRepository;
import com.foodrankchallenge.domain.repository.WellnessRepository;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: RepositoryModule.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0010H'J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u001cH'J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u001fH'¨\u0006 "}, d2 = {"Lcom/foodrankchallenge/di/RepositoryModule;", "", "<init>", "()V", "bindUserRepository", "Lcom/foodrankchallenge/domain/repository/UserRepository;", "impl", "Lcom/foodrankchallenge/data/repository/UserRepositoryImpl;", "bindMealRepository", "Lcom/foodrankchallenge/domain/repository/MealRepository;", "Lcom/foodrankchallenge/data/repository/MealRepositoryImpl;", "bindEvaluationRepository", "Lcom/foodrankchallenge/domain/repository/EvaluationRepository;", "Lcom/foodrankchallenge/data/repository/EvaluationRepositoryImpl;", "bindParameterRepository", "Lcom/foodrankchallenge/domain/repository/ParameterRepository;", "Lcom/foodrankchallenge/data/repository/ParameterRepositoryImpl;", "bindWellnessRepository", "Lcom/foodrankchallenge/domain/repository/WellnessRepository;", "Lcom/foodrankchallenge/data/repository/WellnessRepositoryImpl;", "bindAiEvaluationRepository", "Lcom/foodrankchallenge/domain/repository/AiEvaluationRepository;", "Lcom/foodrankchallenge/data/repository/AiEvaluationRepositoryImpl;", "bindSkinRepository", "Lcom/foodrankchallenge/domain/repository/SkinRepository;", "Lcom/foodrankchallenge/data/repository/SkinRepositoryImpl;", "bindUserParameterRepository", "Lcom/foodrankchallenge/domain/repository/UserParameterRepository;", "Lcom/foodrankchallenge/data/repository/UserParameterRepositoryImpl;", "bindDigestiveRepository", "Lcom/foodrankchallenge/domain/repository/DigestiveRepository;", "Lcom/foodrankchallenge/data/repository/DigestiveRepositoryImpl;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RepositoryModule {
    public static final int $stable = 0;

    @Singleton
    @Binds
    public abstract AiEvaluationRepository bindAiEvaluationRepository(AiEvaluationRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract DigestiveRepository bindDigestiveRepository(DigestiveRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract EvaluationRepository bindEvaluationRepository(EvaluationRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract MealRepository bindMealRepository(MealRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract ParameterRepository bindParameterRepository(ParameterRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract SkinRepository bindSkinRepository(SkinRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract UserParameterRepository bindUserParameterRepository(UserParameterRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract UserRepository bindUserRepository(UserRepositoryImpl impl);

    @Singleton
    @Binds
    public abstract WellnessRepository bindWellnessRepository(WellnessRepositoryImpl impl);
}
