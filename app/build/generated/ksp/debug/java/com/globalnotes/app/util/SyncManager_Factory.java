package com.globalnotes.app.util;

import com.globalnotes.app.data.local.dao.NoteDao;
import com.globalnotes.app.domain.repository.NoteRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.SupabaseClient;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SyncManager_Factory implements Factory<SyncManager> {
  private final Provider<NoteDao> noteDaoProvider;

  private final Provider<NoteRepository> noteRepositoryProvider;

  private final Provider<SupabaseClient> supabaseProvider;

  private final Provider<ConnectivityObserver> connectivityObserverProvider;

  public SyncManager_Factory(Provider<NoteDao> noteDaoProvider,
      Provider<NoteRepository> noteRepositoryProvider, Provider<SupabaseClient> supabaseProvider,
      Provider<ConnectivityObserver> connectivityObserverProvider) {
    this.noteDaoProvider = noteDaoProvider;
    this.noteRepositoryProvider = noteRepositoryProvider;
    this.supabaseProvider = supabaseProvider;
    this.connectivityObserverProvider = connectivityObserverProvider;
  }

  @Override
  public SyncManager get() {
    return newInstance(noteDaoProvider.get(), noteRepositoryProvider.get(), supabaseProvider.get(), connectivityObserverProvider.get());
  }

  public static SyncManager_Factory create(Provider<NoteDao> noteDaoProvider,
      Provider<NoteRepository> noteRepositoryProvider, Provider<SupabaseClient> supabaseProvider,
      Provider<ConnectivityObserver> connectivityObserverProvider) {
    return new SyncManager_Factory(noteDaoProvider, noteRepositoryProvider, supabaseProvider, connectivityObserverProvider);
  }

  public static SyncManager newInstance(NoteDao noteDao, NoteRepository noteRepository,
      SupabaseClient supabase, ConnectivityObserver connectivityObserver) {
    return new SyncManager(noteDao, noteRepository, supabase, connectivityObserver);
  }
}
