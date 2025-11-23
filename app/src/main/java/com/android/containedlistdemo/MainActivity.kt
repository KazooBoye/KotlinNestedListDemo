package com.android.containedlistdemo

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.containedlistdemo.adapters.CategoryAdapter
import com.android.containedlistdemo.databinding.ActivityMainBinding
import com.android.containedlistdemo.models.AppItem
import com.android.containedlistdemo.models.CategorySection

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val categories = createSampleData()

        binding.categoriesRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = CategoryAdapter(categories)
            setHasFixedSize(true)
        }
    }

    private fun createSampleData(): List<CategorySection> {
        return listOf(
            // Sponsored Section (giống Play Store)
            CategorySection(
                title = "Suggested for you",
                subtitle = "Sponsored",
                apps = listOf(
                    AppItem(
                        name = "Mech Assemble: Zombie Swarm",
                        category = "Action • Role Playing • Roguelike • Zombie",
                        rating = 4.8f,
                        size = "624 MB",
                        iconColor = Color.parseColor("#8B4513")
                    ),
                    AppItem(
                        name = "MU: Hồng Hoà Đạo",
                        category = "Role Playing",
                        rating = 4.8f,
                        size = "339 MB",
                        iconColor = Color.parseColor("#8B0000")
                    ),
                    AppItem(
                        name = "War Inc: Rising",
                        category = "Strategy • Tower defense",
                        rating = 4.9f,
                        size = "231 MB",
                        iconColor = Color.parseColor("#4169E1")
                    ),
                    AppItem(
                        name = "Shadow Fight 4",
                        category = "Action • Fighting",
                        rating = 4.7f,
                        size = "445 MB",
                        iconColor = Color.parseColor("#2C3E50")
                    ),
                    AppItem(
                        name = "Dragon City",
                        category = "Casual • Simulation",
                        rating = 4.6f,
                        size = "167 MB",
                        iconColor = Color.parseColor("#E74C3C")
                    )
                )
            ),

            // Recommended Section
            CategorySection(
                title = "Recommended for you",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Suno - AI Music & Songs",
                        category = "Music & Audio",
                        rating = 4.6f,
                        size = "45 MB",
                        iconColor = Color.parseColor("#FF6B35")
                    ),
                    AppItem(
                        name = "Claude by Anthropic",
                        category = "Productivity",
                        rating = 4.7f,
                        size = "28 MB",
                        iconColor = Color.parseColor("#CC8B65")
                    ),
                    AppItem(
                        name = "DramaBox - Short Dramas",
                        category = "Entertainment",
                        rating = 4.5f,
                        size = "95 MB",
                        iconColor = Color.parseColor("#FF1744")
                    ),
                    AppItem(
                        name = "Pixel Studio",
                        category = "Art & Design",
                        rating = 4.8f,
                        size = "67 MB",
                        iconColor = Color.parseColor("#9C27B0")
                    ),
                    AppItem(
                        name = "Canva: Design, Photo & Video",
                        category = "Art & Design",
                        rating = 4.7f,
                        size = "134 MB",
                        iconColor = Color.parseColor("#00C4CC")
                    ),
                    AppItem(
                        name = "ChatGPT",
                        category = "Productivity",
                        rating = 4.6f,
                        size = "52 MB",
                        iconColor = Color.parseColor("#10A37F")
                    )
                )
            ),

            // Top Games Section
            CategorySection(
                title = "Top free games",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Mobile Legends: Bang Bang",
                        category = "Action • MOBA",
                        rating = 4.3f,
                        size = "1.2 GB",
                        iconColor = Color.parseColor("#1565C0")
                    ),
                    AppItem(
                        name = "Subway Surfers",
                        category = "Arcade • Casual",
                        rating = 4.6f,
                        size = "156 MB",
                        iconColor = Color.parseColor("#00BFA5")
                    ),
                    AppItem(
                        name = "Clash of Clans",
                        category = "Strategy",
                        rating = 4.5f,
                        size = "234 MB",
                        iconColor = Color.parseColor("#FF9800")
                    ),
                    AppItem(
                        name = "Among Us",
                        category = "Casual • Multiplayer",
                        rating = 4.1f,
                        size = "89 MB",
                        iconColor = Color.parseColor("#E53935")
                    ),
                    AppItem(
                        name = "Roblox",
                        category = "Adventure • Sandbox",
                        rating = 4.4f,
                        size = "178 MB",
                        iconColor = Color.parseColor("#000000")
                    ),
                    AppItem(
                        name = "PUBG Mobile",
                        category = "Action • Battle Royale",
                        rating = 4.2f,
                        size = "1.8 GB",
                        iconColor = Color.parseColor("#FFA000")
                    ),
                    AppItem(
                        name = "Candy Crush Saga",
                        category = "Puzzle • Casual",
                        rating = 4.5f,
                        size = "145 MB",
                        iconColor = Color.parseColor("#FF69B4")
                    )
                )
            ),

            // New & Updated Section
            CategorySection(
                title = "New & updated apps",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Instagram",
                        category = "Social",
                        rating = 4.4f,
                        size = "178 MB",
                        iconColor = Color.parseColor("#E1306C")
                    ),
                    AppItem(
                        name = "TikTok",
                        category = "Entertainment",
                        rating = 4.5f,
                        size = "156 MB",
                        iconColor = Color.parseColor("#000000")
                    ),
                    AppItem(
                        name = "Spotify",
                        category = "Music & Audio",
                        rating = 4.6f,
                        size = "92 MB",
                        iconColor = Color.parseColor("#1DB954")
                    ),
                    AppItem(
                        name = "Netflix",
                        category = "Entertainment",
                        rating = 4.3f,
                        size = "145 MB",
                        iconColor = Color.parseColor("#E50914")
                    ),
                    AppItem(
                        name = "WhatsApp",
                        category = "Communication",
                        rating = 4.5f,
                        size = "67 MB",
                        iconColor = Color.parseColor("#25D366")
                    ),
                    AppItem(
                        name = "YouTube",
                        category = "Video Players & Editors",
                        rating = 4.4f,
                        size = "123 MB",
                        iconColor = Color.parseColor("#FF0000")
                    )
                )
            ),

            // Productivity Apps
            CategorySection(
                title = "Boost your productivity",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Microsoft Office",
                        category = "Productivity",
                        rating = 4.5f,
                        size = "234 MB",
                        iconColor = Color.parseColor("#D83B01")
                    ),
                    AppItem(
                        name = "Google Drive",
                        category = "Productivity",
                        rating = 4.4f,
                        size = "87 MB",
                        iconColor = Color.parseColor("#4285F4")
                    ),
                    AppItem(
                        name = "Notion",
                        category = "Productivity",
                        rating = 4.7f,
                        size = "112 MB",
                        iconColor = Color.parseColor("#000000")
                    ),
                    AppItem(
                        name = "Trello",
                        category = "Productivity",
                        rating = 4.6f,
                        size = "78 MB",
                        iconColor = Color.parseColor("#0079BF")
                    ),
                    AppItem(
                        name = "Evernote",
                        category = "Productivity",
                        rating = 4.4f,
                        size = "95 MB",
                        iconColor = Color.parseColor("#00A82D")
                    ),
                    AppItem(
                        name = "Microsoft Teams",
                        category = "Business",
                        rating = 4.3f,
                        size = "156 MB",
                        iconColor = Color.parseColor("#6264A7")
                    )
                )
            ),

            // Photography & Video
            CategorySection(
                title = "Capture every moment",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Adobe Lightroom",
                        category = "Photography",
                        rating = 4.5f,
                        size = "245 MB",
                        iconColor = Color.parseColor("#31A8FF")
                    ),
                    AppItem(
                        name = "VSCO",
                        category = "Photography",
                        rating = 4.4f,
                        size = "167 MB",
                        iconColor = Color.parseColor("#000000")
                    ),
                    AppItem(
                        name = "CapCut",
                        category = "Video Players & Editors",
                        rating = 4.7f,
                        size = "189 MB",
                        iconColor = Color.parseColor("#000000")
                    ),
                    AppItem(
                        name = "Snapseed",
                        category = "Photography",
                        rating = 4.6f,
                        size = "34 MB",
                        iconColor = Color.parseColor("#4285F4")
                    ),
                    AppItem(
                        name = "InShot",
                        category = "Video Players & Editors",
                        rating = 4.5f,
                        size = "78 MB",
                        iconColor = Color.parseColor("#FF6B6B")
                    )
                )
            ),

            // Health & Fitness
            CategorySection(
                title = "Stay healthy",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Strava",
                        category = "Health & Fitness",
                        rating = 4.5f,
                        size = "123 MB",
                        iconColor = Color.parseColor("#FC4C02")
                    ),
                    AppItem(
                        name = "MyFitnessPal",
                        category = "Health & Fitness",
                        rating = 4.4f,
                        size = "89 MB",
                        iconColor = Color.parseColor("#0072C6")
                    ),
                    AppItem(
                        name = "Headspace",
                        category = "Health & Fitness",
                        rating = 4.6f,
                        size = "67 MB",
                        iconColor = Color.parseColor("#FF6B35")
                    ),
                    AppItem(
                        name = "Nike Training Club",
                        category = "Health & Fitness",
                        rating = 4.7f,
                        size = "145 MB",
                        iconColor = Color.parseColor("#111111")
                    ),
                    AppItem(
                        name = "Calm",
                        category = "Health & Fitness",
                        rating = 4.5f,
                        size = "78 MB",
                        iconColor = Color.parseColor("#2E5266")
                    )
                )
            ),

            // Shopping
            CategorySection(
                title = "Shop the latest",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Amazon Shopping",
                        category = "Shopping",
                        rating = 4.5f,
                        size = "178 MB",
                        iconColor = Color.parseColor("#FF9900")
                    ),
                    AppItem(
                        name = "Shopee",
                        category = "Shopping",
                        rating = 4.6f,
                        size = "134 MB",
                        iconColor = Color.parseColor("#EE4D2D")
                    ),
                    AppItem(
                        name = "Lazada",
                        category = "Shopping",
                        rating = 4.4f,
                        size = "123 MB",
                        iconColor = Color.parseColor("#0F056B")
                    ),
                    AppItem(
                        name = "AliExpress",
                        category = "Shopping",
                        rating = 4.3f,
                        size = "145 MB",
                        iconColor = Color.parseColor("#E62E2D")
                    ),
                    AppItem(
                        name = "eBay",
                        category = "Shopping",
                        rating = 4.4f,
                        size = "98 MB",
                        iconColor = Color.parseColor("#E53238")
                    )
                )
            ),

            // Education
            CategorySection(
                title = "Learn something new",
                subtitle = "",
                apps = listOf(
                    AppItem(
                        name = "Duolingo",
                        category = "Education",
                        rating = 4.7f,
                        size = "89 MB",
                        iconColor = Color.parseColor("#58CC02")
                    ),
                    AppItem(
                        name = "Khan Academy",
                        category = "Education",
                        rating = 4.6f,
                        size = "67 MB",
                        iconColor = Color.parseColor("#14BF96")
                    ),
                    AppItem(
                        name = "Coursera",
                        category = "Education",
                        rating = 4.5f,
                        size = "112 MB",
                        iconColor = Color.parseColor("#0056D2")
                    ),
                    AppItem(
                        name = "Udemy",
                        category = "Education",
                        rating = 4.6f,
                        size = "95 MB",
                        iconColor = Color.parseColor("#A435F0")
                    ),
                    AppItem(
                        name = "Google Classroom",
                        category = "Education",
                        rating = 4.4f,
                        size = "78 MB",
                        iconColor = Color.parseColor("#0F9D58")
                    ),
                    AppItem(
                        name = "Photomath",
                        category = "Education",
                        rating = 4.7f,
                        size = "45 MB",
                        iconColor = Color.parseColor("#1E88E5")
                    )
                )
            )
        )
    }
}
