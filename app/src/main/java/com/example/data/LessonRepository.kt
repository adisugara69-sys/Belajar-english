package com.example.data

object LessonRepository {

    val accentFilterOptions = listOf("Semua Aksen", "US", "UK", "AU", "CA", "IE", "IN", "ZA")

    val defaultSpeakers: List<SpeakerVoice> = listOf(
        SpeakerVoice("emma_us", "Emma", "US", "US Standard", "Guru ramah & jelas", "en-US", 1.04f, false),
        SpeakerVoice("liam_us", "Liam", "US", "US Casual", "Santai sehari-hari", "en-US", 0.96f, true),
        SpeakerVoice("sophia_us", "Sophia", "US", "US Slow Coach", "Pelan & artikulasi rapi", "en-US", 1.02f, false),
        SpeakerVoice("noah_us", "Noah", "US", "US News", "Tegas & profesional", "en-US", 0.92f, true),
        SpeakerVoice("oliver_uk", "Oliver", "UK", "UK Formal", "British klasik & sopan", "en-GB", 0.95f, true),
        SpeakerVoice("charlotte_uk", "Charlotte", "UK", "UK Modern", "London modern & hangat", "en-GB", 1.05f, false),
        SpeakerVoice("jack_au", "Jack", "AU", "AU Natural", "Australia santai & alami", "en-AU", 0.96f, true),
        SpeakerVoice("maya_ca", "Maya", "CA", "CA Clear", "Kanada jernih & netral", "en-CA", 1.05f, false),
        SpeakerVoice("aoife_ie", "Aoife", "IE", "IE Warm", "Irlandia ekspresif & hangat", "en-IE", 1.06f, false),
        SpeakerVoice("aarav_in", "Aarav", "IN", "IN Clear", "India jelas & teratur", "en-IN", 0.97f, true),
        SpeakerVoice("priya_in", "Priya", "IN", "IN Friendly", "India ramah & natural", "en-IN", 1.05f, false),
        SpeakerVoice("thabo_za", "Thabo", "ZA", "ZA Crisp", "Afrika Selatan tegas", "en-ZA", 0.94f, true)
    )

