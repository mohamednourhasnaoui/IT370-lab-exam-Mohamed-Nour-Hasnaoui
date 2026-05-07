package com.example.mohamednourhasnaoui.data

object QuizData {

    val categories = listOf(
        Category(
            id = 1,
            name = "Roman Heritage",
            description = "Discover Tunisia's Roman monuments and archaeological sites.",
            questionCount = "15 questions"
        ),
        Category(
            id = 2,
            name = "Islamic Heritage",
            description = "Explore mosques, medinas, and Islamic learning centers.",
            questionCount = "15 questions"
        ),
        Category(
            id = 3,
            name = "Punic & Pre-Roman",
            description = "Learn about Carthage, Hannibal, and pre-Roman history.",
            questionCount = "15 questions"
        ),
        Category(
            id = 4,
            name = "Modern Heritage",
            description = "Recognize modern Tunisian monuments and national symbols.",
            questionCount = "15 questions"
        ),
        Category(
            id = 5,
            name = "Natural & Mixed Sites",
            description = "Identify natural and UNESCO heritage locations.",
            questionCount = "15 questions"
        ),
        Category(
            id = 6,
            name = "Cities",
            description = "Test your knowledge of Tunisian historical cities.",
            questionCount = "15 questions"
        )
    )

    val questions = listOf(

        // ROMAN HERITAGE - EASY
        Question(
            id = 1,
            category = "Roman Heritage",
            monumentName = "El Jem Amphitheater",
            location = "El Jem",
            keyFact = "El Jem Amphitheater is one of the largest Roman amphitheaters in the world.",
            difficulty = "Easy",
            imageName = "el_jem",
            options = listOf("El Jem Amphitheater", "Zitouna Mosque", "Ichkeul National Park", "Sidi Bou Said"),
            correctAnswer = "El Jem Amphitheater"
        ),
        Question(
            id = 2,
            category = "Roman Heritage",
            monumentName = "Dougga",
            location = "Beja Governorate",
            keyFact = "Dougga is one of the best-preserved Roman towns in North Africa.",
            difficulty = "Easy",
            imageName = "dougga",
            options = listOf("Dougga", "Kairouan", "Monastir", "Ichkeul"),
            correctAnswer = "Dougga"
        ),
        Question(
            id = 3,
            category = "Roman Heritage",
            monumentName = "Sbeitla Roman Site",
            location = "Kasserine",
            keyFact = "Sbeitla is known for Roman temples and ancient ruins.",
            difficulty = "Easy",
            imageName = "sbeitla",
            options = listOf("Sbeitla Roman Site", "Carthage Punic Ports", "Zitouna Mosque", "Sidi Bou Said"),
            correctAnswer = "Sbeitla Roman Site"
        ),
        Question(
            id = 4,
            category = "Roman Heritage",
            monumentName = "Antonine Baths",
            location = "Carthage",
            keyFact = "The Antonine Baths were a large Roman bath complex near the Mediterranean Sea.",
            difficulty = "Easy",
            imageName = "antonine_baths",
            options = listOf("Antonine Baths", "Great Mosque of Kairouan", "Bourguiba Mausoleum", "Ichkeul Park"),
            correctAnswer = "Antonine Baths"
        ),
        Question(
            id = 5,
            category = "Roman Heritage",
            monumentName = "Bulla Regia",
            location = "Jendouba",
            keyFact = "Bulla Regia is famous for underground Roman villas.",
            difficulty = "Easy",
            imageName = "bulla_regia",
            options = listOf("Bulla Regia", "Zitouna Mosque", "Kairouan Medina", "Sidi Bou Said"),
            correctAnswer = "Bulla Regia"
        ),

        // ROMAN HERITAGE - MEDIUM
        Question(
            id = 6,
            category = "Roman Heritage",
            monumentName = "Thuburbo Majus",
            location = "Zaghouan",
            keyFact = "Thuburbo Majus contains Roman remains such as temples, baths, and a forum.",
            difficulty = "Medium",
            imageName = "thuburbo_majus",
            options = listOf("Thuburbo Majus", "Ichkeul National Park", "Zitouna Mosque", "Monastir Mausoleum"),
            correctAnswer = "Thuburbo Majus"
        ),
        Question(
            id = 7,
            category = "Roman Heritage",
            monumentName = "Carthage Roman Villas",
            location = "Carthage",
            keyFact = "The Roman villas of Carthage show mosaics and ancient residential life.",
            difficulty = "Medium",
            imageName = "carthage_villas",
            options = listOf("Carthage Roman Villas", "Great Mosque of Kairouan", "Punic Ports", "Sidi Bou Said"),
            correctAnswer = "Carthage Roman Villas"
        ),
        Question(
            id = 8,
            category = "Roman Heritage",
            monumentName = "Dougga Capitol",
            location = "Dougga",
            keyFact = "The Capitol of Dougga is one of the most famous Roman buildings in the site.",
            difficulty = "Medium",
            imageName = "dougga",
            options = listOf("Dougga Capitol", "Zitouna Mosque", "Ichkeul Lake", "Bourguiba Mausoleum"),
            correctAnswer = "Dougga Capitol"
        ),
        Question(
            id = 9,
            category = "Roman Heritage",
            monumentName = "El Jem Arena",
            location = "El Jem",
            keyFact = "The arena of El Jem was used for public spectacles during Roman times.",
            difficulty = "Medium",
            imageName = "el_jem",
            options = listOf("El Jem Arena", "Kairouan Mosque", "Carthage Punic Ports", "Sidi Bou Said"),
            correctAnswer = "El Jem Arena"
        ),
        Question(
            id = 10,
            category = "Roman Heritage",
            monumentName = "Sbeitla Temples",
            location = "Kasserine",
            keyFact = "Sbeitla has important Roman temples dedicated to the Roman gods.",
            difficulty = "Medium",
            imageName = "sbeitla",
            options = listOf("Sbeitla Temples", "Zitouna Mosque", "Ichkeul Park", "Kairouan Medina"),
            correctAnswer = "Sbeitla Temples"
        ),

        // ROMAN HERITAGE - HARD
        Question(
            id = 11,
            category = "Roman Heritage",
            monumentName = "Makthar Archaeological Site",
            location = "Siliana",
            keyFact = "Makthar contains Roman ruins including baths, temples, and triumphal arches.",
            difficulty = "Hard",
            imageName = "makthar",
            options = listOf("Makthar Archaeological Site", "Zitouna Mosque", "Ichkeul Park", "Sidi Bou Said"),
            correctAnswer = "Makthar Archaeological Site"
        ),
        Question(
            id = 12,
            category = "Roman Heritage",
            monumentName = "Utica",
            location = "Bizerte",
            keyFact = "Utica was one of the oldest cities in North Africa and later developed under Roman influence.",
            difficulty = "Hard",
            imageName = "utica",
            options = listOf("Utica", "Kairouan", "Monastir", "Tozeur"),
            correctAnswer = "Utica"
        ),
        Question(
            id = 13,
            category = "Roman Heritage",
            monumentName = "Bulla Regia Underground Villas",
            location = "Jendouba",
            keyFact = "The underground villas helped protect residents from summer heat.",
            difficulty = "Hard",
            imageName = "bulla_regia",
            options = listOf("Bulla Regia Underground Villas", "Zitouna Mosque", "Sidi Bou Said Houses", "Ichkeul Reserve"),
            correctAnswer = "Bulla Regia Underground Villas"
        ),
        Question(
            id = 14,
            category = "Roman Heritage",
            monumentName = "Antonine Baths of Carthage",
            location = "Carthage",
            keyFact = "The Antonine Baths were among the largest Roman baths in Africa.",
            difficulty = "Hard",
            imageName = "antonine_baths",
            options = listOf("Antonine Baths of Carthage", "Great Mosque of Kairouan", "Bourguiba Mausoleum", "Ichkeul Park"),
            correctAnswer = "Antonine Baths of Carthage"
        ),
        Question(
            id = 15,
            category = "Roman Heritage",
            monumentName = "Thuburbo Majus Forum",
            location = "Zaghouan",
            keyFact = "The forum was the political and social center of the Roman city.",
            difficulty = "Hard",
            imageName = "thuburbo_majus",
            options = listOf("Thuburbo Majus Forum", "Punic Ports", "Zitouna Mosque", "Kairouan Medina"),
            correctAnswer = "Thuburbo Majus Forum"
        ),

        // ISLAMIC HERITAGE - EASY
        Question(
            id = 16,
            category = "Islamic Heritage",
            monumentName = "Great Mosque of Kairouan",
            location = "Kairouan",
            keyFact = "The Great Mosque of Kairouan is one of the oldest Muslim places of worship in the Maghreb.",
            difficulty = "Easy",
            imageName = "kairouan_mosque",
            options = listOf("Great Mosque of Kairouan", "El Jem Amphitheater", "Ichkeul Park", "Bourguiba Mausoleum"),
            correctAnswer = "Great Mosque of Kairouan"
        ),
        Question(
            id = 17,
            category = "Islamic Heritage",
            monumentName = "Zitouna Mosque",
            location = "Tunis",
            keyFact = "Zitouna Mosque was a major center of Islamic learning for centuries.",
            difficulty = "Easy",
            imageName = "zitouna_mosque",
            options = listOf("Zitouna Mosque", "Dougga", "Sidi Bou Said", "Antonine Baths"),
            correctAnswer = "Zitouna Mosque"
        ),
        Question(
            id = 18,
            category = "Islamic Heritage",
            monumentName = "Kairouan",
            location = "Kairouan",
            keyFact = "Kairouan is one of Tunisia's most important Islamic heritage cities.",
            difficulty = "Easy",
            imageName = "kairouan_mosque",
            options = listOf("Kairouan", "El Jem", "Bizerte", "Carthage"),
            correctAnswer = "Kairouan"
        ),
        Question(
            id = 19,
            category = "Islamic Heritage",
            monumentName = "Tunis Medina",
            location = "Tunis",
            keyFact = "The Medina of Tunis includes mosques, souks, and traditional Islamic architecture.",
            difficulty = "Easy",
            imageName = "zitouna_mosque",
            options = listOf("Tunis Medina", "Sbeitla", "Ichkeul", "Utica"),
            correctAnswer = "Tunis Medina"
        ),
        Question(
            id = 20,
            category = "Islamic Heritage",
            monumentName = "Kairouan Mosque Minaret",
            location = "Kairouan",
            keyFact = "The minaret of the Great Mosque of Kairouan is a famous symbol of Islamic architecture.",
            difficulty = "Easy",
            imageName = "kairouan_mosque",
            options = listOf("Kairouan Mosque Minaret", "El Jem Arena", "Carthage Baths", "Sidi Bou Said"),
            correctAnswer = "Kairouan Mosque Minaret"
        ),

        // ISLAMIC HERITAGE - MEDIUM
        Question(
            id = 21,
            category = "Islamic Heritage",
            monumentName = "Zitouna Mosque Courtyard",
            location = "Tunis",
            keyFact = "The mosque is located in the heart of the old Medina of Tunis.",
            difficulty = "Medium",
            imageName = "zitouna_mosque",
            options = listOf("Zitouna Mosque Courtyard", "Dougga Forum", "Ichkeul Lake", "El Jem Amphitheater"),
            correctAnswer = "Zitouna Mosque Courtyard"
        ),
        Question(
            id = 22,
            category = "Islamic Heritage",
            monumentName = "Great Mosque of Kairouan Prayer Hall",
            location = "Kairouan",
            keyFact = "The mosque is famous for its historic prayer hall and architectural importance.",
            difficulty = "Medium",
            imageName = "kairouan_mosque",
            options = listOf("Great Mosque of Kairouan Prayer Hall", "Antonine Baths", "Punic Ports", "Bourguiba Mausoleum"),
            correctAnswer = "Great Mosque of Kairouan Prayer Hall"
        ),
        Question(
            id = 23,
            category = "Islamic Heritage",
            monumentName = "Islamic Learning in Tunis",
            location = "Tunis",
            keyFact = "Zitouna Mosque played an important educational role in Tunisia.",
            difficulty = "Medium",
            imageName = "zitouna_mosque",
            options = listOf("Islamic Learning in Tunis", "Roman Arena", "Natural Park", "Modern Mausoleum"),
            correctAnswer = "Islamic Learning in Tunis"
        ),
        Question(
            id = 24,
            category = "Islamic Heritage",
            monumentName = "Kairouan Islamic Heritage",
            location = "Kairouan",
            keyFact = "Kairouan is considered a major spiritual and historical city in Tunisia.",
            difficulty = "Medium",
            imageName = "kairouan_mosque",
            options = listOf("Kairouan Islamic Heritage", "Sidi Bou Said Village", "Ichkeul Reserve", "Utica Ruins"),
            correctAnswer = "Kairouan Islamic Heritage"
        ),
        Question(
            id = 25,
            category = "Islamic Heritage",
            monumentName = "Medina Mosque Architecture",
            location = "Tunis",
            keyFact = "Traditional Islamic architecture is visible in the mosques of the Medina.",
            difficulty = "Medium",
            imageName = "zitouna_mosque",
            options = listOf("Medina Mosque Architecture", "Roman Villas", "Punic Harbor", "Mountain Park"),
            correctAnswer = "Medina Mosque Architecture"
        ),

        // ISLAMIC HERITAGE - HARD
        Question(
            id = 26,
            category = "Islamic Heritage",
            monumentName = "Aghlabid Influence in Kairouan",
            location = "Kairouan",
            keyFact = "Kairouan developed strongly during the Aghlabid period.",
            difficulty = "Hard",
            imageName = "kairouan_mosque",
            options = listOf("Aghlabid Influence in Kairouan", "Roman Entertainment", "Punic Trade", "Modern Politics"),
            correctAnswer = "Aghlabid Influence in Kairouan"
        ),
        Question(
            id = 27,
            category = "Islamic Heritage",
            monumentName = "Zitouna as a Learning Center",
            location = "Tunis",
            keyFact = "Zitouna Mosque was connected to religious and scholarly education.",
            difficulty = "Hard",
            imageName = "zitouna_mosque",
            options = listOf("Zitouna as a Learning Center", "El Jem Gladiator Arena", "Ichkeul Biosphere", "Bulla Regia Villa"),
            correctAnswer = "Zitouna as a Learning Center"
        ),
        Question(
            id = 28,
            category = "Islamic Heritage",
            monumentName = "Kairouan Religious Heritage",
            location = "Kairouan",
            keyFact = "Kairouan became a major center for Islamic culture in North Africa.",
            difficulty = "Hard",
            imageName = "kairouan_mosque",
            options = listOf("Kairouan Religious Heritage", "Carthage Punic Ports", "Roman Baths", "Sidi Bou Said Houses"),
            correctAnswer = "Kairouan Religious Heritage"
        ),
        Question(
            id = 29,
            category = "Islamic Heritage",
            monumentName = "Tunis Medina Islamic Identity",
            location = "Tunis",
            keyFact = "The Medina of Tunis reflects centuries of Islamic urban life.",
            difficulty = "Hard",
            imageName = "zitouna_mosque",
            options = listOf("Tunis Medina Islamic Identity", "Sbeitla Temples", "Ichkeul Lake", "Utica Roman Site"),
            correctAnswer = "Tunis Medina Islamic Identity"
        ),
        Question(
            id = 30,
            category = "Islamic Heritage",
            monumentName = "Kairouan Historic Mosque Design",
            location = "Kairouan",
            keyFact = "The mosque combines religious function with historical architectural value.",
            difficulty = "Hard",
            imageName = "kairouan_mosque",
            options = listOf("Kairouan Historic Mosque Design", "Bourguiba Mausoleum", "Punic Harbor", "Modern City Square"),
            correctAnswer = "Kairouan Historic Mosque Design"
        ),

        // PUNIC & PRE-ROMAN - EASY
        Question(
            id = 31,
            category = "Punic & Pre-Roman",
            monumentName = "Carthage Punic Ports",
            location = "Tunis",
            keyFact = "The Punic ports of Carthage were important for trade and naval power.",
            difficulty = "Easy",
            imageName = "punic_ports",
            options = listOf("Carthage Punic Ports", "El Jem Amphitheater", "Zitouna Mosque", "Ichkeul Park"),
            correctAnswer = "Carthage Punic Ports"
        ),
        Question(
            id = 32,
            category = "Punic & Pre-Roman",
            monumentName = "Carthage",
            location = "Tunis",
            keyFact = "Carthage was the capital of Hannibal's empire.",
            difficulty = "Easy",
            imageName = "punic_ports",
            options = listOf("Carthage", "Kairouan", "Monastir", "Sidi Bou Said"),
            correctAnswer = "Carthage"
        ),
        Question(
            id = 33,
            category = "Punic & Pre-Roman",
            monumentName = "Punic Harbor",
            location = "Carthage",
            keyFact = "The harbor supported Carthage's maritime strength.",
            difficulty = "Easy",
            imageName = "punic_ports",
            options = listOf("Punic Harbor", "Roman Bath", "Islamic Mosque", "Modern Mausoleum"),
            correctAnswer = "Punic Harbor"
        ),
        Question(
            id = 34,
            category = "Punic & Pre-Roman",
            monumentName = "Hannibal's Carthage",
            location = "Tunis",
            keyFact = "Hannibal is one of the most famous figures connected to ancient Carthage.",
            difficulty = "Easy",
            imageName = "punic_ports",
            options = listOf("Hannibal's Carthage", "Dougga Capitol", "Ichkeul Reserve", "Zitouna Mosque"),
            correctAnswer = "Hannibal's Carthage"
        ),
        Question(
            id = 35,
            category = "Punic & Pre-Roman",
            monumentName = "Ancient Carthage",
            location = "Tunis",
            keyFact = "Ancient Carthage was a powerful city before Roman domination.",
            difficulty = "Easy",
            imageName = "punic_ports",
            options = listOf("Ancient Carthage", "El Jem", "Kairouan", "Bizerte"),
            correctAnswer = "Ancient Carthage"
        ),

        // PUNIC & PRE-ROMAN - MEDIUM
        Question(
            id = 36,
            category = "Punic & Pre-Roman",
            monumentName = "Carthaginian Maritime Power",
            location = "Carthage",
            keyFact = "Carthage became powerful because of sea trade and naval strength.",
            difficulty = "Medium",
            imageName = "punic_ports",
            options = listOf("Carthaginian Maritime Power", "Roman Mosque", "Modern Palace", "Natural Lake"),
            correctAnswer = "Carthaginian Maritime Power"
        ),
        Question(
            id = 37,
            category = "Punic & Pre-Roman",
            monumentName = "Punic Commercial Port",
            location = "Carthage",
            keyFact = "The commercial port helped Carthage become a major trading power.",
            difficulty = "Medium",
            imageName = "punic_ports",
            options = listOf("Punic Commercial Port", "Zitouna Courtyard", "El Jem Arena", "Ichkeul Mountain"),
            correctAnswer = "Punic Commercial Port"
        ),
        Question(
            id = 38,
            category = "Punic & Pre-Roman",
            monumentName = "Punic Military Port",
            location = "Carthage",
            keyFact = "The military port was linked to Carthage's naval organization.",
            difficulty = "Medium",
            imageName = "punic_ports",
            options = listOf("Punic Military Port", "Kairouan Minaret", "Dougga Theater", "Bourguiba Mausoleum"),
            correctAnswer = "Punic Military Port"
        ),
        Question(
            id = 39,
            category = "Punic & Pre-Roman",
            monumentName = "Pre-Roman Carthage",
            location = "Tunis",
            keyFact = "Carthage existed as a major civilization before Roman control.",
            difficulty = "Medium",
            imageName = "punic_ports",
            options = listOf("Pre-Roman Carthage", "Roman Sbeitla", "Islamic Kairouan", "Modern Monastir"),
            correctAnswer = "Pre-Roman Carthage"
        ),
        Question(
            id = 40,
            category = "Punic & Pre-Roman",
            monumentName = "Carthage and Hannibal",
            location = "Tunis",
            keyFact = "Hannibal came from the Carthaginian world and fought Rome.",
            difficulty = "Medium",
            imageName = "punic_ports",
            options = listOf("Carthage and Hannibal", "Zitouna Learning", "Ichkeul Birds", "Sidi Bou Said Style"),
            correctAnswer = "Carthage and Hannibal"
        ),

        // PUNIC & PRE-ROMAN - HARD
        Question(
            id = 41,
            category = "Punic & Pre-Roman",
            monumentName = "Punic Naval Infrastructure",
            location = "Carthage",
            keyFact = "The Punic ports reveal the advanced naval organization of ancient Carthage.",
            difficulty = "Hard",
            imageName = "punic_ports",
            options = listOf("Punic Naval Infrastructure", "Roman Underground Villas", "Islamic Prayer Hall", "Modern Memorial"),
            correctAnswer = "Punic Naval Infrastructure"
        ),
        Question(
            id = 42,
            category = "Punic & Pre-Roman",
            monumentName = "Carthaginian Empire",
            location = "Tunis",
            keyFact = "Carthage controlled important trade networks across the Mediterranean.",
            difficulty = "Hard",
            imageName = "punic_ports",
            options = listOf("Carthaginian Empire", "Aghlabid Dynasty", "Roman Entertainment", "National Park System"),
            correctAnswer = "Carthaginian Empire"
        ),
        Question(
            id = 43,
            category = "Punic & Pre-Roman",
            monumentName = "Ancient Punic Civilization",
            location = "Carthage",
            keyFact = "The Punic civilization strongly influenced Tunisia's ancient history.",
            difficulty = "Hard",
            imageName = "punic_ports",
            options = listOf("Ancient Punic Civilization", "Modern Tunisian Republic", "Islamic Medina", "Roman Amphitheater"),
            correctAnswer = "Ancient Punic Civilization"
        ),
        Question(
            id = 44,
            category = "Punic & Pre-Roman",
            monumentName = "Carthage Before Rome",
            location = "Tunis",
            keyFact = "Before becoming Roman, Carthage was the center of a powerful Punic civilization.",
            difficulty = "Hard",
            imageName = "punic_ports",
            options = listOf("Carthage Before Rome", "Dougga After Islam", "Ichkeul Modern City", "Monastir Port"),
            correctAnswer = "Carthage Before Rome"
        ),
        Question(
            id = 45,
            category = "Punic & Pre-Roman",
            monumentName = "Punic Ports of Carthage",
            location = "Tunis",
            keyFact = "The Punic ports are among the most symbolic remains of ancient Carthage.",
            difficulty = "Hard",
            imageName = "punic_ports",
            options = listOf("Punic Ports of Carthage", "Great Mosque of Kairouan", "El Jem Arena", "Sidi Bou Said"),
            correctAnswer = "Punic Ports of Carthage"
        ),

        // MODERN HERITAGE - EASY
        Question(
            id = 46,
            category = "Modern Heritage",
            monumentName = "Habib Bourguiba Mausoleum",
            location = "Monastir",
            keyFact = "The Habib Bourguiba Mausoleum is located in Monastir.",
            difficulty = "Easy",
            imageName = "bourguiba_mausoleum",
            options = listOf("Habib Bourguiba Mausoleum", "El Jem Amphitheater", "Zitouna Mosque", "Ichkeul Park"),
            correctAnswer = "Habib Bourguiba Mausoleum"
        ),
        Question(
            id = 47,
            category = "Modern Heritage",
            monumentName = "Monastir Mausoleum",
            location = "Monastir",
            keyFact = "The mausoleum is one of the most recognizable modern monuments in Tunisia.",
            difficulty = "Easy",
            imageName = "bourguiba_mausoleum",
            options = listOf("Monastir Mausoleum", "Dougga Theater", "Punic Ports", "Kairouan Mosque"),
            correctAnswer = "Monastir Mausoleum"
        ),
        Question(
            id = 48,
            category = "Modern Heritage",
            monumentName = "Bourguiba Memorial Site",
            location = "Monastir",
            keyFact = "The site is connected to Habib Bourguiba, Tunisia's first president.",
            difficulty = "Easy",
            imageName = "bourguiba_mausoleum",
            options = listOf("Bourguiba Memorial Site", "Roman Forum", "Islamic Medina", "Natural Reserve"),
            correctAnswer = "Bourguiba Memorial Site"
        ),
        Question(
            id = 49,
            category = "Modern Heritage",
            monumentName = "Modern Monastir Monument",
            location = "Monastir",
            keyFact = "The monument is part of modern Tunisian national heritage.",
            difficulty = "Easy",
            imageName = "bourguiba_mausoleum",
            options = listOf("Modern Monastir Monument", "Sbeitla Temple", "Carthage Port", "Ichkeul Lake"),
            correctAnswer = "Modern Monastir Monument"
        ),
        Question(
            id = 50,
            category = "Modern Heritage",
            monumentName = "Habib Bourguiba Mausoleum Domes",
            location = "Monastir",
            keyFact = "The golden domes make the mausoleum visually distinctive.",
            difficulty = "Easy",
            imageName = "bourguiba_mausoleum",
            options = listOf("Habib Bourguiba Mausoleum Domes", "El Jem Arena", "Zitouna Courtyard", "Utica Ruins"),
            correctAnswer = "Habib Bourguiba Mausoleum Domes"
        ),

        // MODERN HERITAGE - MEDIUM
        Question(
            id = 51,
            category = "Modern Heritage",
            monumentName = "Bourguiba Mausoleum Architecture",
            location = "Monastir",
            keyFact = "The building combines modern national symbolism with Islamic-inspired architecture.",
            difficulty = "Medium",
            imageName = "bourguiba_mausoleum",
            options = listOf("Bourguiba Mausoleum Architecture", "Punic Harbor Design", "Roman Theater Design", "Natural Park Zone"),
            correctAnswer = "Bourguiba Mausoleum Architecture"
        ),
        Question(
            id = 52,
            category = "Modern Heritage",
            monumentName = "Monastir National Symbol",
            location = "Monastir",
            keyFact = "The mausoleum is a national symbol connected to Tunisia's independence history.",
            difficulty = "Medium",
            imageName = "bourguiba_mausoleum",
            options = listOf("Monastir National Symbol", "Dougga Capitol", "Kairouan Minaret", "Ichkeul Wetland"),
            correctAnswer = "Monastir National Symbol"
        ),
        Question(
            id = 53,
            category = "Modern Heritage",
            monumentName = "Bourguiba Resting Place",
            location = "Monastir",
            keyFact = "The mausoleum is the resting place of Habib Bourguiba.",
            difficulty = "Medium",
            imageName = "bourguiba_mausoleum",
            options = listOf("Bourguiba Resting Place", "Roman Bath Complex", "Punic Military Port", "Medina Market"),
            correctAnswer = "Bourguiba Resting Place"
        ),
        Question(
            id = 54,
            category = "Modern Heritage",
            monumentName = "Monastir Heritage Landmark",
            location = "Monastir",
            keyFact = "It is one of the most visited modern heritage landmarks in Monastir.",
            difficulty = "Medium",
            imageName = "bourguiba_mausoleum",
            options = listOf("Monastir Heritage Landmark", "Bulla Regia House", "Zitouna School", "Ichkeul Mountain"),
            correctAnswer = "Monastir Heritage Landmark"
        ),
        Question(
            id = 55,
            category = "Modern Heritage",
            monumentName = "Modern Tunisian Mausoleum",
            location = "Monastir",
            keyFact = "The monument represents an important chapter in modern Tunisian history.",
            difficulty = "Medium",
            imageName = "bourguiba_mausoleum",
            options = listOf("Modern Tunisian Mausoleum", "Ancient Punic Port", "Roman Arena", "Natural Reserve"),
            correctAnswer = "Modern Tunisian Mausoleum"
        ),

        // MODERN HERITAGE - HARD
        Question(
            id = 56,
            category = "Modern Heritage",
            monumentName = "Post-Independence Heritage",
            location = "Monastir",
            keyFact = "The mausoleum is linked to Tunisia's post-independence national identity.",
            difficulty = "Hard",
            imageName = "bourguiba_mausoleum",
            options = listOf("Post-Independence Heritage", "Punic Naval Power", "Roman Urbanism", "Islamic Learning"),
            correctAnswer = "Post-Independence Heritage"
        ),
        Question(
            id = 57,
            category = "Modern Heritage",
            monumentName = "Bourguiba and Tunisian Memory",
            location = "Monastir",
            keyFact = "The site preserves the memory of a major political figure in Tunisian history.",
            difficulty = "Hard",
            imageName = "bourguiba_mausoleum",
            options = listOf("Bourguiba and Tunisian Memory", "Carthage Sea Trade", "Dougga Roman Forum", "Ichkeul Biodiversity"),
            correctAnswer = "Bourguiba and Tunisian Memory"
        ),
        Question(
            id = 58,
            category = "Modern Heritage",
            monumentName = "Monastir Political Heritage",
            location = "Monastir",
            keyFact = "The monument connects Monastir to modern Tunisian political history.",
            difficulty = "Hard",
            imageName = "bourguiba_mausoleum",
            options = listOf("Monastir Political Heritage", "Kairouan Religious Origin", "Roman Villa System", "Punic Maritime Trade"),
            correctAnswer = "Monastir Political Heritage"
        ),
        Question(
            id = 59,
            category = "Modern Heritage",
            monumentName = "Bourguiba Mausoleum Symbolism",
            location = "Monastir",
            keyFact = "Its design and location make it an important symbolic monument.",
            difficulty = "Hard",
            imageName = "bourguiba_mausoleum",
            options = listOf("Bourguiba Mausoleum Symbolism", "El Jem Amphitheater Seating", "Zitouna Islamic School", "Ichkeul UNESCO Reserve"),
            correctAnswer = "Bourguiba Mausoleum Symbolism"
        ),
        Question(
            id = 60,
            category = "Modern Heritage",
            monumentName = "Modern National Heritage Site",
            location = "Monastir",
            keyFact = "The mausoleum is a modern heritage site with national historical value.",
            difficulty = "Hard",
            imageName = "bourguiba_mausoleum",
            options = listOf("Modern National Heritage Site", "Roman Underground Villa", "Punic Commercial Port", "Medieval Souk"),
            correctAnswer = "Modern National Heritage Site"
        ),

        // NATURAL & MIXED SITES - EASY
        Question(
            id = 61,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul National Park",
            location = "Bizerte",
            keyFact = "Ichkeul National Park is a UNESCO biosphere reserve.",
            difficulty = "Easy",
            imageName = "ichkeul",
            options = listOf("Ichkeul National Park", "El Jem Amphitheater", "Zitouna Mosque", "Bourguiba Mausoleum"),
            correctAnswer = "Ichkeul National Park"
        ),
        Question(
            id = 62,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Lake",
            location = "Bizerte",
            keyFact = "Ichkeul Lake is an important wetland area in northern Tunisia.",
            difficulty = "Easy",
            imageName = "ichkeul",
            options = listOf("Ichkeul Lake", "Carthage Port", "Kairouan Mosque", "Sbeitla Temple"),
            correctAnswer = "Ichkeul Lake"
        ),
        Question(
            id = 63,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Wetlands",
            location = "Bizerte",
            keyFact = "The wetlands are important for migratory birds.",
            difficulty = "Easy",
            imageName = "ichkeul",
            options = listOf("Ichkeul Wetlands", "Roman Arena", "Islamic Medina", "Modern Mausoleum"),
            correctAnswer = "Ichkeul Wetlands"
        ),
        Question(
            id = 64,
            category = "Natural & Mixed Sites",
            monumentName = "Bizerte Natural Heritage",
            location = "Bizerte",
            keyFact = "Ichkeul is one of Bizerte's most famous natural heritage sites.",
            difficulty = "Easy",
            imageName = "ichkeul",
            options = listOf("Bizerte Natural Heritage", "Dougga Roman Heritage", "Punic Carthage", "Kairouan Mosque"),
            correctAnswer = "Bizerte Natural Heritage"
        ),
        Question(
            id = 65,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Mountain and Lake",
            location = "Bizerte",
            keyFact = "The park includes both mountain and lake landscapes.",
            difficulty = "Easy",
            imageName = "ichkeul",
            options = listOf("Ichkeul Mountain and Lake", "El Jem Arena", "Zitouna Mosque", "Carthage Villas"),
            correctAnswer = "Ichkeul Mountain and Lake"
        ),

        // NATURAL & MIXED SITES - MEDIUM
        Question(
            id = 66,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Biosphere Reserve",
            location = "Bizerte",
            keyFact = "Ichkeul is recognized for its ecological importance.",
            difficulty = "Medium",
            imageName = "ichkeul",
            options = listOf("Ichkeul Biosphere Reserve", "Roman Capitol", "Islamic Minaret", "Punic Harbor"),
            correctAnswer = "Ichkeul Biosphere Reserve"
        ),
        Question(
            id = 67,
            category = "Natural & Mixed Sites",
            monumentName = "Migratory Bird Habitat",
            location = "Bizerte",
            keyFact = "Ichkeul is an important stop for migratory birds.",
            difficulty = "Medium",
            imageName = "ichkeul",
            options = listOf("Migratory Bird Habitat", "Roman Gladiator Site", "Islamic Education Center", "Modern Political Site"),
            correctAnswer = "Migratory Bird Habitat"
        ),
        Question(
            id = 68,
            category = "Natural & Mixed Sites",
            monumentName = "Northern Tunisia Wetland",
            location = "Bizerte",
            keyFact = "Ichkeul represents one of northern Tunisia's important wetland ecosystems.",
            difficulty = "Medium",
            imageName = "ichkeul",
            options = listOf("Northern Tunisia Wetland", "Roman Temple City", "Punic City Port", "Medina Mosque"),
            correctAnswer = "Northern Tunisia Wetland"
        ),
        Question(
            id = 69,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Protected Area",
            location = "Bizerte",
            keyFact = "The park is protected because of its natural and ecological value.",
            difficulty = "Medium",
            imageName = "ichkeul",
            options = listOf("Ichkeul Protected Area", "Zitouna Courtyard", "El Jem Stadium", "Monastir Mausoleum"),
            correctAnswer = "Ichkeul Protected Area"
        ),
        Question(
            id = 70,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Natural Landscape",
            location = "Bizerte",
            keyFact = "Ichkeul combines water, mountain, and wildlife landscapes.",
            difficulty = "Medium",
            imageName = "ichkeul",
            options = listOf("Ichkeul Natural Landscape", "Dougga Roman Forum", "Kairouan Religious Site", "Carthage Punic Harbor"),
            correctAnswer = "Ichkeul Natural Landscape"
        ),

        // NATURAL & MIXED SITES - HARD
        Question(
            id = 71,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Ecosystem",
            location = "Bizerte",
            keyFact = "The ecosystem of Ichkeul depends on a balance between freshwater and saltwater.",
            difficulty = "Hard",
            imageName = "ichkeul",
            options = listOf("Ichkeul Ecosystem", "Roman Urban System", "Punic Naval System", "Islamic Education System"),
            correctAnswer = "Ichkeul Ecosystem"
        ),
        Question(
            id = 72,
            category = "Natural & Mixed Sites",
            monumentName = "UNESCO Natural Heritage",
            location = "Bizerte",
            keyFact = "Ichkeul is internationally recognized for its natural heritage.",
            difficulty = "Hard",
            imageName = "ichkeul",
            options = listOf("UNESCO Natural Heritage", "Roman Entertainment Heritage", "Islamic Learning Heritage", "Modern Political Heritage"),
            correctAnswer = "UNESCO Natural Heritage"
        ),
        Question(
            id = 73,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Biodiversity",
            location = "Bizerte",
            keyFact = "The site is valuable because of its biodiversity and bird populations.",
            difficulty = "Hard",
            imageName = "ichkeul",
            options = listOf("Ichkeul Biodiversity", "Carthage Military Port", "Kairouan Minaret", "El Jem Amphitheater"),
            correctAnswer = "Ichkeul Biodiversity"
        ),
        Question(
            id = 74,
            category = "Natural & Mixed Sites",
            monumentName = "Lake and Marsh Heritage",
            location = "Bizerte",
            keyFact = "Ichkeul is known for lake and marsh habitats.",
            difficulty = "Hard",
            imageName = "ichkeul",
            options = listOf("Lake and Marsh Heritage", "Underground Roman Villas", "Islamic Mosque Design", "Modern Mausoleum Domes"),
            correctAnswer = "Lake and Marsh Heritage"
        ),
        Question(
            id = 75,
            category = "Natural & Mixed Sites",
            monumentName = "Ichkeul Environmental Value",
            location = "Bizerte",
            keyFact = "The park has environmental value for Tunisia and the Mediterranean region.",
            difficulty = "Hard",
            imageName = "ichkeul",
            options = listOf("Ichkeul Environmental Value", "Punic Commercial Value", "Roman Military Value", "Islamic Political Value"),
            correctAnswer = "Ichkeul Environmental Value"
        ),

        // CITIES - EASY
        Question(
            id = 76,
            category = "Cities",
            monumentName = "Sidi Bou Said",
            location = "Tunis",
            keyFact = "Sidi Bou Said is famous for its white and blue architecture.",
            difficulty = "Easy",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said", "El Jem", "Kairouan", "Bizerte"),
            correctAnswer = "Sidi Bou Said"
        ),
        Question(
            id = 77,
            category = "Cities",
            monumentName = "Blue and White Village",
            location = "Tunis",
            keyFact = "The blue doors and white walls are iconic features of Sidi Bou Said.",
            difficulty = "Easy",
            imageName = "sidi_bou_said",
            options = listOf("Blue and White Village", "Roman Arena", "Punic Port", "Natural Park"),
            correctAnswer = "Blue and White Village"
        ),
        Question(
            id = 78,
            category = "Cities",
            monumentName = "Sidi Bou Said Village",
            location = "Tunis",
            keyFact = "The village is a popular cultural and tourist destination.",
            difficulty = "Easy",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said Village", "Dougga Ruins", "Ichkeul Lake", "Kairouan Mosque"),
            correctAnswer = "Sidi Bou Said Village"
        ),
        Question(
            id = 79,
            category = "Cities",
            monumentName = "Coastal Tunisian City",
            location = "Tunis",
            keyFact = "Sidi Bou Said overlooks the Mediterranean Sea.",
            difficulty = "Easy",
            imageName = "sidi_bou_said",
            options = listOf("Coastal Tunisian City", "Desert Roman Site", "Mountain Reserve", "Modern Mausoleum"),
            correctAnswer = "Coastal Tunisian City"
        ),
        Question(
            id = 80,
            category = "Cities",
            monumentName = "Sidi Bou Said Architecture",
            location = "Tunis",
            keyFact = "Its architecture is known for a Mediterranean blue and white style.",
            difficulty = "Easy",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said Architecture", "El Jem Arena", "Zitouna Mosque", "Punic Ports"),
            correctAnswer = "Sidi Bou Said Architecture"
        ),

        // CITIES - MEDIUM
        Question(
            id = 81,
            category = "Cities",
            monumentName = "Sidi Bou Said Cultural Identity",
            location = "Tunis",
            keyFact = "Sidi Bou Said is strongly linked to Tunisian artistic and cultural identity.",
            difficulty = "Medium",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said Cultural Identity", "Roman Military Camp", "Punic Naval Base", "Natural Wetland"),
            correctAnswer = "Sidi Bou Said Cultural Identity"
        ),
        Question(
            id = 82,
            category = "Cities",
            monumentName = "Mediterranean Village View",
            location = "Tunis",
            keyFact = "The village is admired for its Mediterranean views and traditional buildings.",
            difficulty = "Medium",
            imageName = "sidi_bou_said",
            options = listOf("Mediterranean Village View", "Roman Bath Complex", "Islamic Prayer Hall", "Punic Commercial Port"),
            correctAnswer = "Mediterranean Village View"
        ),
        Question(
            id = 83,
            category = "Cities",
            monumentName = "Traditional Tunisian Village",
            location = "Tunis",
            keyFact = "Sidi Bou Said keeps a traditional visual style that attracts visitors.",
            difficulty = "Medium",
            imageName = "sidi_bou_said",
            options = listOf("Traditional Tunisian Village", "Roman Temple", "Modern Memorial", "Protected Wetland"),
            correctAnswer = "Traditional Tunisian Village"
        ),
        Question(
            id = 84,
            category = "Cities",
            monumentName = "Sidi Bou Said Doors",
            location = "Tunis",
            keyFact = "Blue doors are one of the most recognizable features of the village.",
            difficulty = "Medium",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said Doors", "Bulla Regia Floors", "Kairouan Minaret", "Ichkeul Birds"),
            correctAnswer = "Sidi Bou Said Doors"
        ),
        Question(
            id = 85,
            category = "Cities",
            monumentName = "Touristic City Near Carthage",
            location = "Tunis",
            keyFact = "Sidi Bou Said is located near Carthage and is popular with tourists.",
            difficulty = "Medium",
            imageName = "sidi_bou_said",
            options = listOf("Touristic City Near Carthage", "Roman City in Kasserine", "Mosque City in Kairouan", "Park City in Bizerte"),
            correctAnswer = "Touristic City Near Carthage"
        ),

        // CITIES - HARD
        Question(
            id = 86,
            category = "Cities",
            monumentName = "Sidi Bou Said Urban Heritage",
            location = "Tunis",
            keyFact = "The village is important for its preserved urban and architectural character.",
            difficulty = "Hard",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said Urban Heritage", "Roman Amphitheater System", "Punic Harbor System", "Natural Biosphere System"),
            correctAnswer = "Sidi Bou Said Urban Heritage"
        ),
        Question(
            id = 87,
            category = "Cities",
            monumentName = "Blue Mediterranean Identity",
            location = "Tunis",
            keyFact = "The blue and white style gives Sidi Bou Said a strong Mediterranean identity.",
            difficulty = "Hard",
            imageName = "sidi_bou_said",
            options = listOf("Blue Mediterranean Identity", "Roman Imperial Identity", "Punic Naval Identity", "Islamic Scholarly Identity"),
            correctAnswer = "Blue Mediterranean Identity"
        ),
        Question(
            id = 88,
            category = "Cities",
            monumentName = "Sidi Bou Said and Tourism",
            location = "Tunis",
            keyFact = "The city plays an important role in Tunisian cultural tourism.",
            difficulty = "Hard",
            imageName = "sidi_bou_said",
            options = listOf("Sidi Bou Said and Tourism", "El Jem and Gladiators", "Ichkeul and Birds", "Kairouan and Mosques"),
            correctAnswer = "Sidi Bou Said and Tourism"
        ),
        Question(
            id = 89,
            category = "Cities",
            monumentName = "Preserved Coastal Village",
            location = "Tunis",
            keyFact = "Sidi Bou Said is valued for its preserved coastal village atmosphere.",
            difficulty = "Hard",
            imageName = "sidi_bou_said",
            options = listOf("Preserved Coastal Village", "Underground Roman City", "Ancient Punic Military Base", "Modern Political Monument"),
            correctAnswer = "Preserved Coastal Village"
        ),
        Question(
            id = 90,
            category = "Cities",
            monumentName = "Historic City Style",
            location = "Tunis",
            keyFact = "The city is recognized for its unique historic and visual style.",
            difficulty = "Hard",
            imageName = "sidi_bou_said",
            options = listOf("Historic City Style", "Roman Bath Style", "Punic Port Style", "National Park Style"),
            correctAnswer = "Historic City Style"
        )
    )
}