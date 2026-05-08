package com.example.kashtakala.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.kashtakala.data.local.entity.QuoteEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class QuoteDao_Impl implements QuoteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<QuoteEntity> __insertionAdapterOfQuoteEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;

  public QuoteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQuoteEntity = new EntityInsertionAdapter<QuoteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `quotes` (`id`,`estimationId`,`furnitureType`,`materialCost`,`laborRate`,`laborDays`,`profitMargin`,`totalCost`,`status`,`carpenterName`,`shopName`,`phoneNumber`,`narrative`,`createdAt`,`version`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final QuoteEntity entity) {
        statement.bindString(1, entity.getId());
        if (entity.getEstimationId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getEstimationId());
        }
        statement.bindString(3, entity.getFurnitureType());
        statement.bindDouble(4, entity.getMaterialCost());
        statement.bindDouble(5, entity.getLaborRate());
        statement.bindLong(6, entity.getLaborDays());
        statement.bindDouble(7, entity.getProfitMargin());
        statement.bindDouble(8, entity.getTotalCost());
        statement.bindString(9, entity.getStatus());
        statement.bindString(10, entity.getCarpenterName());
        statement.bindString(11, entity.getShopName());
        statement.bindString(12, entity.getPhoneNumber());
        statement.bindString(13, entity.getNarrative());
        statement.bindLong(14, entity.getCreatedAt());
        statement.bindLong(15, entity.getVersion());
      }
    };
    this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE quotes SET status = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final QuoteEntity quote, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfQuoteEntity.insert(quote);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateStatus(final String id, final String status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        _stmt.bindString(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<QuoteEntity>> getAll() {
    final String _sql = "SELECT * FROM quotes ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"quotes"}, new Callable<List<QuoteEntity>>() {
      @Override
      @NonNull
      public List<QuoteEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEstimationId = CursorUtil.getColumnIndexOrThrow(_cursor, "estimationId");
          final int _cursorIndexOfFurnitureType = CursorUtil.getColumnIndexOrThrow(_cursor, "furnitureType");
          final int _cursorIndexOfMaterialCost = CursorUtil.getColumnIndexOrThrow(_cursor, "materialCost");
          final int _cursorIndexOfLaborRate = CursorUtil.getColumnIndexOrThrow(_cursor, "laborRate");
          final int _cursorIndexOfLaborDays = CursorUtil.getColumnIndexOrThrow(_cursor, "laborDays");
          final int _cursorIndexOfProfitMargin = CursorUtil.getColumnIndexOrThrow(_cursor, "profitMargin");
          final int _cursorIndexOfTotalCost = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCost");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfCarpenterName = CursorUtil.getColumnIndexOrThrow(_cursor, "carpenterName");
          final int _cursorIndexOfShopName = CursorUtil.getColumnIndexOrThrow(_cursor, "shopName");
          final int _cursorIndexOfPhoneNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "phoneNumber");
          final int _cursorIndexOfNarrative = CursorUtil.getColumnIndexOrThrow(_cursor, "narrative");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "version");
          final List<QuoteEntity> _result = new ArrayList<QuoteEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final QuoteEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpEstimationId;
            if (_cursor.isNull(_cursorIndexOfEstimationId)) {
              _tmpEstimationId = null;
            } else {
              _tmpEstimationId = _cursor.getString(_cursorIndexOfEstimationId);
            }
            final String _tmpFurnitureType;
            _tmpFurnitureType = _cursor.getString(_cursorIndexOfFurnitureType);
            final double _tmpMaterialCost;
            _tmpMaterialCost = _cursor.getDouble(_cursorIndexOfMaterialCost);
            final double _tmpLaborRate;
            _tmpLaborRate = _cursor.getDouble(_cursorIndexOfLaborRate);
            final int _tmpLaborDays;
            _tmpLaborDays = _cursor.getInt(_cursorIndexOfLaborDays);
            final double _tmpProfitMargin;
            _tmpProfitMargin = _cursor.getDouble(_cursorIndexOfProfitMargin);
            final double _tmpTotalCost;
            _tmpTotalCost = _cursor.getDouble(_cursorIndexOfTotalCost);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpCarpenterName;
            _tmpCarpenterName = _cursor.getString(_cursorIndexOfCarpenterName);
            final String _tmpShopName;
            _tmpShopName = _cursor.getString(_cursorIndexOfShopName);
            final String _tmpPhoneNumber;
            _tmpPhoneNumber = _cursor.getString(_cursorIndexOfPhoneNumber);
            final String _tmpNarrative;
            _tmpNarrative = _cursor.getString(_cursorIndexOfNarrative);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final int _tmpVersion;
            _tmpVersion = _cursor.getInt(_cursorIndexOfVersion);
            _item = new QuoteEntity(_tmpId,_tmpEstimationId,_tmpFurnitureType,_tmpMaterialCost,_tmpLaborRate,_tmpLaborDays,_tmpProfitMargin,_tmpTotalCost,_tmpStatus,_tmpCarpenterName,_tmpShopName,_tmpPhoneNumber,_tmpNarrative,_tmpCreatedAt,_tmpVersion);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
