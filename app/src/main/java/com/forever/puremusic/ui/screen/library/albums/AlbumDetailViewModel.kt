package com.forever.puremusic.ui.screen.library.albums

import androidx.lifecycle.*
import com.forever.puremusic.core.model.task.Result
import com.forever.puremusic.data.local.repository.Repository
import com.forever.puremusic.data.model.Album
import com.forever.puremusic.data.remote.lastfm.model.LastFmAlbum
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlbumDetailViewModel(private val repository: Repository, private val albumId: Long) : ViewModel() {

    private val _albumDetail = MutableLiveData<Album>()

    fun getAlbumDetail(): LiveData<Album> = _albumDetail

    fun getAlbum() = getAlbumDetail().value ?: Album.Companion.empty

    fun loadAlbumDetail() = viewModelScope.launch(Dispatchers.IO) {
        _albumDetail.postValue(repository.albumById(albumId))
    }

    fun getSimilarAlbums(album: Album): LiveData<List<Album>> = liveData(Dispatchers.IO) {
        repository.similarAlbums(album).let {
            if (it.isNotEmpty()) emit(it)
        }
    }

    fun getAlbumWiki(album: Album, lang: String?): LiveData<Result<LastFmAlbum>> =
        liveData(Dispatchers.IO) {
            emit(Result.Loading)
            emit(repository.albumInfo(album.albumArtistName ?: album.artistName, album.name, lang))
        }
}