    val themes: List<LessonTheme> = listOf(
        LessonTheme(
            id = 1,
            title = "Perkenalan & Basa-Basi",
            grammarFocus = "Present Simple",
            subtitle = "Sapaan santai hingga situasi profesional",
            exercises = listOf(
                ExerciseItem(
                    id = "t1_e1",
                    themeId = 1,
                    roleName = "Rekan Baru",
                    keyPhrase = "nice to meet you",
                    keyPhraseMeaning = "senang bertemu denganmu",
                    indonesianPrompt = "Senang bertemu denganmu di kantor hari ini.",
                    englishAnswer = "Nice to meet you at the office today",
                    distractors = listOf("in", "yesterday", "met", "office's"),
                    grammarNote = "Gunakan 'Nice to meet you' saat pertama kali berkenalan.",
                    breakdown = GrammarBreakdown(
                        formula = "Ungkapan Sapaan + at + tempat + waktu",
                        mappings = listOf(
                            WordMapping("Nice to meet you", "Senang bertemu denganmu"),
                            WordMapping("at the office", "di kantor"),
                            WordMapping("today", "hari ini")
                        ),
                        reasons = listOf(
                            "Gunakan 'at' untuk lokasi spesifik seperti 'at the office'.",
                            "'Nice to meet you' adalah bentuk sopan standar untuk pertemuan pertama."
                        ),
                        quickTip = "Ucapkan 'meet-you' secara mengalir seperti 'mee-chyu' dalam percakapan natural."
                    )
                ),
                ExerciseItem(
                    id = "t1_e2",
                    themeId = 1,
                    roleName = "Klien",
                    keyPhrase = "work as a",
                    keyPhraseMeaning = "bekerja sebagai",
                    keyPhraseLinkFirst = "work",
                    keyPhraseLinkSecond = "as",
                    indonesianPrompt = "Saya bekerja sebagai desainer produk di Jakarta.",
                    englishAnswer = "I work as a product designer in Jakarta",
                    distractors = listOf("working", "am", "for", "at"),
                    grammarNote = "Present Simple digunakan untuk profesi tetap: 'I work as a + pekerjaan'.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + V1 + as a + Profesi + in + Kota",
                        mappings = listOf(
                            WordMapping("I", "Saya"),
                            WordMapping("work as a", "bekerja sebagai"),
                            WordMapping("product designer", "desainer produk"),
                            WordMapping("in Jakarta", "di Jakarta")
                        ),
                        reasons = listOf(
                            "Gunakan artikel 'a' sebelum nama profesi tunggal.",
                            "Gunakan 'in' untuk menyebut kota atau negara."
                        ),
                        quickTip = "Sambungkan 'work as a' menjadi alur lembut 'wer-kəz-ə'."
                    )
                ),
                ExerciseItem(
                    id = "t1_e3",
                    themeId = 1,
                    roleName = "Resepsionis",
                    keyPhrase = "often come",
                    keyPhraseMeaning = "sering datang",
                    indonesianPrompt = "Apakah kamu sering datang ke tempat ini?",
                    englishAnswer = "Do you often come to this place",
                    distractors = listOf("Are", "comes", "on", "always"),
                    grammarNote = "Pertanyaan kebiasaan memakai 'Do you + V1'.",
                    breakdown = GrammarBreakdown(
                        formula = "Do + Subjek + frekuensi + V1 + keterangan",
                        mappings = listOf(
                            WordMapping("Do you", "Apakah kamu"),
                            WordMapping("often come", "sering datang"),
                            WordMapping("to this place", "ke tempat ini")
                        ),
                        reasons = listOf(
                            "Kata kerja 'come' tetap bentuk dasar setelah 'Do'.",
                            "Gunakan 'to' untuk arah pergerakan menuju lokasi."
                        ),
                        quickTip = "Jangan pakai 'Are' jika sudah ada kata kerja tindakan seperti 'come'."
                    )
                ),
                ExerciseItem(
                    id = "t1_e4",
                    themeId = 1,
                    roleName = "Teman Kantor",
                    keyPhrase = "free time",
                    keyPhraseMeaning = "waktu luang",
                    indonesianPrompt = "Saya biasanya membaca buku pada waktu luang.",
                    englishAnswer = "I usually read books in my free time",
                    distractors = listOf("reading", "at", "on", "book"),
                    grammarNote = "Kata keterangan 'usually' diletakkan sebelum kata kerja utama.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + usually + V1 + Objek + in my free time",
                        mappings = listOf(
                            WordMapping("I usually read", "Saya biasanya membaca"),
                            WordMapping("books", "buku"),
                            WordMapping("in my free time", "pada waktu luang")
                        ),
                        reasons = listOf(
                            "'books' jamak dipakai untuk kebiasaan membaca secara umum.",
                            "Frasa tetapnya selalu 'in my free time', bukan 'on'."
                        ),
                        quickTip = "Ingat urutan: Subjek → usually → kata kerja."
                    )
                ),
                ExerciseItem(
                    id = "t1_e5",
                    themeId = 1,
                    roleName = "Kolega",
                    keyPhrase = "originally from",
                    keyPhraseMeaning = "berasal dari",
                    indonesianPrompt = "Ia berasal dari Bandung tetapi tinggal di Surabaya.",
                    englishAnswer = "He is originally from Bandung but lives in Surabaya",
                    distractors = listOf("are", "live", "at", "was"),
                    grammarNote = "Subjek tunggal 'He' memakai 'is' dan bentuk '-s' pada 'lives'.",
                    breakdown = GrammarBreakdown(
                        formula = "He + is + originally from + Kota + but + V1-s",
                        mappings = listOf(
                            WordMapping("He is originally from Bandung", "Ia berasal dari Bandung"),
                            WordMapping("but", "tetapi"),
                            WordMapping("lives in Surabaya", "tinggal di Surabaya")
                        ),
                        reasons = listOf(
                            "Tambahkan '-s' pada 'lives' karena subjeknya masih 'He'."
                        ),
                        quickTip = "Asal daerah memakai 'from', domisili memakai 'lives in'."
                    )
                ),
                ExerciseItem(
                    id = "t1_e6",
                    themeId = 1,
                    roleName = "Tamu",
                    keyPhrase = "stay in touch",
                    keyPhraseMeaning = "tetap berhubungan",
                    keyPhraseLinkFirst = "stay",
                    keyPhraseLinkSecond = "in",
                    indonesianPrompt = "Mari kita tetap berhubungan melalui email.",
                    englishAnswer = "Let us stay in touch by email",
                    acceptedAlternatives = listOf("Let's stay in touch by email", "Let us stay in touch via email"),
                    distractors = listOf("staying", "with", "on", "keep"),
                    grammarNote = "'Let us stay in touch' adalah ajakan sopan untuk menjaga komunikasi.",
                    breakdown = GrammarBreakdown(
                        formula = "Let us + V1 + frasa tetap + by + media",
                        mappings = listOf(
                            WordMapping("Let us", "Mari kita"),
                            WordMapping("stay in touch", "tetap berhubungan"),
                            WordMapping("by email", "melalui email")
                        ),
                        reasons = listOf(
                            "Gunakan 'by email' tanpa 'the' untuk menyebut saluran komunikasi."
                        ),
                        quickTip = "'stay in touch' dan 'keep in touch' sama-sama alami."
                    )
                )
            )
        ),
        LessonTheme(
            id = 2,
            title = "Pesan Kopi & Makanan",
            grammarFocus = "Present Perfect",
            subtitle = "Percakapan hangat dan idiom di kafe",
            exercises = listOf(
                ExerciseItem(
                    id = "t2_e1",
                    themeId = 2,
                    roleName = "Barista",
                    keyPhrase = "have already ordered",
                    keyPhraseMeaning = "sudah memesan",
                    indonesianPrompt = "Saya sudah memesan segelas kopi hitam tanpa gula.",
                    englishAnswer = "I have already ordered a black coffee without sugar",
                    distractors = listOf("has", "order", "with", "yet"),
                    grammarNote = "Present Perfect: 'have + already + V3 (ordered)'.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + have/has + already + V3 + Objek",
                        mappings = listOf(
                            WordMapping("I", "Saya"),
                            WordMapping("have already ordered", "sudah memesan"),
                            WordMapping("a black coffee", "segelas kopi hitam"),
                            WordMapping("without sugar", "tanpa gula")
                        ),
                        reasons = listOf(
                            "Gunakan 'have' karena subjeknya 'I'.",
                            "'already' diletakkan di antara 'have' dan kata kerja V3."
                        ),
                        quickTip = "Pola cepat: have already + V3."
                    )
                ),
                ExerciseItem(
                    id = "t2_e2",
                    themeId = 2,
                    roleName = "Pelayan",
                    keyPhrase = "have you tried",
                    keyPhraseMeaning = "apakah kamu sudah mencoba",
                    indonesianPrompt = "Apakah kamu sudah mencoba menu sarapan baru kami?",
                    englishAnswer = "Have you tried our new breakfast menu",
                    distractors = listOf("Did", "trying", "their", "yet"),
                    grammarNote = "Gunakan 'Have you + V3' untuk pengalaman hingga sekarang.",
                    breakdown = GrammarBreakdown(
                        formula = "Have + Subjek + V3 + Objek?",
                        mappings = listOf(
                            WordMapping("Have you tried", "Apakah kamu sudah mencoba"),
                            WordMapping("our new breakfast menu", "menu sarapan baru kami")
                        ),
                        reasons = listOf(
                            "'tried' adalah V3 dari 'try' (y berubah menjadi ied)."
                        ),
                        quickTip = "Urutan kata sifat: our (milik) → new (sifat) → breakfast menu."
                    )
                ),
                ExerciseItem(
                    id = "t2_e3",
                    themeId = 2,
                    roleName = "Kasir",
                    keyPhrase = "has just finished",
                    keyPhraseMeaning = "baru saja selesai",
                    indonesianPrompt = "Koki baru saja selesai menyiapkan pesanan meja Anda.",
                    englishAnswer = "The chef has just finished preparing your table order",
                    distractors = listOf("have", "finish", "prepare", "was"),
                    grammarNote = "Gunakan 'has just + V3' untuk aksi yang baru saja selesai.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek tunggal + has + just + V3 + V-ing",
                        mappings = listOf(
                            WordMapping("The chef", "Koki"),
                            WordMapping("has just finished", "baru saja selesai"),
                            WordMapping("preparing your table order", "menyiapkan pesanan meja Anda")
                        ),
                        reasons = listOf(
                            "Setelah 'finish', kata kerja berikutnya wajib memakai bentuk '-ing' (preparing)."
                        ),
                        quickTip = "Ingat pasangan: finish + V-ing."
                    )
                ),
                ExerciseItem(
                    id = "t2_e4",
                    themeId = 2,
                    roleName = "Teman",
                    keyPhrase = "have not eaten",
                    keyPhraseMeaning = "belum makan",
                    indonesianPrompt = "Kami belum makan siang sejak pagi tadi.",
                    englishAnswer = "We have not eaten lunch since this morning",
                    acceptedAlternatives = listOf("We haven't eaten lunch since this morning"),
                    distractors = listOf("ate", "for", "has", "yesterday"),
                    grammarNote = "Gunakan 'since' untuk menunjuk titik awal waktu.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + have not + V3 + since + titik waktu",
                        mappings = listOf(
                            WordMapping("We have not eaten", "Kami belum makan"),
                            WordMapping("lunch", "siang"),
                            WordMapping("since this morning", "sejak pagi tadi")
                        ),
                        reasons = listOf(
                            "Gunakan 'since' untuk titik awal waktu, bukan 'for' (durasi)."
                        ),
                        quickTip = "eat → ate → eaten."
                    )
                ),
                ExerciseItem(
                    id = "t2_e5",
                    themeId = 2,
                    roleName = "Barista",
                    keyPhrase = "have never tasted",
                    keyPhraseMeaning = "belum pernah mencicipi",
                    indonesianPrompt = "Saya belum pernah mencicipi biji kopi impor itu sebelumnya.",
                    englishAnswer = "I have never tasted that imported coffee bean before",
                    acceptedAlternatives = listOf("I have never tasted those imported coffee beans before"),
                    distractors = listOf("has", "tasting", "tastes"),
                    grammarNote = "Pola 'have never + V3 (tasted)' menyatakan pengalaman yang belum pernah terjadi.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + have/has + not + V3 + Objek",
                        mappings = listOf(
                            WordMapping("I", "Saya"),
                            WordMapping("have never tasted", "belum pernah mencicipi"),
                            WordMapping("that imported coffee bean", "biji kopi impor itu"),
                            WordMapping("before", "sebelumnya")
                        ),
                        reasons = listOf(
                            "Gunakan 'have' karena subjeknya 'I' (orang pertama tunggal).",
                            "Gunakan 'never' setelah 'have' untuk menyatakan pengalaman yang belum pernah terjadi."
                        ),
                        quickTip = "Ingat pola Present Perfect untuk pengalaman: Subjek + have/has + never + Verb 3."
                    )
                ),
                ExerciseItem(
                    id = "t2_e6",
                    themeId = 2,
                    roleName = "Barista",
                    keyPhrase = "hit the spot",
                    keyPhraseMeaning = "sangat memuaskan",
                    keyPhraseLinkFirst = "hit",
                    keyPhraseLinkSecond = "the",
                    indonesianPrompt = "Secangkir kopi hangat ini benar-benar sangat memuaskan di pagi yang dingin ini.",
                    englishAnswer = "This cup of warm coffee really hit the spot on this cold morning",
                    distractors = listOf("hits", "for", "at", "in"),
                    grammarNote = "Idiom 'hit the spot' berarti makanan/minuman terasa pas dan sangat memuaskan.",
                    isIdiom = true,
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + really + hit the spot + on + waktu",
                        mappings = listOf(
                            WordMapping("This cup of warm coffee", "Secangkir kopi hangat ini"),
                            WordMapping("really hit the spot", "benar-benar sangat memuaskan"),
                            WordMapping("on this cold morning", "di pagi yang dingin ini")
                        ),
                        reasons = listOf(
                            "'hit the spot' adalah idiom populer native speaker untuk minuman/makanan yang pas.",
                            "Gunakan 'on' saat menyebut bagian hari yang dilengkapi kata sifat ('on this cold morning')."
                        ),
                        quickTip = "Sambungkan suara 'hit ‿ the' menjadi 'hit-the' agar terdengar luwes seperti native."
                    )
                )
            )
        ),
        LessonTheme(
            id = 3,
            title = "Perjalanan & Bandara",
            grammarFocus = "Past Simple",
            subtitle = "Cerita perjalanan, check-in, dan reservasi",
            exercises = listOf(
                ExerciseItem(
                    id = "t3_e1",
                    themeId = 3,
                    roleName = "Petugas Check-in",
                    keyPhrase = "arrived early",
                    keyPhraseMeaning = "tiba lebih awal",
                    indonesianPrompt = "Saya tiba lebih awal di bandara pagi ini.",
                    englishAnswer = "I arrived early at the airport this morning",
                    distractors = listOf("arrive", "in", "arriving", "on"),
                    grammarNote = "Kejadian lampau memakai V2 'arrived' dan 'at the airport'.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + V2 + keterangan + at + lokasi",
                        mappings = listOf(
                            WordMapping("I arrived early", "Saya tiba lebih awal"),
                            WordMapping("at the airport", "di bandara"),
                            WordMapping("this morning", "pagi ini")
                        ),
                        reasons = listOf(
                            "Gunakan 'at the airport' untuk menyebut titik lokasi bandara."
                        ),
                        quickTip = "Kata 'arrived' diucapkan 'ə-raivd' tanpa suku kata ekstra."
                    )
                ),
                ExerciseItem(
                    id = "t3_e2",
                    themeId = 3,
                    roleName = "Pramugari",
                    keyPhrase = "missed the flight",
                    keyPhraseMeaning = "ketinggalan penerbangan",
                    indonesianPrompt = "Ia hampir ketinggalan penerbangan karena macet.",
                    englishAnswer = "She almost missed the flight because of traffic",
                    distractors = listOf("miss", "because", "on", "was"),
                    grammarNote = "Gunakan 'because of + kata benda (traffic)'.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + almost + V2 + because of + kata benda",
                        mappings = listOf(
                            WordMapping("She almost missed", "Ia hampir ketinggalan"),
                            WordMapping("the flight", "penerbangan"),
                            WordMapping("because of traffic", "karena macet")
                        ),
                        reasons = listOf(
                            "'because of' diikuti kata benda, bukan klausa lengkap."
                        ),
                        quickTip = "almost diletakkan tepat sebelum kata kerja utama."
                    )
                ),
                ExerciseItem(
                    id = "t3_e3",
                    themeId = 3,
                    roleName = "Sopir Taksi",
                    keyPhrase = "booked a hotel",
                    keyPhraseMeaning = "memesan hotel",
                    keyPhraseLinkFirst = "booked",
                    keyPhraseLinkSecond = "a",
                    indonesianPrompt = "Kami memesan hotel di dekat pusat kota kemarin.",
                    englishAnswer = "We booked a hotel near the city center yesterday",
                    distractors = listOf("book", "next", "at", "booking"),
                    grammarNote = "Penanda waktu 'yesterday' menegaskan Past Simple ('booked').",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + V2 + Objek + near + lokasi + yesterday",
                        mappings = listOf(
                            WordMapping("We booked a hotel", "Kami memesan hotel"),
                            WordMapping("near the city center", "di dekat pusat kota"),
                            WordMapping("yesterday", "kemarin")
                        ),
                        reasons = listOf(
                            "Akhiran '-ed' pada 'booked' berbunyi seperti 't' ringan."
                        ),
                        quickTip = "Sambungkan 'booked a' menjadi 'book-tə'."
                    )
                ),
                ExerciseItem(
                    id = "t3_e4",
                    themeId = 3,
                    roleName = "Resepsionis Hotel",
                    keyPhrase = "lose your passport",
                    keyPhraseMeaning = "kehilangan paspor",
                    indonesianPrompt = "Apakah kamu kehilangan paspor saat di gerbang?",
                    englishAnswer = "Did you lose your passport at the gate",
                    distractors = listOf("lost", "Do", "in", "losing"),
                    grammarNote = "Setelah 'Did', kata kerja kembali ke bentuk dasar ('lose').",
                    breakdown = GrammarBreakdown(
                        formula = "Did + Subjek + V1 + Objek + lokasi?",
                        mappings = listOf(
                            WordMapping("Did you lose", "Apakah kamu kehilangan"),
                            WordMapping("your passport", "paspor kamu"),
                            WordMapping("at the gate", "di gerbang")
                        ),
                        reasons = listOf(
                            "Jangan tulis 'Did you lost' — gunakan V1 'lose'."
                        ),
                        quickTip = "Did sudah membawa penanda masa lampau."
                    )
                ),
                ExerciseItem(
                    id = "t3_e5",
                    themeId = 3,
                    roleName = "Pemandu Wisata",
                    keyPhrase = "took many photos",
                    keyPhraseMeaning = "mengambil banyak foto",
                    indonesianPrompt = "Mereka mengambil banyak foto indah di sepanjang pantai.",
                    englishAnswer = "They took many beautiful photos along the beach",
                    distractors = listOf("take", "taken", "much", "at"),
                    grammarNote = "'took' adalah bentuk V2 tidak beraturan dari 'take'.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + took + many + kata sifat + kata benda jamak",
                        mappings = listOf(
                            WordMapping("They took", "Mereka mengambil"),
                            WordMapping("many beautiful photos", "banyak foto indah"),
                            WordMapping("along the beach", "di sepanjang pantai")
                        ),
                        reasons = listOf(
                            "'many' dipakai untuk benda yang bisa dihitung seperti 'photos'."
                        ),
                        quickTip = "take → took → taken."
                    )
                ),
                ExerciseItem(
                    id = "t3_e6",
                    themeId = 3,
                    roleName = "Teman Perjalanan",
                    keyPhrase = "checked out",
                    keyPhraseMeaning = "keluar dari hotel",
                    keyPhraseLinkFirst = "checked",
                    keyPhraseLinkSecond = "out",
                    indonesianPrompt = "Kami keluar dari hotel sebelum pukul sepuluh pagi.",
                    englishAnswer = "We checked out before ten in the morning",
                    distractors = listOf("check", "after", "at", "checking"),
                    grammarNote = "Phrasal verb 'checked out' berarti selesai administrasi keluar hotel.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + checked out + before + jam",
                        mappings = listOf(
                            WordMapping("We checked out", "Kami keluar dari hotel"),
                            WordMapping("before ten in the morning", "sebelum pukul sepuluh pagi")
                        ),
                        reasons = listOf(
                            "Past Simple dipakai untuk kejadian selesai di masa lalu."
                        ),
                        quickTip = "Ucapkan 'checked out' menyambung: 'chek-tout'."
                    )
                )
            )
        ),
        LessonTheme(
            id = 4,
            title = "Rapat & Dunia Kerja",
            grammarFocus = "Polite Modals",
            subtitle = "Kalimat sopan untuk email, diskusi, dan presentasi",
            exercises = listOf(
                ExerciseItem(
                    id = "t4_e1",
                    themeId = 4,
                    roleName = "Manajer Proyek",
                    keyPhrase = "could you share",
                    keyPhraseMeaning = "bisakah Anda membagikan",
                    indonesianPrompt = "Bisakah Anda membagikan laporan terbaru sebelum siang?",
                    englishAnswer = "Could you share the latest report before noon",
                    distractors = listOf("Can", "sharing", "last", "at"),
                    grammarNote = "'Could you + V1' terdengar lebih profesional dibanding 'Can you'.",
                    breakdown = GrammarBreakdown(
                        formula = "Could you + V1 + Objek + batas waktu?",
                        mappings = listOf(
                            WordMapping("Could you share", "Bisakah Anda membagikan"),
                            WordMapping("the latest report", "laporan terbaru"),
                            WordMapping("before noon", "sebelum siang")
                        ),
                        reasons = listOf(
                            "'latest' berarti yang paling baru (berbeda dengan 'last' = terakhir)."
                        ),
                        quickTip = "Selalu gunakan 'Could you' dalam email bisnis."
                    )
                ),
                ExerciseItem(
                    id = "t4_e2",
                    themeId = 4,
                    roleName = "Klien Bisnis",
                    keyPhrase = "would like to",
                    keyPhraseMeaning = "ingin (sopan)",
                    indonesianPrompt = "Saya ingin menjadwalkan rapat singkat minggu depan.",
                    englishAnswer = "I would like to schedule a brief meeting next week",
                    distractors = listOf("want", "scheduling", "on", "will"),
                    grammarNote = "'I would like to + V1' adalah ungkapan sopan yang sangat profesional.",
                    breakdown = GrammarBreakdown(
                        formula = "I would like to + V1 + Objek + waktu",
                        mappings = listOf(
                            WordMapping("I would like to schedule", "Saya ingin menjadwalkan"),
                            WordMapping("a brief meeting", "rapat singkat"),
                            WordMapping("next week", "minggu depan")
                        ),
                        reasons = listOf(
                            "Hindari 'I want' saat berbicara dengan klien atau atasan."
                        ),
                        quickTip = "Bentuk singkat natural: I'd like to + V1."
                    )
                ),
                ExerciseItem(
                    id = "t4_e3",
                    themeId = 4,
                    roleName = "Rekan Tim",
                    keyPhrase = "should review",
                    keyPhraseMeaning = "sebaiknya meninjau",
                    indonesianPrompt = "Kita sebaiknya meninjau anggaran bersama tim keuangan.",
                    englishAnswer = "We should review the budget with the finance team",
                    distractors = listOf("reviews", "must", "to", "reviewing"),
                    grammarNote = "Gunakan 'should + V1' untuk memberi saran yang membangun.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + should + V1 + Objek + with + pihak",
                        mappings = listOf(
                            WordMapping("We should review", "Kita sebaiknya meninjau"),
                            WordMapping("the budget", "anggaran"),
                            WordMapping("with the finance team", "bersama tim keuangan")
                        ),
                        reasons = listOf(
                            "Modal 'should' selalu diikuti V1 tanpa 'to'."
                        ),
                        quickTip = "should + V1 (tanpa to, tanpa -s)."
                    )
                ),
                ExerciseItem(
                    id = "t4_e4",
                    themeId = 4,
                    roleName = "Direktur",
                    keyPhrase = "may I ask",
                    keyPhraseMeaning = "bolehkah saya bertanya",
                    keyPhraseLinkFirst = "may",
                    keyPhraseLinkSecond = "I",
                    indonesianPrompt = "Bolehkah saya mengajukan satu pertanyaan mengenai jadwal?",
                    englishAnswer = "May I ask one question about the schedule",
                    distractors = listOf("asks", "for", "can", "asking"),
                    grammarNote = "'May I ask...' sangat sopan dalam rapat atau presentasi formal.",
                    breakdown = GrammarBreakdown(
                        formula = "May I + V1 + Objek + about + topik?",
                        mappings = listOf(
                            WordMapping("May I ask", "Bolehkah saya bertanya"),
                            WordMapping("one question", "satu pertanyaan"),
                            WordMapping("about the schedule", "mengenai jadwal")
                        ),
                        reasons = listOf(
                            "'about' digunakan untuk menyatakan topik pertanyaan."
                        ),
                        quickTip = "Sambungkan 'May I' menjadi aliran lembut 'mei-yai'."
                    )
                ),
                ExerciseItem(
                    id = "t4_e5",
                    themeId = 4,
                    roleName = "Analis",
                    keyPhrase = "might be able to",
                    keyPhraseMeaning = "mungkin dapat",
                    indonesianPrompt = "Kami mungkin dapat menyelesaikan desain ini lebih cepat.",
                    englishAnswer = "We might be able to finish this design sooner",
                    distractors = listOf("may", "finishing", "fast", "will"),
                    grammarNote = "'might be able to + V1' menunjukkan kemungkinan sopan.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + might be able to + V1 + Objek + perbandingan",
                        mappings = listOf(
                            WordMapping("We might be able to finish", "Kami mungkin dapat menyelesaikan"),
                            WordMapping("this design sooner", "desain ini lebih cepat")
                        ),
                        reasons = listOf(
                            "'sooner' lebih tepat dibanding 'faster' untuk tenggat waktu."
                        ),
                        quickTip = "Gunakan 'might be able to' agar tidak memberi janji mutlak."
                    )
                ),
                ExerciseItem(
                    id = "t4_e6",
                    themeId = 4,
                    roleName = "Koordinator",
                    keyPhrase = "need to confirm",
                    keyPhraseMeaning = "perlu mengonfirmasi",
                    indonesianPrompt = "Anda perlu mengonfirmasi kehadiran paling lambat hari Jumat.",
                    englishAnswer = "You need to confirm your attendance by Friday",
                    distractors = listOf("confirming", "on", "until", "needs"),
                    grammarNote = "'by Friday' berarti paling lambat sebelum Jumat berakhir.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + need to + V1 + Objek + by + hari",
                        mappings = listOf(
                            WordMapping("You need to confirm", "Anda perlu mengonfirmasi"),
                            WordMapping("your attendance", "kehadiran Anda"),
                            WordMapping("by Friday", "paling lambat hari Jumat")
                        ),
                        reasons = listOf(
                            "'by' menandakan batas akhir (deadline), bukan durasi ('until')."
                        ),
                        quickTip = "Ingat: deadline = by + waktu."
                    )
                )
            )
        ),
        LessonTheme(
            id = 5,
            title = "Rencana Akhir Pekan",
            grammarFocus = "Future Plans",
            subtitle = "Membicarakan agenda santai bersama teman dan keluarga",
            exercises = listOf(
                ExerciseItem(
                    id = "t5_e1",
                    themeId = 5,
                    roleName = "Sahabat",
                    keyPhrase = "going to visit",
                    keyPhraseMeaning = "akan mengunjungi",
                    indonesianPrompt = "Saya akan mengunjungi pameran seni bersama keluarga Sabtu ini.",
                    englishAnswer = "I am going to visit the art exhibition with family this Saturday",
                    distractors = listOf("will", "visiting", "on", "at"),
                    grammarNote = "'be going to + V1' dipakai untuk rencana yang sudah diputuskan.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + am/is/are + going to + V1 + Objek",
                        mappings = listOf(
                            WordMapping("I am going to visit", "Saya akan mengunjungi"),
                            WordMapping("the art exhibition", "pameran seni"),
                            WordMapping("with family this Saturday", "bersama keluarga Sabtu ini")
                        ),
                        reasons = listOf(
                            "Gunakan 'this Saturday' tanpa 'on' di depannya."
                        ),
                        quickTip = "Rencana pasti → be going to + V1."
                    )
                ),
                ExerciseItem(
                    id = "t5_e2",
                    themeId = 5,
                    roleName = "Keluarga",
                    keyPhrase = "plan to cook",
                    keyPhraseMeaning = "berencana memasak",
                    indonesianPrompt = "Kami berencana memasak makan malam spesial di rumah.",
                    englishAnswer = "We plan to cook a special dinner at home",
                    distractors = listOf("cooking", "in", "planned", "will"),
                    grammarNote = "'plan to + V1' menyampaikan niat dengan lugas dan alami.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + plan to + V1 + Objek + at home",
                        mappings = listOf(
                            WordMapping("We plan to cook", "Kami berencana memasak"),
                            WordMapping("a special dinner", "makan malam spesial"),
                            WordMapping("at home", "di rumah")
                        ),
                        reasons = listOf(
                            "Gunakan 'at home' tanpa kata 'the'."
                        ),
                        quickTip = "plan + to + V1."
                    )
                ),
                ExerciseItem(
                    id = "t5_e3",
                    themeId = 5,
                    roleName = "Teman Dekat",
                    keyPhrase = "meet up",
                    keyPhraseMeaning = "bertemu santai",
                    keyPhraseLinkFirst = "meet",
                    keyPhraseLinkSecond = "up",
                    indonesianPrompt = "Kita akan bertemu di taman dekat stasiun pukul empat.",
                    englishAnswer = "We will meet up at the park near the station at four",
                    distractors = listOf("meeting", "in", "on", "met"),
                    grammarNote = "'meet up' adalah frasa santai yang umum untuk janji temu.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + will + meet up + lokasi + at + jam",
                        mappings = listOf(
                            WordMapping("We will meet up", "Kita akan bertemu"),
                            WordMapping("at the park near the station", "di taman dekat stasiun"),
                            WordMapping("at four", "pukul empat")
                        ),
                        reasons = listOf(
                            "Gunakan 'at' untuk menyebut jam ('at four')."
                        ),
                        quickTip = "Sambungkan 'meet ‿ up' menjadi 'mee-tup'."
                    )
                ),
                ExerciseItem(
                    id = "t5_e4",
                    themeId = 5,
                    roleName = "Tetangga",
                    keyPhrase = "hoping to finish",
                    keyPhraseMeaning = "berharap menyelesaikan",
                    indonesianPrompt = "Ia berharap bisa menyelesaikan proyek kebunnya besok pagi.",
                    englishAnswer = "She is hoping to finish her garden project tomorrow morning",
                    distractors = listOf("hope", "finishing", "his", "on"),
                    grammarNote = "'is hoping to + V1' menunjukkan rencana yang penuh harapan.",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek + is hoping to + V1 + Objek + waktu",
                        mappings = listOf(
                            WordMapping("She is hoping to finish", "Ia berharap menyelesaikan"),
                            WordMapping("her garden project", "proyek kebunnya"),
                            WordMapping("tomorrow morning", "besok pagi")
                        ),
                        reasons = listOf(
                            "Kata ganti kepemilikan untuk 'She' adalah 'her'."
                        ),
                        quickTip = "tomorrow morning tidak memerlukan preposisi."
                    )
                ),
                ExerciseItem(
                    id = "t5_e5",
                    themeId = 5,
                    roleName = "Pasangan",
                    keyPhrase = "take a short trip",
                    keyPhraseMeaning = "pergi berlibur singkat",
                    indonesianPrompt = "Ayo pergi berlibur singkat ke pegunungan bulan depan.",
                    englishAnswer = "Let us take a short trip to the mountains next month",
                    acceptedAlternatives = listOf("Let's take a short trip to the mountains next month"),
                    distractors = listOf("taking", "for", "at", "trips"),
                    grammarNote = "Gunakan 'take a trip to + tujuan' untuk perjalanan singkat.",
                    breakdown = GrammarBreakdown(
                        formula = "Let us + take a short trip + to + tujuan + waktu",
                        mappings = listOf(
                            WordMapping("Let us take a short trip", "Ayo pergi berlibur singkat"),
                            WordMapping("to the mountains", "ke pegunungan"),
                            WordMapping("next month", "bulan depan")
                        ),
                        reasons = listOf(
                            "'trip' selalu berpasangan dengan kata kerja 'take' atau 'go on'."
                        ),
                        quickTip = "Gunakan 'the mountains' dalam bentuk jamak."
                    )
                ),
                ExerciseItem(
                    id = "t5_e6",
                    themeId = 5,
                    roleName = "Teman Olahraga",
                    keyPhrase = "starts at seven",
                    keyPhraseMeaning = "mulai pukul tujuh",
                    keyPhraseLinkFirst = "starts",
                    keyPhraseLinkSecond = "at",
                    indonesianPrompt = "Sesi lari pagi kami mulai pukul tujuh di stadion.",
                    englishAnswer = "Our morning run starts at seven at the stadium",
                    distractors = listOf("start", "in", "on", "starting"),
                    grammarNote = "Jadwal tetap memakai Present Simple ('starts at seven').",
                    breakdown = GrammarBreakdown(
                        formula = "Subjek tunggal + V1-s + at + jam + at + tempat",
                        mappings = listOf(
                            WordMapping("Our morning run", "Sesi lari pagi kami"),
                            WordMapping("starts at seven", "mulai pukul tujuh"),
                            WordMapping("at the stadium", "di stadion")
                        ),
                        reasons = listOf(
                            "Tambahkan '-s' pada 'starts' karena 'Our morning run' tunggal."
                        ),
                        quickTip = "Sambungkan 'starts ‿ at' menjadi 'start-sət'."
                    )
                )
            )
        )
    )
}
