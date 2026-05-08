package com.example.kashtakala.data.local;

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
import com.example.kashtakala.data.local.dao.DesignDao;
import com.example.kashtakala.data.local.dao.DesignDao_Impl;
import com.example.kashtakala.data.local.dao.EstimationDao;
import com.example.kashtakala.data.local.dao.EstimationDao_Impl;
import com.example.kashtakala.data.local.dao.PortfolioDao;
import com.example.kashtakala.data.local.dao.PortfolioDao_Impl;
import com.example.kashtakala.data.local.dao.QuoteDao;
import com.example.kashtakala.data.local.dao.QuoteDao_Impl;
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
public final class KashtaKalaDatabase_Impl extends KashtaKalaDatabase {
  private volatile DesignDao _designDao;

  private volatile EstimationDao _estimationDao;

  private volatile QuoteDao _quoteDao;

  private volatile PortfolioDao _portfolioDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `designs` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `category` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `styleTag` TEXT, `isFavorite` INTEGER NOT NULL, `viewCount` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `estimations` (`id` TEXT NOT NULL, `furnitureType` TEXT NOT NULL, `length` REAL NOT NULL, `width` REAL NOT NULL, `height` REAL NOT NULL, `unit` TEXT NOT NULL, `woodType` TEXT NOT NULL, `surfaceArea` REAL NOT NULL, `volume` REAL NOT NULL, `wastageBuffer` REAL NOT NULL, `totalWood` REAL NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `quotes` (`id` TEXT NOT NULL, `estimationId` TEXT, `furnitureType` TEXT NOT NULL, `materialCost` REAL NOT NULL, `laborRate` REAL NOT NULL, `laborDays` INTEGER NOT NULL, `profitMargin` REAL NOT NULL, `totalCost` REAL NOT NULL, `status` TEXT NOT NULL, `carpenterName` TEXT NOT NULL, `shopName` TEXT NOT NULL, `phoneNumber` TEXT NOT NULL, `narrative` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `version` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `portfolio` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `beforePhotoPath` TEXT, `afterPhotoPath` TEXT NOT NULL, `materialUsed` TEXT NOT NULL, `completionDays` INTEGER NOT NULL, `costRange` TEXT NOT NULL, `caption` TEXT NOT NULL, `testimonial` TEXT, `viewCount` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e9c6be44411ed92df493a47700fba439')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `designs`");
        db.execSQL("DROP TABLE IF EXISTS `estimations`");
        db.execSQL("DROP TABLE IF EXISTS `quotes`");
        db.execSQL("DROP TABLE IF EXISTS `portfolio`");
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
        final HashMap<String, TableInfo.Column> _columnsDesigns = new HashMap<String, TableInfo.Column>(7);
        _columnsDesigns.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDesigns.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDesigns.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDesigns.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDesigns.put("styleTag", new TableInfo.Column("styleTag", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDesigns.put("isFavorite", new TableInfo.Column("isFavorite", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDesigns.put("viewCount", new TableInfo.Column("viewCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDesigns = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDesigns = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDesigns = new TableInfo("designs", _columnsDesigns, _foreignKeysDesigns, _indicesDesigns);
        final TableInfo _existingDesigns = TableInfo.read(db, "designs");
        if (!_infoDesigns.equals(_existingDesigns)) {
          return new RoomOpenHelper.ValidationResult(false, "designs(com.example.kashtakala.data.local.entity.DesignItem).\n"
                  + " Expected:\n" + _infoDesigns + "\n"
                  + " Found:\n" + _existingDesigns);
        }
        final HashMap<String, TableInfo.Column> _columnsEstimations = new HashMap<String, TableInfo.Column>(12);
        _columnsEstimations.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("furnitureType", new TableInfo.Column("furnitureType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("length", new TableInfo.Column("length", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("width", new TableInfo.Column("width", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("height", new TableInfo.Column("height", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("unit", new TableInfo.Column("unit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("woodType", new TableInfo.Column("woodType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("surfaceArea", new TableInfo.Column("surfaceArea", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("volume", new TableInfo.Column("volume", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("wastageBuffer", new TableInfo.Column("wastageBuffer", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("totalWood", new TableInfo.Column("totalWood", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEstimations.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEstimations = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEstimations = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEstimations = new TableInfo("estimations", _columnsEstimations, _foreignKeysEstimations, _indicesEstimations);
        final TableInfo _existingEstimations = TableInfo.read(db, "estimations");
        if (!_infoEstimations.equals(_existingEstimations)) {
          return new RoomOpenHelper.ValidationResult(false, "estimations(com.example.kashtakala.data.local.entity.EstimationEntity).\n"
                  + " Expected:\n" + _infoEstimations + "\n"
                  + " Found:\n" + _existingEstimations);
        }
        final HashMap<String, TableInfo.Column> _columnsQuotes = new HashMap<String, TableInfo.Column>(15);
        _columnsQuotes.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("estimationId", new TableInfo.Column("estimationId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("furnitureType", new TableInfo.Column("furnitureType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("materialCost", new TableInfo.Column("materialCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("laborRate", new TableInfo.Column("laborRate", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("laborDays", new TableInfo.Column("laborDays", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("profitMargin", new TableInfo.Column("profitMargin", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("totalCost", new TableInfo.Column("totalCost", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("carpenterName", new TableInfo.Column("carpenterName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("shopName", new TableInfo.Column("shopName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("narrative", new TableInfo.Column("narrative", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuotes.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQuotes = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQuotes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQuotes = new TableInfo("quotes", _columnsQuotes, _foreignKeysQuotes, _indicesQuotes);
        final TableInfo _existingQuotes = TableInfo.read(db, "quotes");
        if (!_infoQuotes.equals(_existingQuotes)) {
          return new RoomOpenHelper.ValidationResult(false, "quotes(com.example.kashtakala.data.local.entity.QuoteEntity).\n"
                  + " Expected:\n" + _infoQuotes + "\n"
                  + " Found:\n" + _existingQuotes);
        }
        final HashMap<String, TableInfo.Column> _columnsPortfolio = new HashMap<String, TableInfo.Column>(11);
        _columnsPortfolio.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("beforePhotoPath", new TableInfo.Column("beforePhotoPath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("afterPhotoPath", new TableInfo.Column("afterPhotoPath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("materialUsed", new TableInfo.Column("materialUsed", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("completionDays", new TableInfo.Column("completionDays", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("costRange", new TableInfo.Column("costRange", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("caption", new TableInfo.Column("caption", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("testimonial", new TableInfo.Column("testimonial", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("viewCount", new TableInfo.Column("viewCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPortfolio.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPortfolio = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPortfolio = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPortfolio = new TableInfo("portfolio", _columnsPortfolio, _foreignKeysPortfolio, _indicesPortfolio);
        final TableInfo _existingPortfolio = TableInfo.read(db, "portfolio");
        if (!_infoPortfolio.equals(_existingPortfolio)) {
          return new RoomOpenHelper.ValidationResult(false, "portfolio(com.example.kashtakala.data.local.entity.PortfolioItem).\n"
                  + " Expected:\n" + _infoPortfolio + "\n"
                  + " Found:\n" + _existingPortfolio);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "e9c6be44411ed92df493a47700fba439", "1013b76635d3b34fd91ed73552e13123");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "designs","estimations","quotes","portfolio");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `designs`");
      _db.execSQL("DELETE FROM `estimations`");
      _db.execSQL("DELETE FROM `quotes`");
      _db.execSQL("DELETE FROM `portfolio`");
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
    _typeConvertersMap.put(DesignDao.class, DesignDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(EstimationDao.class, EstimationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(QuoteDao.class, QuoteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PortfolioDao.class, PortfolioDao_Impl.getRequiredConverters());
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
  public DesignDao designDao() {
    if (_designDao != null) {
      return _designDao;
    } else {
      synchronized(this) {
        if(_designDao == null) {
          _designDao = new DesignDao_Impl(this);
        }
        return _designDao;
      }
    }
  }

  @Override
  public EstimationDao estimationDao() {
    if (_estimationDao != null) {
      return _estimationDao;
    } else {
      synchronized(this) {
        if(_estimationDao == null) {
          _estimationDao = new EstimationDao_Impl(this);
        }
        return _estimationDao;
      }
    }
  }

  @Override
  public QuoteDao quoteDao() {
    if (_quoteDao != null) {
      return _quoteDao;
    } else {
      synchronized(this) {
        if(_quoteDao == null) {
          _quoteDao = new QuoteDao_Impl(this);
        }
        return _quoteDao;
      }
    }
  }

  @Override
  public PortfolioDao portfolioDao() {
    if (_portfolioDao != null) {
      return _portfolioDao;
    } else {
      synchronized(this) {
        if(_portfolioDao == null) {
          _portfolioDao = new PortfolioDao_Impl(this);
        }
        return _portfolioDao;
      }
    }
  }
}
