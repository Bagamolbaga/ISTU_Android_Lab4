package com.example.lab_4.data

/**
 * Данные приложения - места для посещения в Санкт-Петербурге
 */
object SampleData {
    
    val categories = listOf(
        Category(
            id = "cafes",
            name = "Кофейни",
            icon = "coffee",
            description = "Лучшие кофейни города"
        ),
        Category(
            id = "restaurants",
            name = "Рестораны",
            icon = "restaurant",
            description = "Избранные рестораны"
        ),
        Category(
            id = "parks",
            name = "Парки",
            icon = "park",
            description = "Зелёные зоны отдыха"
        ),
        Category(
            id = "museums",
            name = "Музеи",
            icon = "museum",
            description = "Культурные места"
        ),
        Category(
            id = "shopping",
            name = "Торговые центры",
            icon = "shopping_bag",
            description = "Места для шопинга"
        )
    )

    val places = listOf(
        // Кофейни
        Place(
            id = 1,
            name = "Baggins Coffee",
            description = "Одна из крупнейших сетей кофеен в городе, по данным на март 2026 года, более 202 кофеен.",
            address = "Лиговский проспект, 119",
            rating = 4.5f,
            imageUrl = "https://avatars.mds.yandex.net/get-altay/13265642/2a0000019522e9a1aae454472eed23a24f9c/XXL_height",
            categoryId = "cafes"
        ),
        Place(
            id = 2,
            name = "Etlon Coffee",
            description = "Сеть кофе-баров с авторскими напитками и десертами, где можно создать собственный коктейль.",
            address = "Аптекарский проспект, 5",
            rating = 4.7f,
            imageUrl = "https://img.restoclub.ru/uploads/place/0/0/e/5/00e5a73d66cfe56bac0614cdeb5d6d97_w1200_h630--c.jpeg",
            categoryId = "cafes"
        ),
        Place(
            id = 3,
            name = "КофеБон",
            description = "Сеть кафе с кофе, авторскими рецептами и бонусами для постоянных клиентов. ",
            address = "ул. Уточкина, 6",
            rating = 4.6f,
            imageUrl = "https://media-cdn.tripadvisor.com/media/photo-m/1280/22/03/1c/ee/caption.jpg",
            categoryId = "cafes"
        ),
        Place(
            id = 4,
            name = "British Bro",
            description = "Кофейня с завтраком, бургерами, раменом, том-ямом и другими блюдами.",
            address = "Владимирский проспект, 5",
            rating = 4.8f,
            imageUrl = "https://avatars.mds.yandex.net/get-altay/13530753/2a0000019247671f5fcf1a59777fc2a0e619/orig",
            categoryId = "cafes"
        ),

        // Рестораны
        Place(
            id = 5,
            name = "Sea, Signora",
            description = "Один из самых масштабных и современных рыбных ресторанов Санкт-Петербурга. Здесь готовят на стыке итальянской и еврейской кухни.",
            address = "ул. Большая Морская, 30",
            rating = 4.6f,
            imageUrl = "https://avatars.mds.yandex.net/get-vertis-journal/4471904/74944fd4-3de2-4c79-a6b3-2b5d71cd9edd.jpeg/1600x1600",
            categoryId = "restaurants"
        ),
        Place(
            id = 6,
            name = "Блок",
            description = "Заведение называет себя главным мясным рестораном города. В меню — медальоны, шатобриан, филе-миньон, а также более 20 видов стейков.",
            address = "ул. Потемкинская, 4, литера А, «Ленинград Центр»",
            rating = 4.9f,
            imageUrl = "https://img.restoclub.ru/uploads/place/0/1/7/b/017b812e3231a7f3a044d495399145e2_w1230_h820--no-cut.webp?v=3",
            categoryId = "restaurants"
        ),
        Place(
            id = 7,
            name = "Duo Asia",
            description = "Здесь можно попробовать блюда паназиатской кухни по довольно демократичным ценам.",
            address = "ул. Рубинштейна, 20",
            rating = 4.7f,
            imageUrl = "https://scdn.tomesto.ru/img/place/000/023/724/restoran-duo-asia-na-ulitse-rubinshteyna_781bf_full-270296.jpg",
            categoryId = "restaurants"
        ),
        Place(
            id = 8,
            name = "Мансарда",
            description = "В этом ресторане можно насладиться не только кухней, но и видом на Исаакиевский собор. Огромные панорамные окна выходят прямо на собор.",
            address = "ул. Почтамтская, 3–5",
            rating = 4.5f,
            imageUrl = "https://avatars.mds.yandex.net/i?id=89fdb3d91526d19edcff463fbc2d4ae3_l-10844270-images-thumbs&n=13",
            categoryId = "restaurants"
        ),

        // Парки
        Place(
            id = 9,
            name = "Летний сад",
            description = "Старейший сад города с фонтанами, скульптурами и дворцом Петра I.",
            address = "Набережная Кутузова, 8",
            rating = 4.8f,
            imageUrl = "https://irecommend.ru/sites/default/files/imagecache/copyright1/user-images/2174701/HMxAh9AeiFSJTUp4ORydQA.jpg",
            categoryId = "parks"
        ),
        Place(
            id = 10,
            name = "ЦПКиО им. Кирова",
            description = "Большой парк отдыха на Елагином острове с аттракционами и велодорожками.",
            address = "Елагин остров, 4",
            rating = 4.6f,
            imageUrl = "https://resize.tripster.ru/bCdFYJfNlbwNUGmWSnn0xCm1QQE=/fit-in/1220x600/filters:no_upscale()/https://cdn.tripster.ru/photos/7b6d961d-c924-4e57-98e3-c17d73371a45.jpg?width=1200&height=630",
            categoryId = "parks"
        ),
        Place(
            id = 11,
            name = "Новая Голландия",
            description = "Общественное пространство с парком, кафе и культурными событиями.",
            address = "Набережная Адмиралтейского канала, 2",
            rating = 4.7f,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/25/Spb_06-2017_img33_New_Holland.jpg/960px-Spb_06-2017_img33_New_Holland.jpg",
            categoryId = "parks"
        ),
        Place(
            id = 12,
            name = "Таврический сад",
            description = "Тихий сад с прудами рядом с Таврическим дворцом.",
            address = "Потемкинская ул., 2",
            rating = 4.5f,
            imageUrl = "https://avatars.mds.yandex.net/i?id=3ba190def83a3e347cb7669d4886aa56_l-5552450-images-thumbs&n=13",
            categoryId = "parks"
        ),

        // Музеи
        Place(
            id = 13,
            name = "Эрмитаж",
            description = "Один из крупнейших художественных музеев мира с богатейшей коллекцией.",
            address = "Дворцовая набережная, 34",
            rating = 4.9f,
            imageUrl = "https://irecommend.ru/sites/default/files/imagecache/copyright1/user-images/1961505/tzrsMYkrJXLIOZJNuurQ.JPG",
            categoryId = "museums"
        ),
        Place(
            id = 14,
            name = "Русский музей",
            description = "Крупнейший музей русского искусства с коллекцией от икон до авангарда.",
            address = "Инженерная ул., 4",
            rating = 4.7f,
            imageUrl = "https://cdn.tvspb.ru/storage/wp-content/uploads/2023/06/smirnova_1.mxf_snapshot_01.08_2023.06.02_18.19.10.jpg__0_0x0.jpg",
            categoryId = "museums"
        ),
        Place(
            id = 15,
            name = "Кунсткамера",
            description = "Первый российский музей, основанный Петром I, с уникальными экспонатами.",
            address = "Университетская набережная, 3",
            rating = 4.5f,
            imageUrl = "https://avatars.mds.yandex.net/get-altay/1546239/2a0000016de460842d67c43ef7e45a5cf593/orig",
            categoryId = "museums"
        ),
        Place(
            id = 16,
            name = "Гранд Макет",
            description = "Интерактивный музей с крупнейшей в России моделью страны.",
            address = "Цветочная ул., 16",
            rating = 4.8f,
            imageUrl = "https://static.tildacdn.com/tild3465-3866-4139-b666-616435633065/P7270623.jpg",
            categoryId = "museums"
        ),

        // Торговые центры
        Place(
            id = 17,
            name = "Галерея",
            description = "Крупный торговый центр в центре города с множеством магазинов и ресторанов.",
            address = "Лиговский проспект, 30",
            rating = 4.4f,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/5/52/%D0%93%D0%B0%D0%BB%D0%B5%D1%80%D1%8F.jpg",
            categoryId = "shopping"
        ),
        Place(
            id = 18,
            name = "Невский Центр",
            description = "Торговый комплекс на Невском проспекте с бутиками и кинотеатром.",
            address = "Невский проспект, 114",
            rating = 4.3f,
            imageUrl = "https://kuda-spb.ru/uploads/8a65a3dfcc00ebdc6ad86879a71434db.png",
            categoryId = "shopping"
        ),
        Place(
            id = 19,
            name = "Атриум",
            description = "Торговый центр с доступными ценами и удобным расположением.",
            address = "Невский проспект, 60",
            rating = 4.2f,
            imageUrl = "https://avatars.mds.yandex.net/get-altay/13668123/2a00000195eed97c40e661ed99c48c86f447/XL",
            categoryId = "shopping"
        ),
        Place(
            id = 20,
            name = "Стокманн",
            description = "Универмаг премиум-класса с европейским сервисом.",
            address = "Невский проспект, 116",
            rating = 4.5f,
            imageUrl = "https://avatars.mds.yandex.net/get-altay/15045776/2a0000019504de3c2ce180e09d77c198539c/orig",
            categoryId = "shopping"
        )
    )

    val drawerItems = listOf(
        DrawerItem("all", "Все места", "home", true),
        DrawerItem("cafes", "Кофейни", "category/cafes", true),
        DrawerItem("restaurants", "Рестораны", "category/restaurants", true),
        DrawerItem("parks", "Парки", "category/parks", true),
        DrawerItem("museums", "Музеи", "category/museums", true),
        DrawerItem("shopping", "Торговые центры", "category/shopping", true),
        DrawerItem("about", "О приложении", "about", false),
        DrawerItem("settings", "Настройки", "settings", false)
    )

    val bottomNavItems = listOf(
        BottomNavItem("home", "Главная", "home"),
        BottomNavItem("category/cafes", "Избранное", "favorite"),
        BottomNavItem("about", "Инфо", "info")
    )

    fun getPlacesByCategory(categoryId: String): List<Place> {
        return if (categoryId == "all") {
            places
        } else {
            places.filter { it.categoryId == categoryId }
        }
    }

    fun getPlaceById(placeId: Int): Place? {
        return places.find { it.id == placeId }
    }

    fun getCategoryById(categoryId: String): Category? {
        return categories.find { it.id == categoryId }
    }
}
