package com.thoth.app.data.local.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.thoth.app.data.local.db.entity.IndicadoresEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class IndicadoresDao_Impl implements IndicadoresDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<IndicadoresEntity> __insertionAdapterOfIndicadoresEntity;

  public IndicadoresDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfIndicadoresEntity = new EntityInsertionAdapter<IndicadoresEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `indicadores_cache` (`id`,`selic`,`cdi`,`dolar`,`euro`,`cachedAt`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final IndicadoresEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getSelic());
        statement.bindDouble(3, entity.getCdi());
        statement.bindDouble(4, entity.getDolar());
        statement.bindDouble(5, entity.getEuro());
        statement.bindLong(6, entity.getCachedAt());
      }
    };
  }

  @Override
  public Object insert(final IndicadoresEntity entity,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfIndicadoresEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object get(final Continuation<? super IndicadoresEntity> $completion) {
    final String _sql = "SELECT * FROM indicadores_cache WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<IndicadoresEntity>() {
      @Override
      @Nullable
      public IndicadoresEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSelic = CursorUtil.getColumnIndexOrThrow(_cursor, "selic");
          final int _cursorIndexOfCdi = CursorUtil.getColumnIndexOrThrow(_cursor, "cdi");
          final int _cursorIndexOfDolar = CursorUtil.getColumnIndexOrThrow(_cursor, "dolar");
          final int _cursorIndexOfEuro = CursorUtil.getColumnIndexOrThrow(_cursor, "euro");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final IndicadoresEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final double _tmpSelic;
            _tmpSelic = _cursor.getDouble(_cursorIndexOfSelic);
            final double _tmpCdi;
            _tmpCdi = _cursor.getDouble(_cursorIndexOfCdi);
            final double _tmpDolar;
            _tmpDolar = _cursor.getDouble(_cursorIndexOfDolar);
            final double _tmpEuro;
            _tmpEuro = _cursor.getDouble(_cursorIndexOfEuro);
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _result = new IndicadoresEntity(_tmpId,_tmpSelic,_tmpCdi,_tmpDolar,_tmpEuro,_tmpCachedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
