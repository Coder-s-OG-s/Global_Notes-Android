package com.globalnotes.app.data.repository;

import com.globalnotes.app.data.local.dao.FolderDao;
import com.globalnotes.app.data.local.dao.NoteDao;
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
public final class NoteRepositoryImpl_Factory implements Factory<NoteRepositoryImpl> {
  private final Provider<NoteDao> noteDaoProvider;

  private final Provider<FolderDao> folderDaoProvider;

  private final Provider<SupabaseClient> supabaseProvider;

  public NoteRepositoryImpl_Factory(Provider<NoteDao> noteDaoProvider,
      Provider<FolderDao> folderDaoProvider, Provider<SupabaseClient> supabaseProvider) {
    this.noteDaoProvider = noteDaoProvider;
    this.folderDaoProvider = folderDaoProvider;
    this.supabaseProvider = supabaseProvider;
  }

  @Override
  public NoteRepositoryImpl get() {
    return newInstance(noteDaoProvider.get(), folderDaoProvider.get(), supabaseProvider.get());
  }

  public static NoteRepositoryImpl_Factory create(Provider<NoteDao> noteDaoProvider,
      Provider<FolderDao> folderDaoProvider, Provider<SupabaseClient> supabaseProvider) {
    return new NoteRepositoryImpl_Factory(noteDaoProvider, folderDaoProvider, supabaseProvider);
  }

  public static NoteRepositoryImpl newInstance(NoteDao noteDao, FolderDao folderDao,
      SupabaseClient supabase) {
    return new NoteRepositoryImpl(noteDao, folderDao, supabase);
  }
}
