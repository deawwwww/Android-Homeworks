package com.example.hw1.model

import androidx.annotation.StringRes
import com.example.hw1.R

enum class SortOrder(
    val storageKey: String,
    @param:StringRes val labelRes: Int
) {
    ALPHABETICAL("alphabetical", R.string.sort_alphabetical),
    ID("id", R.string.sort_id),
    DATE_DESC("date_desc", R.string.sort_date_desc);

    companion object {
        fun fromStorageKey(key: String?): SortOrder =
            entries.firstOrNull { it.storageKey == key } ?: ALPHABETICAL
    }
}

data class AnimeItem(
    val id: Int,
    val title: String,
    val releaseDate: String,
    val releaseDateSortKey: Int
)

object SampleAnime {
    val items: List<AnimeItem> = listOf(
        AnimeItem(14, "Аватар короля", "07.04.2017", 20170407),
        AnimeItem(3, "Атака титанов", "07.04.2013", 20130407),
        AnimeItem(19, "Баскетбол Куроко", "07.04.2012", 20120407),
        AnimeItem(7, "Блич", "05.10.2004", 20041005),
        AnimeItem(11, "Великий из бродячих псов", "07.04.2016", 20160407),
        AnimeItem(2, "Восхождение в тени!", "05.10.2022", 20221005),
        AnimeItem(16, "Врата Штейна", "06.04.2011", 20110406),
        AnimeItem(9, "Город, в котором меня нет", "08.01.2016", 20160108),
        AnimeItem(5, "Госпожа Кагуя: в любви как на войне", "12.01.2019", 20190112),
        AnimeItem(18, "Домашняя подружка", "12.01.2019", 20190112),
        AnimeItem(12, "Дороро", "07.01.2019", 20190107),
        AnimeItem(1, "Игра друзей", "06.04.2022", 20220406),
        AnimeItem(20, "Класс убийц", "09.01.2015", 20150109),
        AnimeItem(6, "Код Гиас: Восставший Лелуш", "06.10.2006", 20061006),
        AnimeItem(15, "Мастера Меча Онлайн", "08.07.2012", 20120708),
        AnimeItem(8, "Монолог фармацевта", "22.10.2023", 20231022),
        AnimeItem(13, "Наруто", "15.02.2007", 20070215),
        AnimeItem(4, "Нет игры — нет жизни", "09.04.2014", 20140409),
        AnimeItem(10, "О моём перерождении в слизь", "02.10.2018", 20181002),
        AnimeItem(17, "Обещанный Неверленд", "11.01.2019", 20190111)
    )
}
//
