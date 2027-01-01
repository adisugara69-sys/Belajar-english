package com.example.data

import kotlin.random.Random

/**
 * Generates endless, shuffled 6-question rounds strictly constrained to the 5 core English tenses:
 * Simple Present, Present Continuous, Simple Past, Present Perfect, and Simple Future.
 * Every 6-question round guarantees:
 * - Exactly 1 Idiom question with a full Indonesian explanation
 * - Exactly 1 Passive Voice question (in one of the 5 tenses)
 * - 4 randomized active questions covering the 5 tenses
 */
object EndlessRoundEngine {

    val passivePool: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "pas_pres_1",
            themeId = 1,
            roleName = "Staf Kantor",
            keyPhrase = "are sent every",
            keyPhraseMeaning = "dikirim setiap",
            keyPhraseLinkFirst = "sent",
            keyPhraseLinkSecond = "every",
            indonesianPrompt = "Laporan mingguan itu dikirim setiap hari Senin pagi.",
            englishAnswer = "The weekly report is sent every Monday morning",
            distractors = listOf("sends", "was", "sending", "are"),
            tenseLabel = "Simple Present",
            isPassive = true,
            grammarNote = "Kalimat pasif Simple Present memakai 'is/are + V3 (sent)' untuk rutinitas.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + is/am/are + V3 + keterangan waktu",
                mappings = listOf(
                    WordMapping("The weekly report", "Laporan mingguan itu"),
                    WordMapping("is sent", "dikirim (pasif)"),
                    WordMapping("every Monday morning", "setiap hari Senin pagi")
                ),
                reasons = listOf(
                    "Gunakan 'is' karena 'the weekly report' adalah benda tunggal.",
                    "Gunakan bentuk V3 'sent' (bukan 'send' atau 'sending') untuk kalimat pasif."
                ),
                quickTip = "Rumus pasif masa kini: Benda + is/are + Verb 3."
            )
        ),
        ExerciseItem(
            id = "pas_past_1",
            themeId = 2,
            roleName = "Barista",
            keyPhrase = "was roasted yesterday",
            keyPhraseMeaning = "disangrai kemarin",
            indonesianPrompt = "Biji kopi segar ini disangrai kemarin oleh tim kami.",
            englishAnswer = "These fresh coffee beans were roasted yesterday by our team",
            acceptedAlternatives = listOf("This fresh coffee bean was roasted yesterday by our team"),
            distractors = listOf("roast", "are", "was", "roasting"),
            tenseLabel = "Simple Past",
            isPassive = true,
            grammarNote = "Kalimat pasif Simple Past memakai 'was/were + V3' untuk kejadian lampau.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + was/were + V3 + by + pelaku",
                mappings = listOf(
                    WordMapping("These fresh coffee beans", "Biji kopi segar ini"),
                    WordMapping("were roasted", "disangrai (pasif lampau)"),
                    WordMapping("yesterday by our team", "kemarin oleh tim kami")
                ),
                reasons = listOf(
                    "Gunakan 'were' karena subjeknya jamak ('beans').",
                    "Tambahkan 'by' untuk menyebut siapa pelaku tindakannya."
                ),
                quickTip = "Pasif lampau: tunggal = was + V3, jamak = were + V3."
            )
        ),
        ExerciseItem(
            id = "pas_perf_1",
            themeId = 3,
            roleName = "Petugas Bandara",
            keyPhrase = "has been delayed",
            keyPhraseMeaning = "telah ditunda",
            indonesianPrompt = "Penerbangan kami ke Bali telah ditunda selama dua jam.",
            englishAnswer = "Our flight to Bali has been delayed for two hours",
            distractors = listOf("have", "was", "delaying", "since"),
            tenseLabel = "Present Perfect",
            isPassive = true,
            grammarNote = "Kalimat pasif Present Perfect memakai 'has/have + been + V3'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + has/have + been + V3 + for + durasi",
                mappings = listOf(
                    WordMapping("Our flight to Bali", "Penerbangan kami ke Bali"),
                    WordMapping("has been delayed", "telah ditunda (pasif)"),
                    WordMapping("for two hours", "selama dua jam")
                ),
                reasons = listOf(
                    "Gunakan 'has been' + V3 ('delayed') untuk hasil pasif yang masih relevan sekarang.",
                    "Gunakan 'for' untuk menyatakan durasi waktu."
                ),
                quickTip = "Ciri pasif Present Perfect adalah kata 'been' tepat sebelum Verb 3."
            )
        ),
        ExerciseItem(
            id = "pas_cont_1",
            themeId = 4,
            roleName = "Manajer Proyek",
            keyPhrase = "is being reviewed",
            keyPhraseMeaning = "sedang ditinjau",
            indonesianPrompt = "Proposal baru itu sedang ditinjau oleh klien saat ini.",
            englishAnswer = "The new proposal is being reviewed by the client right now",
            distractors = listOf("been", "reviewing", "are", "was"),
            tenseLabel = "Present Continuous",
            isPassive = true,
            grammarNote = "Kalimat pasif Present Continuous memakai 'is/am/are + being + V3'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + is/am/are + being + V3 + right now",
                mappings = listOf(
                    WordMapping("The new proposal", "Proposal baru itu"),
                    WordMapping("is being reviewed", "sedang ditinjau (pasif)"),
                    WordMapping("by the client right now", "oleh klien saat ini")
                ),
                reasons = listOf(
                    "Gunakan 'being' di antara 'is' dan V3 ('reviewed') untuk pasif yang sedang berlangsung.",
                    "Gunakan 'right now' untuk mempertegas waktu saat ini."
                ),
                quickTip = "Pasif sedang terjadi selalu punya kata 'being' + Verb 3."
            )
        ),
        ExerciseItem(
            id = "pas_fut_1",
            themeId = 5,
            roleName = "Kurir",
            keyPhrase = "will be delivered",
            keyPhraseMeaning = "akan dikirimkan",
            indonesianPrompt = "Paket pesananmu akan dikirimkan besok pagi sebelum siang.",
            englishAnswer = "Your order package will be delivered tomorrow morning before noon",
            distractors = listOf("is", "delivering", "been", "deliver"),
            tenseLabel = "Simple Future",
            isPassive = true,
            grammarNote = "Kalimat pasif Simple Future memakai 'will be + V3'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + will be + V3 + keterangan waktu",
                mappings = listOf(
                    WordMapping("Your order package", "Paket pesananmu"),
                    WordMapping("will be delivered", "akan dikirimkan (pasif)"),
                    WordMapping("tomorrow morning before noon", "besok pagi sebelum siang")
                ),
                reasons = listOf(
                    "Setelah 'will', selalu tambahkan 'be' sebelum V3 untuk kalimat pasif.",
                    "Jangan memakai 'will been' — bentuk yang benar adalah 'will be'."
                ),
                quickTip = "Pasif masa depan: Benda + will be + Verb 3."
            )
        ),
        ExerciseItem(
            id = "pas_past_2",
            themeId = 4,
            roleName = "Rekan Kerja",
            keyPhrase = "was signed by",
            keyPhraseMeaning = "ditandatangani oleh",
            indonesianPrompt = "Kontrak kerja sama itu ditandatangani oleh direktur kemarin sore.",
            englishAnswer = "The partnership contract was signed by the director yesterday afternoon",
            distractors = listOf("signed", "were", "signing", "is"),
            tenseLabel = "Simple Past",
            isPassive = true,
            grammarNote = "Gunakan 'was signed' untuk tindakan pasif tunggal di masa lalu.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + was + V3 + by + pelaku + waktu lampau",
                mappings = listOf(
                    WordMapping("The partnership contract", "Kontrak kerja sama itu"),
                    WordMapping("was signed by", "ditandatangani oleh"),
                    WordMapping("the director yesterday afternoon", "direktur kemarin sore")
                ),
                reasons = listOf(
                    "Gunakan 'was' karena subjeknya tunggal ('contract') dan waktunya lampau ('yesterday')."
                ),
                quickTip = "Kata 'was' + V3 menandakan pekerjaan sudah selesai dilakukan pada benda itu."
            )
        )
    )

    val idiomPool: List<ExerciseItem> = listOf(
        ExerciseItem(
            id = "idm_1",
            themeId = 2,
            roleName = "Barista",
            keyPhrase = "hit the spot",
            keyPhraseMeaning = "sangat memuaskan",
            keyPhraseLinkFirst = "hit",
            keyPhraseLinkSecond = "the",
            indonesianPrompt = "Secangkir kopi hangat ini benar-benar sangat memuaskan di pagi yang dingin ini.",
            englishAnswer = "This cup of warm coffee really hit the spot on this cold morning",
            distractors = listOf("hits", "for", "at", "in"),
            tenseLabel = "Simple Past",
            isIdiom = true,
            idiomExplanation = "Secara harfiah berarti 'mengenai titik sasaran', tetapi sebagai idiom maknanya adalah makanan atau minuman terasa pas banget dan sangat memuaskan kebutuhan tubuh. Contoh: \"That cold lemonade really hit the spot after my run!\"",
            grammarNote = "Idiom 'hit the spot' dipakai saat makanan/minuman terasa tepat dan sangat memuaskan.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + really + hit the spot + keterangan",
                mappings = listOf(
                    WordMapping("This cup of warm coffee", "Secangkir kopi hangat ini"),
                    WordMapping("really hit the spot", "benar-benar sangat memuaskan"),
                    WordMapping("on this cold morning", "di pagi yang dingin ini")
                ),
                reasons = listOf(
                    "Bentuk lampau dari 'hit' tetap 'hit' (tidak berubah menjadi 'hitted').",
                    "Gunakan preposisi 'on' sebelum ungkapan pagi/hari tertentu seperti 'on this cold morning'."
                ),
                quickTip = "Sambung suara: 'hit-the-spot' diucapkan mengalir dalam satu napas."
            )
        ),
        ExerciseItem(
            id = "idm_2",
            themeId = 1,
            roleName = "Rekan Baru",
            keyPhrase = "break the ice",
            keyPhraseMeaning = "mencairkan suasana",
            keyPhraseLinkFirst = "break",
            keyPhraseLinkSecond = "the",
            indonesianPrompt = "Lelucon lucunya berhasil mencairkan suasana di rapat pagi ini.",
            englishAnswer = "His funny joke broke the ice at this morning meeting",
            distractors = listOf("broken", "melting", "in", "on"),
            tenseLabel = "Simple Past",
            isIdiom = true,
            idiomExplanation = "Secara harfiah berarti 'memecahkan es', namun dalam percakapan sehari-hari artinya membuat suasana canggung menjadi akrab dan santai saat bertemu orang baru. Contoh: \"A quick smile helps break the ice.\"",
            grammarNote = "Idiom 'break the ice' memakai bentuk lampau 'broke the ice' untuk kejadian tadi pagi.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + broke the ice + at + acara",
                mappings = listOf(
                    WordMapping("His funny joke", "Lelucon lucunya"),
                    WordMapping("broke the ice", "mencairkan suasana"),
                    WordMapping("at this morning meeting", "di rapat pagi ini")
                ),
                reasons = listOf(
                    "Gunakan bentuk lampau 'broke' (Simple Past) karena rapatnya sudah terjadi.",
                    "Gunakan 'at' untuk menunjuk sebuah acara atau pertemuan."
                ),
                quickTip = "break → broke → broken."
            )
        ),
        ExerciseItem(
            id = "idm_3",
            themeId = 3,
            roleName = "Sahabat",
            keyPhrase = "piece of cake",
            keyPhraseMeaning = "sangat mudah",
            keyPhraseLinkFirst = "piece",
            keyPhraseLinkSecond = "of",
            indonesianPrompt = "Ujian bahasa Inggris kemarin sangat mudah bagi kami berdua.",
            englishAnswer = "Yesterday's English test was a piece of cake for both of us",
            distractors = listOf("were", "is", "slice", "easy"),
            tenseLabel = "Simple Past",
            isIdiom = true,
            idiomExplanation = "Secara harfiah 'sepotong kue', tetapi idiom 'a piece of cake' dipakai untuk menggambarkan tugas atau hal yang terasa sangat mudah dikerjakan. Contoh: \"Don't worry, the interview will be a piece of cake!\"",
            grammarNote = "Selalu sertakan artikel 'a' dalam idiom 'a piece of cake'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + was + a piece of cake + for + orang",
                mappings = listOf(
                    WordMapping("Yesterday's English test", "Ujian bahasa Inggris kemarin"),
                    WordMapping("was a piece of cake", "sangat mudah"),
                    WordMapping("for both of us", "bagi kami berdua")
                ),
                reasons = listOf(
                    "Gunakan 'was' karena 'test' tunggal dan terjadi kemarin.",
                    "Ucapkan 'piece of' menyambung seperti 'pee-səv'."
                ),
                quickTip = "Ingat selalu pakai 'a piece of cake', bukan hanya 'piece of cake'."
            )
        ),
        ExerciseItem(
            id = "idm_4",
            themeId = 4,
            roleName = "Rekan Kantor",
            keyPhrase = "on the same page",
            keyPhraseMeaning = "sepakat / sepemahaman",
            indonesianPrompt = "Saya senang kita semua sepemahaman tentang jadwal proyek ini.",
            englishAnswer = "I am glad we are all on the same page about this project schedule",
            distractors = listOf("in", "at", "same", "were"),
            tenseLabel = "Simple Present",
            isIdiom = true,
            idiomExplanation = "Secara harfiah berarti 'berada di halaman buku yang sama', namun maknanya adalah semua orang dalam tim memiliki pemahaman atau kesepakatan yang sama. Contoh: \"Let's review the plan so we're on the same page.\"",
            grammarNote = "Gunakan preposisi 'on' untuk idiom 'on the same page'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + am/is/are + on the same page + about + topik",
                mappings = listOf(
                    WordMapping("I am glad", "Saya senang"),
                    WordMapping("we are all on the same page", "kita semua sepemahaman"),
                    WordMapping("about this project schedule", "tentang jadwal proyek ini")
                ),
                reasons = listOf(
                    "Gunakan 'on' (bukan 'in') untuk ungkapan 'on the same page'.",
                    "Simple Present dipakai karena menggambarkan kesepahaman saat ini."
                ),
                quickTip = "Bayangkan satu tim sedang membaca halaman yang sama."
            )
        ),
        ExerciseItem(
            id = "idm_5",
            themeId = 5,
            roleName = "Teman Dekat",
            keyPhrase = "call it a day",
            keyPhraseMeaning = "mengakhiri aktivitas hari ini",
            keyPhraseLinkFirst = "call",
            keyPhraseLinkSecond = "it",
            indonesianPrompt = "Kita sudah bekerja keras hari ini, jadi kita akan mengakhirinya sekarang.",
            englishAnswer = "We have worked hard today so we will call it a day now",
            distractors = listOf("calling", "end", "the", "did"),
            tenseLabel = "Simple Future",
            isIdiom = true,
            idiomExplanation = "Secara harfiah 'menyebutnya sebagai satu hari', artinya berhenti bekerja atau menyelesaikan aktivitas untuk hari ini dan beristirahat. Contoh: \"It's getting late, let's call it a day.\"",
            grammarNote = "Gunakan 'will call it a day' (Simple Future) untuk keputusan spontan sekarang.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + will + call it a day + now",
                mappings = listOf(
                    WordMapping("We have worked hard today", "Kita sudah bekerja keras hari ini"),
                    WordMapping("so we will call it a day now", "jadi kita akan mengakhirinya sekarang")
                ),
                reasons = listOf(
                    "'will + V1 (call)' dipakai untuk keputusan langsung saat berbicara.",
                    "Sambung suara: 'call-it-a-day' terdengar seperti 'kaw-li-tə-day'."
                ),
                quickTip = "Frasa favorit pekerja saat jam pulang tiba: 'Let's call it a day!'"
            )
        ),
        ExerciseItem(
            id = "idm_6",
            themeId = 2,
            roleName = "Keluarga",
            keyPhrase = "under the weather",
            keyPhraseMeaning = "kurang enak badan",
            indonesianPrompt = "Dia sedang merasa kurang enak badan sejak tadi pagi.",
            englishAnswer = "She has been feeling under the weather since this morning",
            distractors = listOf("in", "on", "for", "feels"),
            tenseLabel = "Present Perfect",
            isIdiom = true,
            idiomExplanation = "Secara harfiah 'di bawah cuaca', idiom ini berasal dari istilah pelaut zaman dulu dan sekarang berarti merasa sedikit sakit, lelah, atau kurang fit. Contoh: \"I'm feeling a bit under the weather today.\"",
            grammarNote = "Idiom 'under the weather' selalu menggunakan preposisi 'under'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + has been + V-ing + under the weather + since + waktu",
                mappings = listOf(
                    WordMapping("She has been feeling", "Dia sedang merasa (hingga kini)"),
                    WordMapping("under the weather", "kurang enak badan"),
                    WordMapping("since this morning", "sejak tadi pagi")
                ),
                reasons = listOf(
                    "Gunakan 'since' untuk titik awal waktu ('this morning').",
                    "Gunakan 'under' untuk idiom kondisi tubuh kurang fit."
                ),
                quickTip = "Ingat cuaca buruk = kondisi badan sedang kurang enak."
            )
        )
    )

    val activePool: List<ExerciseItem> = listOf(
        // Simple Present
        ExerciseItem(
            id = "act_sp_1", themeId = 1, roleName = "Rekan Baru",
            keyPhrase = "work as a", keyPhraseMeaning = "bekerja sebagai",
            keyPhraseLinkFirst = "work", keyPhraseLinkSecond = "as",
            indonesianPrompt = "Saya bekerja sebagai desainer produk di Jakarta.",
            englishAnswer = "I work as a product designer in Jakarta",
            distractors = listOf("working", "am", "for", "at"),
            tenseLabel = "Simple Present",
            grammarNote = "Simple Present digunakan untuk profesi tetap.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + V1 + as a + Profesi + in + Kota",
                mappings = listOf(
                    WordMapping("I", "Saya"),
                    WordMapping("work as a", "bekerja sebagai"),
                    WordMapping("product designer in Jakarta", "desainer produk di Jakarta")
                ),
                reasons = listOf("Gunakan 'a' sebelum nama profesi tunggal.", "Gunakan 'in' sebelum nama kota."),
                quickTip = "Sambungkan 'work as a' menjadi alur lembut 'wer-kəz-ə'."
            )
        ),
        ExerciseItem(
            id = "act_sp_2", themeId = 1, roleName = "Teman Kantor",
            keyPhrase = "usually read", keyPhraseMeaning = "biasanya membaca",
            indonesianPrompt = "Saya biasanya membaca buku pada waktu luang.",
            englishAnswer = "I usually read books in my free time",
            distractors = listOf("reading", "at", "on", "book"),
            tenseLabel = "Simple Present",
            grammarNote = "Simple Present dipakai untuk kebiasaan sehari-hari.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + usually + V1 + Objek",
                mappings = listOf(
                    WordMapping("I usually read", "Saya biasanya membaca"),
                    WordMapping("books in my free time", "buku pada waktu luang")
                ),
                reasons = listOf("Kata 'usually' diletakkan sebelum kata kerja utama."),
                quickTip = "Kebiasaan rutin = Simple Present (V1)."
            )
        ),
        // Present Continuous
        ExerciseItem(
            id = "act_pc_1", themeId = 4, roleName = "Rekan Tim",
            keyPhrase = "am preparing for", keyPhraseMeaning = "sedang mempersiapkan",
            indonesianPrompt = "Saya sedang mempersiapkan materi presentasi untuk rapat sore ini.",
            englishAnswer = "I am preparing presentation slides for this afternoon meeting",
            distractors = listOf("prepare", "was", "prepared", "at"),
            tenseLabel = "Present Continuous",
            grammarNote = "Present Continuous (am/is/are + V-ing) dipakai untuk aksi yang sedang berjalan sekarang.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + am/is/are + V-ing + Objek",
                mappings = listOf(
                    WordMapping("I am preparing", "Saya sedang mempersiapkan"),
                    WordMapping("presentation slides", "materi presentasi"),
                    WordMapping("for this afternoon meeting", "untuk rapat sore ini")
                ),
                reasons = listOf("Gunakan 'am' untuk subjek 'I' dan tambahkan '-ing' pada kata kerja."),
                quickTip = "Sedang berlangsung sekarang = to be + V-ing."
            )
        ),
        ExerciseItem(
            id = "act_pc_2", themeId = 2, roleName = "Pelayan Kafe",
            keyPhrase = "is waiting at", keyPhraseMeaning = "sedang menunggu di",
            keyPhraseLinkFirst = "waiting", keyPhraseLinkSecond = "at",
            indonesianPrompt = "Teman saya sedang menunggu di dekat jendela sekarang.",
            englishAnswer = "My friend is waiting near the window right now",
            distractors = listOf("waits", "are", "waited", "in"),
            tenseLabel = "Present Continuous",
            grammarNote = "Gunakan 'is + V-ing' untuk subjek tunggal yang sedang melakukan sesuatu.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + is + V-ing + lokasi + right now",
                mappings = listOf(
                    WordMapping("My friend", "Teman saya"),
                    WordMapping("is waiting", "sedang menunggu"),
                    WordMapping("near the window right now", "di dekat jendela sekarang")
                ),
                reasons = listOf("'My friend' tunggal sehingga memakai 'is', bukan 'are'."),
                quickTip = "Penanda waktu Present Continuous: now, right now, at the moment."
            )
        ),
        // Simple Past
        ExerciseItem(
            id = "act_spa_1", themeId = 3, roleName = "Petugas Hotel",
            keyPhrase = "arrived late", keyPhraseMeaning = "tiba terlambat",
            indonesianPrompt = "Kami tiba di hotel agak terlambat tadi malam.",
            englishAnswer = "We arrived at the hotel quite late last night",
            distractors = listOf("arrive", "in", "arriving", "to"),
            tenseLabel = "Simple Past",
            grammarNote = "Simple Past (V2) dipakai untuk kejadian yang selesai di masa lalu.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + V2 + keterangan tempat + waktu lampau",
                mappings = listOf(
                    WordMapping("We arrived", "Kami tiba"),
                    WordMapping("at the hotel", "di hotel"),
                    WordMapping("quite late last night", "agak terlambat tadi malam")
                ),
                reasons = listOf("Gunakan 'arrived' (V2) karena ada penanda 'last night'."),
                quickTip = "Gunakan 'arrive at' untuk gedung/hotel."
            )
        ),
        ExerciseItem(
            id = "act_spa_2", themeId = 3, roleName = "Sahabat",
            keyPhrase = "forgot my passport", keyPhraseMeaning = "lupa membawa paspor",
            indonesianPrompt = "Saya hampir lupa membawa paspor di meja rumah kemarin.",
            englishAnswer = "I almost forgot my passport on the table yesterday",
            distractors = listOf("forget", "forgotten", "in", "at"),
            tenseLabel = "Simple Past",
            grammarNote = "Gunakan bentuk V2 'forgot' untuk kejadian kemarin.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + almost + V2 + Objek + waktu lampau",
                mappings = listOf(
                    WordMapping("I almost forgot", "Saya hampir lupa"),
                    WordMapping("my passport on the table yesterday", "paspor saya di meja kemarin")
                ),
                reasons = listOf("forget → forgot → forgotten (pakai V2 'forgot')."),
                quickTip = "Gunakan 'on' untuk permukaan datar seperti meja."
            )
        ),
        // Present Perfect
        ExerciseItem(
            id = "act_pp_1", themeId = 2, roleName = "Barista",
            keyPhrase = "have never tasted", keyPhraseMeaning = "belum pernah mencicipi",
            indonesianPrompt = "Saya belum pernah mencicipi biji kopi impor itu sebelumnya.",
            englishAnswer = "I have never tasted that imported coffee bean before",
            acceptedAlternatives = listOf("I have never tasted those imported coffee beans before"),
            distractors = listOf("has", "tasting", "tastes"),
            tenseLabel = "Present Perfect",
            grammarNote = "Pola 'have never + V3' menyatakan pengalaman yang belum pernah terjadi.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + have/has + never + V3 + Objek",
                mappings = listOf(
                    WordMapping("I", "Saya"),
                    WordMapping("have never tasted", "belum pernah mencicipi"),
                    WordMapping("that imported coffee bean", "biji kopi impor itu"),
                    WordMapping("before", "sebelumnya")
                ),
                reasons = listOf(
                    "Gunakan 'have' karena subjeknya 'I'.",
                    "Gunakan 'never' setelah 'have' untuk pengalaman yang belum pernah terjadi."
                ),
                quickTip = "Present Perfect pengalaman: Subjek + have/has + never + Verb 3."
            )
        ),
        ExerciseItem(
            id = "act_pp_2", themeId = 4, roleName = "Rekan Kerja",
            keyPhrase = "has already finished", keyPhraseMeaning = "sudah menyelesaikan",
            indonesianPrompt = "Dia sudah menyelesaikan semua tugas pentingnya hari ini.",
            englishAnswer = "She has already finished all her important tasks today",
            distractors = listOf("have", "finish", "finishing", "did"),
            tenseLabel = "Present Perfect",
            grammarNote = "Gunakan 'has + already + V3' untuk hasil yang baru selesai.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + has/have + already + V3 + Objek",
                mappings = listOf(
                    WordMapping("She has already finished", "Dia sudah menyelesaikan"),
                    WordMapping("all her important tasks today", "semua tugas pentingnya hari ini")
                ),
                reasons = listOf("Subjek tunggal 'She' berpasangan dengan 'has'."),
                quickTip = "'already' diletakkan tepat sebelum Verb 3."
            )
        ),
        // Simple Future
        ExerciseItem(
            id = "act_sf_1", themeId = 5, roleName = "Teman",
            keyPhrase = "will visit you", keyPhraseMeaning = "akan mengunjungimu",
            indonesianPrompt = "Kami akan mengunjungi rumahmu akhir pekan depan.",
            englishAnswer = "We will visit your house next weekend",
            distractors = listOf("visited", "are", "visiting", "to"),
            tenseLabel = "Simple Future",
            grammarNote = "Simple Future memakai 'will + V1' untuk rencana masa depan.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + will + V1 + Objek + waktu depan",
                mappings = listOf(
                    WordMapping("We will visit", "Kami akan mengunjungi"),
                    WordMapping("your house next weekend", "rumahmu akhir pekan depan")
                ),
                reasons = listOf("Setelah 'will', kata kerja selalu kembali ke bentuk dasar V1 ('visit')."),
                quickTip = "Masa depan sederhana: Subjek + will + V1."
            )
        ),
        ExerciseItem(
            id = "act_sf_2", themeId = 5, roleName = "Keluarga",
            keyPhrase = "will call you", keyPhraseMeaning = "akan meneleponmu",
            indonesianPrompt = "Saya akan meneleponmu segera setelah saya sampai di rumah.",
            englishAnswer = "I will call you as soon as I arrive home",
            distractors = listOf("called", "calling", "am", "to"),
            tenseLabel = "Simple Future",
            grammarNote = "Gunakan 'will + V1' untuk janji masa depan dan V1 setelah 'as soon as'.",
            breakdown = GrammarBreakdown(
                formula = "Subjek + will + V1 + as soon as + Subjek + V1",
                mappings = listOf(
                    WordMapping("I will call you", "Saya akan meneleponmu"),
                    WordMapping("as soon as I arrive home", "segera setelah saya sampai di rumah")
                ),
                reasons = listOf("Jangan memakai 'will' ganda setelah kata penghubung 'as soon as'."),
                quickTip = "Tidak perlu preposisi 'at' atau 'to' sebelum kata 'home' pada 'arrive home'."
            )
        )
    )

    val rotatingThemeTemplates: List<LessonTheme> = listOf(
        LessonTheme(1, "Perkenalan & Kantor", "5 Tenses Acak", "Sapaan santai hingga obrolan kerja", emptyList()),
        LessonTheme(2, "Pesan Kopi & Makanan", "5 Tenses Acak", "Percakapan hangat dan idiom di kafe", emptyList()),
        LessonTheme(3, "Perjalanan & Bandara", "5 Tenses Acak", "Cerita perjalanan, check-in, dan reservasi", emptyList()),
        LessonTheme(4, "Rapat & Dunia Kerja", "5 Tenses Acak", "Diskusi proyek, jadwal, dan laporan", emptyList()),
        LessonTheme(5, "Rencana Akhir Pekan", "5 Tenses Acak", "Agenda santai bersama teman dan keluarga", emptyList()),
        LessonTheme(6, "Belanja & Pembayaran", "5 Tenses Acak", "Transaksi harian di toko dan pasar", emptyList()),
        LessonTheme(7, "Kesehatan & Gaya Hidup", "5 Tenses Acak", "Kebugaran, istirahat, dan rutinitas sehat", emptyList()),
        LessonTheme(8, "Teknologi & Aplikasi", "5 Tenses Acak", "Obrolan perangkat dan kerja digital", emptyList()),
        LessonTheme(9, "Hobi & Hiburan", "5 Tenses Acak", "Film, musik, olahraga, dan waktu luang", emptyList()),
        LessonTheme(10, "Restoran & Reservasi", "5 Tenses Acak", "Memesan tempat, menu, dan ulasan rasa", emptyList())
    )

    /**
     * Picks a different theme ID randomly so themes continuously rotate without repeating consecutively.
     */
    fun pickNextThemeId(currentThemeId: Int, themes: List<LessonTheme>, random: Random = Random.Default): Int {
        if (themes.size <= 1) return currentThemeId
        val candidates = themes.filter { it.id != currentThemeId }
        return candidates[random.nextInt(candidates.size)].id
    }

    /**
     * Builds a randomly shuffled 6-question set for the given theme & round:
     * - Exactly 1 Idiom (with Indonesian explanation)
     * - Exactly 1 Passive Voice question (strictly from the 5 tenses)
     * - 4 Active questions drawn randomly from the 5 English tenses
     */
    fun buildShuffledRound(
        themeId: Int,
        roundNumber: Int,
        random: Random = Random.Default
    ): List<ExerciseItem> {
        val idiom = idiomPool[random.nextInt(idiomPool.size)]
        val passive = passivePool[random.nextInt(passivePool.size)]

        // Pick 4 active items trying to maximize coverage across the 5 tenses
        val byTense = activePool.groupBy { it.tenseLabel }
        val shuffledTenses = ExerciseItem.FIVE_ENGLISH_TENSES.shuffled(random)
        val pickedActive = mutableListOf<ExerciseItem>()

        for (tense in shuffledTenses) {
            if (pickedActive.size >= 4) break
            // Avoid repeating the passive question's tense if possible so the round spans more of the 5 tenses
            if (tense == passive.tenseLabel && pickedActive.size < 4 && shuffledTenses.size > 4) continue
            val group = byTense[tense]
            if (!group.isNullOrEmpty()) {
                pickedActive.add(group[random.nextInt(group.size)])
            }
        }
        // Fill up to 4 if needed
        if (pickedActive.size < 4) {
            val remaining = activePool.filter { item -> pickedActive.none { it.id == item.id } }.shuffled(random)
            pickedActive.addAll(remaining.take(4 - pickedActive.size))
        }

        return (pickedActive + passive + idiom)
            .shuffled(random)
            .mapIndexed { idx, item ->
                item.copy(
                    id = "r${roundNumber}_t${themeId}_q${idx + 1}_${item.id}",
                    themeId = themeId
                )
            }
    }
}
