
package com.example.final_android_lvl1

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.final_android_lvl1.entity.PopularItem
import com.example.final_android_lvl1.entity.PremiersItem
import com.example.final_android_lvl1.entity.Top250Item


class PremiersPagingSource(
    private val year: Int,
    private val month: String,
    private val repository: Repository
) : PagingSource<Int, PremiersItem>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PremiersItem> {
        return try {
            val page = params.key ?: 1
            val response = repository.getPremiers(year, month, page)

            LoadResult.Page(
                data = response.items ?: emptyList(),
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.items.isNullOrEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }


    override fun getRefreshKey(state: PagingState<Int, PremiersItem>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}

class PopularTopPagingSource(
    private val repository: Repository
) : PagingSource<Int, Top250Item>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Top250Item> {
        return try {

            val page = params.key ?: 1
            val response = repository.getPopularTop()
            Log.d("TTTPopularTopPagingSourceCountry", "$page")

            LoadResult.Page(
                data = response.items ?: emptyList(),
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.items.isNullOrEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }


    override fun getRefreshKey(state: PagingState<Int, Top250Item>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}

    class PopularPagingSource(
        private val country: Int,
        private val genre: Int,
        private val repository: Repository
    ) : PagingSource<Int, PopularItem>() {

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PopularItem> {
            return try {

                Log.d("TTTPopularPagingSourceCountry", "$country, $genre")
                val page = params.key ?: 1
                val response = repository.getPopular(country, genre, page)

                LoadResult.Page(
                    data = response.items ?: emptyList(),
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (response.items.isNullOrEmpty()) null else page + 1
                )
            } catch (e: Exception) {
                LoadResult.Error(e)
            }
        }

        override fun getRefreshKey(state: PagingState<Int, PopularItem>): Int? {
            return state.anchorPosition?.let { anchorPosition ->
                state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                    ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
            }
        }
    }

    class Top250PagingSource(
        private val repository: Repository
    ) : PagingSource<Int, Top250Item>() {

        override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Top250Item> {
            return try {


                val page = params.key ?: 1
                val response = repository.getTop250(page)
                Log.d("TTTPopularPagingSourceCountry", "$page")

                LoadResult.Page(
                    data = response.items ?: emptyList(),
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (response.items.isNullOrEmpty()) null else page + 1
                )
            } catch (e: Exception) {
                LoadResult.Error(e)
            }
        }

        override fun getRefreshKey(state: PagingState<Int, Top250Item>): Int? {
            return state.anchorPosition?.let { anchorPosition ->
                state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                    ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
            }
        }
    }

class TvSeriesPagingSource(
    private val repository: Repository
) : PagingSource<Int, PopularItem>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PopularItem> {
        return try {

            val page = params.key ?: 1
            val response = repository.getTvSeries(page)

            LoadResult.Page(
                data = response.items ?: emptyList(),
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (response.items.isNullOrEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, PopularItem>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}



