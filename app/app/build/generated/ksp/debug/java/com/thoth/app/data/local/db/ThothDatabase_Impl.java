package com.thoth.app.data.local.db;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.thoth.app.data.local.db.dao.BancoDao;
import com.thoth.app.data.local.db.dao.BancoDao_Impl;
import com.thoth.app.data.local.db.dao.CategoriaDao;
import com.thoth.app.data.local.db.dao.CategoriaDao_Impl;
import com.thoth.app.data.local.db.dao.IndicadoresDao;
import com.thoth.app.data.local.db.dao.IndicadoresDao_Impl;
import com.thoth.app.data.local.db.dao.TransacaoDao;
import com.thoth.app.data.local.db.dao.TransacaoDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ThothDatabase_Impl extends ThothDatabase {
  private volatile TransacaoDao _transacaoDao;

  private volatile IndicadoresDao _indicadoresDao;

  private volatile BancoDao _bancoDao;

  private volatile CategoriaDao _categoriaDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `transacoes_cache` (`id` INTEGER NOT NULL, `usuarioId` INTEGER NOT NULL, `bancoId` INTEGER NOT NULL, `bancoNome` TEXT NOT NULL, `categoriaId` INTEGER NOT NULL, `categoriaNome` TEXT NOT NULL, `valor` REAL NOT NULL, `tipo` TEXT NOT NULL, `isInvestimento` INTEGER NOT NULL, `data` TEXT NOT NULL, `textoOriginal` TEXT NOT NULL, `fotoPath` TEXT, `cachedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `indicadores_cache` (`id` INTEGER NOT NULL, `selic` REAL NOT NULL, `cdi` REAL NOT NULL, `dolar` REAL NOT NULL, `euro` REAL NOT NULL, `cachedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `bancos_cache` (`id` INTEGER NOT NULL, `nome` TEXT NOT NULL, `codigo` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `categorias_cache` (`id` INTEGER NOT NULL, `nome` TEXT NOT NULL, `codigo` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '251ee173deb06e2ba83c10fd1123984f')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `transacoes_cache`");
        db.execSQL("DROP TABLE IF EXISTS `indicadores_cache`");
        db.execSQL("DROP TABLE IF EXISTS `bancos_cache`");
        db.execSQL("DROP TABLE IF EXISTS `categorias_cache`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTransacoesCache = new HashMap<String, TableInfo.Column>(13);
        _columnsTransacoesCache.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("usuarioId", new TableInfo.Column("usuarioId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("bancoId", new TableInfo.Column("bancoId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("bancoNome", new TableInfo.Column("bancoNome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("categoriaId", new TableInfo.Column("categoriaId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("categoriaNome", new TableInfo.Column("categoriaNome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("valor", new TableInfo.Column("valor", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("tipo", new TableInfo.Column("tipo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("isInvestimento", new TableInfo.Column("isInvestimento", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("data", new TableInfo.Column("data", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("textoOriginal", new TableInfo.Column("textoOriginal", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("fotoPath", new TableInfo.Column("fotoPath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransacoesCache.put("cachedAt", new TableInfo.Column("cachedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTransacoesCache = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTransacoesCache = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTransacoesCache = new TableInfo("transacoes_cache", _columnsTransacoesCache, _foreignKeysTransacoesCache, _indicesTransacoesCache);
        final TableInfo _existingTransacoesCache = TableInfo.read(db, "transacoes_cache");
        if (!_infoTransacoesCache.equals(_existingTransacoesCache)) {
          return new RoomOpenHelper.ValidationResult(false, "transacoes_cache(com.thoth.app.data.local.db.entity.TransacaoEntity).\n"
                  + " Expected:\n" + _infoTransacoesCache + "\n"
                  + " Found:\n" + _existingTransacoesCache);
        }
        final HashMap<String, TableInfo.Column> _columnsIndicadoresCache = new HashMap<String, TableInfo.Column>(6);
        _columnsIndicadoresCache.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIndicadoresCache.put("selic", new TableInfo.Column("selic", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIndicadoresCache.put("cdi", new TableInfo.Column("cdi", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIndicadoresCache.put("dolar", new TableInfo.Column("dolar", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIndicadoresCache.put("euro", new TableInfo.Column("euro", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIndicadoresCache.put("cachedAt", new TableInfo.Column("cachedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysIndicadoresCache = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesIndicadoresCache = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoIndicadoresCache = new TableInfo("indicadores_cache", _columnsIndicadoresCache, _foreignKeysIndicadoresCache, _indicesIndicadoresCache);
        final TableInfo _existingIndicadoresCache = TableInfo.read(db, "indicadores_cache");
        if (!_infoIndicadoresCache.equals(_existingIndicadoresCache)) {
          return new RoomOpenHelper.ValidationResult(false, "indicadores_cache(com.thoth.app.data.local.db.entity.IndicadoresEntity).\n"
                  + " Expected:\n" + _infoIndicadoresCache + "\n"
                  + " Found:\n" + _existingIndicadoresCache);
        }
        final HashMap<String, TableInfo.Column> _columnsBancosCache = new HashMap<String, TableInfo.Column>(3);
        _columnsBancosCache.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBancosCache.put("nome", new TableInfo.Column("nome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBancosCache.put("codigo", new TableInfo.Column("codigo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBancosCache = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBancosCache = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBancosCache = new TableInfo("bancos_cache", _columnsBancosCache, _foreignKeysBancosCache, _indicesBancosCache);
        final TableInfo _existingBancosCache = TableInfo.read(db, "bancos_cache");
        if (!_infoBancosCache.equals(_existingBancosCache)) {
          return new RoomOpenHelper.ValidationResult(false, "bancos_cache(com.thoth.app.data.local.db.entity.BancoEntity).\n"
                  + " Expected:\n" + _infoBancosCache + "\n"
                  + " Found:\n" + _existingBancosCache);
        }
        final HashMap<String, TableInfo.Column> _columnsCategoriasCache = new HashMap<String, TableInfo.Column>(3);
        _columnsCategoriasCache.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategoriasCache.put("nome", new TableInfo.Column("nome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategoriasCache.put("codigo", new TableInfo.Column("codigo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCategoriasCache = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCategoriasCache = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCategoriasCache = new TableInfo("categorias_cache", _columnsCategoriasCache, _foreignKeysCategoriasCache, _indicesCategoriasCache);
        final TableInfo _existingCategoriasCache = TableInfo.read(db, "categorias_cache");
        if (!_infoCategoriasCache.equals(_existingCategoriasCache)) {
          return new RoomOpenHelper.ValidationResult(false, "categorias_cache(com.thoth.app.data.local.db.entity.CategoriaEntity).\n"
                  + " Expected:\n" + _infoCategoriasCache + "\n"
                  + " Found:\n" + _existingCategoriasCache);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "251ee173deb06e2ba83c10fd1123984f", "41613ed041c884751196d3a9c22f8c59");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "transacoes_cache","indicadores_cache","bancos_cache","categorias_cache");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `transacoes_cache`");
      _db.execSQL("DELETE FROM `indicadores_cache`");
      _db.execSQL("DELETE FROM `bancos_cache`");
      _db.execSQL("DELETE FROM `categorias_cache`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TransacaoDao.class, TransacaoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(IndicadoresDao.class, IndicadoresDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BancoDao.class, BancoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CategoriaDao.class, CategoriaDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TransacaoDao transacaoDao() {
    if (_transacaoDao != null) {
      return _transacaoDao;
    } else {
      synchronized(this) {
        if(_transacaoDao == null) {
          _transacaoDao = new TransacaoDao_Impl(this);
        }
        return _transacaoDao;
      }
    }
  }

  @Override
  public IndicadoresDao indicadoresDao() {
    if (_indicadoresDao != null) {
      return _indicadoresDao;
    } else {
      synchronized(this) {
        if(_indicadoresDao == null) {
          _indicadoresDao = new IndicadoresDao_Impl(this);
        }
        return _indicadoresDao;
      }
    }
  }

  @Override
  public BancoDao bancoDao() {
    if (_bancoDao != null) {
      return _bancoDao;
    } else {
      synchronized(this) {
        if(_bancoDao == null) {
          _bancoDao = new BancoDao_Impl(this);
        }
        return _bancoDao;
      }
    }
  }

  @Override
  public CategoriaDao categoriaDao() {
    if (_categoriaDao != null) {
      return _categoriaDao;
    } else {
      synchronized(this) {
        if(_categoriaDao == null) {
          _categoriaDao = new CategoriaDao_Impl(this);
        }
        return _categoriaDao;
      }
    }
  }
}
