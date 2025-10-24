# responsisatupemmob
H1D023040 - Responsi 1 Pemrograman Mobile Shift F

Alur Data Proyek Angers SCO (MVVM Detail) 

Proyek ini memisahkan tanggung jawab menjadi tiga lapisan utama: Model (Data), View (UI), dan ViewModel (Logic), yang memastikan aplikasi dapat mengambil dan menyajikan data klub secara dinamis dan andal.

**Fase 1: Inisiasi dan Panggilan Asinkron**

Aktivasi ViewModel: Ketika aplikasi berhasil launch dan MainActivity (View) memuat MainDashboardFragment, inisiasi TeamViewModel terjadi melalui delegasi properti (by viewModels()). Di blok init ViewModel, fungsi fetchTeamData() langsung dieksekusi.
Status Loading: ViewModel segera mengatur _isLoading LiveData menjadi true, yang diamati oleh Fragments (seperti TeamSquadFragment) untuk menampilkan ProgressBar. ViewModel juga me-reset _errorMessage.
Panggilan Retrofit/Coroutines: Proses pengambilan data dimulai di background menggunakan Kotlin Coroutines (viewModelScope.launch) untuk menghindari pemblokiran main thread (UI). ViewModel memanggil RetrofitClient.api.getTeamData().
Otentikasi API: Panggilan ini menggunakan RetrofitClient dan FootballApiService, yang secara otomatis menyisipkan API Key (54a3371515ed4fd3aa5c63c6a178bbec) ke dalam header HTTP sebagai X-Auth-Token. Ini merupakan metode otentikasi yang diwajibkan oleh football-data.org.

**Fase 2: Pengambilan dan Strukturisasi Data (Model Layer)**

Respons JSON: Server API merespons permintaan dengan payload JSON yang berisi seluruh detail Angers SCO.
Parsing Data Model: Retrofit menggunakan Gson Converter untuk menguraikan JSON tersebut menjadi data class Kotlin yang telah didefinisikan:
TeamResponse.kt: Model utama yang menampung profil klub dan properti penting seperti coach (objek terpisah untuk pelatih) dan list squad (daftar pemain).
Coach.kt dan Squad.kt: Model yang lebih detail untuk data pelatih dan pemain.
Pembaruan LiveData: Setelah konversi berhasil, TeamViewModel memperbarui _teamData LiveData dengan objek TeamResponse. Jika terjadi kesalahan HTTP (misalnya token tidak valid) atau kesalahan jaringan (try-catch), _errorMessage LiveData diisi dengan detail error.

**Fase 3: Penyajian dan Logika UI (View Layer)**

Penyajian Dashboard (Home Screen):
MainDashboardFragment mengamati teamData.
Nama tim (it.name) diisi ke TextView banner.
Logo klub (it.crest) dimuat secara dinamis dari URL API menggunakan Coil.
Teks sejarah singkat dan profil (gabungan data API dan teks statis) ditampilkan di CardView.
Logika Head Coach (Wajib API Data):
Ketika Card "Head Coach" diklik, MainActivity mengganti container dengan HeadCoachFragment.
Fragment ini mengamati teamData dan mengambil objek team.coach.
Data nama, tanggal lahir, dan kebangsaan pelatih (Alexandre Dujeux) yang diambil dari API disajikan ke TextView di dalam CardView. Foto pelatih dimuat secara lokal melalui app:srcCompat di XML.

Logika Team Squad dan Pewarnaan Wajib:
Ketika Card "Team Squad" diklik, TeamSquadFragment dimuat.
Fragment ini melakukan filtering data dengan memproses daftar squad untuk mengecualikan staff atau pelatih yang mungkin ada.
Data pemain yang telah difilter disalurkan ke PlayerAdapter.
Pewarnaan Wajib: Di dalam PlayerAdapter.kt, fungsi onBindViewHolder mengevaluasi properti player.position (misalnya, Goalkeeper, Centre-Back, Offence). Berdasarkan kategori posisi tersebut, CardView setiap pemain diberi warna latar belakang yang sesuai — Kuning untuk Kiper, Biru untuk Defender, Hijau untuk Midfielder, dan Merah untuk Forward.

Interaksi Detail: Click listener di PlayerAdapter memicu fungsi showPlayerDetails() di Fragment yang menampilkan popup AlertDialog berisi seluruh detail pemain.

note : yang di dashboard awal aku manfaatin json  "crest": "https://crests.football-data.org/532.png", tapi ikon pake gambar sendiri

Video Demo


https://github.com/user-attachments/assets/a1b13d24-4b87-44c8-80bf-e695c74b18b6


