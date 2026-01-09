import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.game.ktor_koin.data.model.User
import com.game.ktor_koin.data.repository.UserRepository

class UserPagingSource(
    private val repository: UserRepository
) : PagingSource<Int, User>() {

    override suspend fun load(
        params: LoadParams<Int>
    ): LoadResult<Int, User> {
        return try {
            val page = params.key ?: 0
            val pageSize = params.loadSize

            val users = repository.fetchUsers()

            val fromIndex = page * pageSize
            val toIndex = minOf(fromIndex + pageSize, users.size)

            if (fromIndex >= users.size) {
                return LoadResult.Page(
                    data = emptyList(),
                    prevKey = null,
                    nextKey = null
                )
            }

            LoadResult.Page(
                data = users.subList(fromIndex, toIndex),
                prevKey = if (page == 0) null else page - 1,
                nextKey = if (toIndex < users.size) page + 1 else null
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, User>
    ): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }
}
