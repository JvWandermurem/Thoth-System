package com.thoth.app.data.local.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.thoth.app.data.local.db.entity.TransacaoEntity;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TransacaoDao_Impl implements TransacaoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TransacaoEntity> __insertionAdapterOfTransacaoEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateFotoPath;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public TransacaoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTransacaoEntity = new EntityInsertionAdapter<TransacaoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `transacoes_cache` (`id`,`usuarioId`,`bancoId`,`bancoNome`,`categoriaId`,`categoriaNome`,`valor`,`tipo`,`isInvestimento`,`data`,`textoOriginal`,`fotoPath`,`cachedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TransacaoEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUsuarioId());
        statement.bindLong(3, entity.getBancoId());
        statement.bindString(4, entity.getBancoNome());
        statement.bindLong(5, entity.getCategoriaId());
        statement.bindString(6, entity.getCategoriaNome());
        statement.bindDouble(7, entity.getValor());
        statement.bindString(8, entity.getTipo());
        final int _tmp = entity.isInvestimento() ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindString(10, entity.getData());
        statement.bindString(11, entity.getTextoOriginal());
        if (entity.getFotoPath() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getFotoPath());
        }
        statement.bindLong(13, entity.getCachedAt());
      }
    };
    this.__preparedStmtOfUpdateFotoPath = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE transacoes_cache SET fotoPath = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM transacoes_cache WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM transacoes_cache";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final TransacaoEntity transacao,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTransacaoEntity.insert(transacao);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<TransacaoEntity> transacoes,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTransacaoEntity.insert(transacoes);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateFotoPath(final int id, final String path,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateFotoPath.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, path);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateFotoPath.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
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
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getAll(final Continuation<? super List<TransacaoEntity>> $completion) {
    final String _sql = "SELECT * FROM transacoes_cache ORDER BY data DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TransacaoEntity>>() {
      @Override
      @NonNull
      public List<TransacaoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUsuarioId = CursorUtil.getColumnIndexOrThrow(_cursor, "usuarioId");
          final int _cursorIndexOfBancoId = CursorUtil.getColumnIndexOrThrow(_cursor, "bancoId");
          final int _cursorIndexOfBancoNome = CursorUtil.getColumnIndexOrThrow(_cursor, "bancoNome");
          final int _cursorIndexOfCategoriaId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoriaId");
          final int _cursorIndexOfCategoriaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "categoriaNome");
          final int _cursorIndexOfValor = CursorUtil.getColumnIndexOrThrow(_cursor, "valor");
          final int _cursorIndexOfTipo = CursorUtil.getColumnIndexOrThrow(_cursor, "tipo");
          final int _cursorIndexOfIsInvestimento = CursorUtil.getColumnIndexOrThrow(_cursor, "isInvestimento");
          final int _cursorIndexOfData = CursorUtil.getColumnIndexOrThrow(_cursor, "data");
          final int _cursorIndexOfTextoOriginal = CursorUtil.getColumnIndexOrThrow(_cursor, "textoOriginal");
          final int _cursorIndexOfFotoPath = CursorUtil.getColumnIndexOrThrow(_cursor, "fotoPath");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final List<TransacaoEntity> _result = new ArrayList<TransacaoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TransacaoEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpUsuarioId;
            _tmpUsuarioId = _cursor.getInt(_cursorIndexOfUsuarioId);
            final int _tmpBancoId;
            _tmpBancoId = _cursor.getInt(_cursorIndexOfBancoId);
            final String _tmpBancoNome;
            _tmpBancoNome = _cursor.getString(_cursorIndexOfBancoNome);
            final int _tmpCategoriaId;
            _tmpCategoriaId = _cursor.getInt(_cursorIndexOfCategoriaId);
            final String _tmpCategoriaNome;
            _tmpCategoriaNome = _cursor.getString(_cursorIndexOfCategoriaNome);
            final double _tmpValor;
            _tmpValor = _cursor.getDouble(_cursorIndexOfValor);
            final String _tmpTipo;
            _tmpTipo = _cursor.getString(_cursorIndexOfTipo);
            final boolean _tmpIsInvestimento;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsInvestimento);
            _tmpIsInvestimento = _tmp != 0;
            final String _tmpData;
            _tmpData = _cursor.getString(_cursorIndexOfData);
            final String _tmpTextoOriginal;
            _tmpTextoOriginal = _cursor.getString(_cursorIndexOfTextoOriginal);
            final String _tmpFotoPath;
            if (_cursor.isNull(_cursorIndexOfFotoPath)) {
              _tmpFotoPath = null;
            } else {
              _tmpFotoPath = _cursor.getString(_cursorIndexOfFotoPath);
            }
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _item = new TransacaoEntity(_tmpId,_tmpUsuarioId,_tmpBancoId,_tmpBancoNome,_tmpCategoriaId,_tmpCategoriaNome,_tmpValor,_tmpTipo,_tmpIsInvestimento,_tmpData,_tmpTextoOriginal,_tmpFotoPath,_tmpCachedAt);
            _result.add(_item);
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
