# Contained List Demo - Nested RecyclerView

Ứng dụng Android demo minh họa cấu trúc UI danh sách lồng nhau (Nested RecyclerView) tương tự Google Play Store.

## Mô tả

Ứng dụng này được xây dựng để demo cách triển khai giao diện danh sách lồng nhau - một RecyclerView dọc chứa nhiều categories, mỗi category lại chứa một RecyclerView ngang để hiển thị danh sách apps. Đây là pattern UI phổ biến được sử dụng trong các ứng dụng như Google Play Store, Netflix, Spotify, v.v.

## Cấu trúc UI

### 1. Layout Hierarchy

```
MainActivity
└── activity_main.xml
    ├── Top Bar (LinearLayout)
    │   ├── App Icon
    │   ├── Title
    │   ├── Search Icon
    │   └── Profile Icon
    ├── Tab Layout (HorizontalScrollView)
    │   └── Tabs: For you, Top charts, Other devices, Kids
    └── Categories RecyclerView (Vertical)
        └── item_category.xml (Multiple items)
            ├── Category Header
            │   ├── Subtitle (Sponsored, etc.)
            │   └── Title
            └── Apps RecyclerView (Horizontal)
                └── item_app.xml (Multiple items)
                    ├── App Icon (colored View)
                    ├── App Name
                    ├── Category
                    └── Rating & Size
```

### 2. RecyclerView Lồng nhau

#### RecyclerView Chính (Vertical)
- **Location**: `activity_main.xml`
- **ID**: `categoriesRecyclerView`
- **Orientation**: Vertical (LinearLayoutManager)
- **Purpose**: Hiển thị danh sách các category sections
- **Adapter**: `CategoryAdapter`

#### RecyclerView Con (Horizontal)
- **Location**: `item_category.xml`
- **ID**: `appsRecyclerView`
- **Orientation**: Horizontal (LinearLayoutManager)
- **Purpose**: Hiển thị danh sách apps trong mỗi category
- **Adapter**: `AppAdapter`

## Cấu trúc Code

### Models
```kotlin
data class AppItem(
    val name: String,
    val category: String,
    val rating: Float,
    val size: String,
    val iconColor: Int
)

data class CategorySection(
    val title: String,
    val subtitle: String,
    val apps: List<AppItem>
)
```

### Adapters

#### CategoryAdapter
- Quản lý RecyclerView dọc
- Tạo và bind các category sections
- Khởi tạo AppAdapter cho mỗi horizontal RecyclerView
- Tối ưu performance với:
  - `setHasFixedSize(true)`
  - `setItemViewCacheSize(20)`

#### AppAdapter
- Quản lý RecyclerView ngang
- Hiển thị thông tin chi tiết của từng app
- Sử dụng ViewBinding để truy cập views

### Layouts

#### activity_main.xml
- Container chính của ứng dụng
- Sử dụng ConstraintLayout
- Chứa Top Bar, Tab Layout và Categories RecyclerView

#### item_category.xml
- Layout cho mỗi category section
- Chứa header (title + subtitle) và horizontal RecyclerView
- Background trắng với margin bottom để tạo spacing

#### item_app.xml
- Layout cho mỗi app item
- Kích thước cố định: 280dp width
- Hiển thị icon, tên app, category, rating và size

## Thiết kế UI

### Color Scheme
- **Background**: `#F5F5F5` (Light gray)
- **Card Background**: White
- **Primary Text**: `#000000` (Black)
- **Secondary Text**: `#666666` (Gray)
- **Selected Tab**: `#1976D2` (Blue)
- **Rating Star**: `#FFA000` (Amber)

### Typography
- **Category Title**: 18sp, Bold
- **Category Subtitle**: 12sp, Regular
- **App Name**: 14sp, Bold
- **App Category**: 12sp, Regular
- **App Info**: 12sp, Regular

### Spacing
- **Horizontal Padding**: 16dp
- **Vertical Padding**: 8-16dp
- **Item Margin**: 12dp
- **Card Margin**: 8dp

## Tính năng Kỹ thuật

### ViewBinding
```kotlin
buildFeatures {
    viewBinding = true
}
```
- Truy cập views an toàn và compile-time checked
- Loại bỏ `findViewById()`
- Tăng hiệu suất và giảm boilerplate code

### Performance Optimization
```kotlin
// CategoryAdapter
appsRecyclerView.setHasFixedSize(true)
appsRecyclerView.setItemViewCacheSize(20)

// MainActivity
categoriesRecyclerView.setHasFixedSize(true)
```

### RecyclerView Configuration
- **clipToPadding**: `false` - Cho phép padding mà không clip content
- **Nested Scrolling**: Tự động xử lý bởi RecyclerView
- **Item View Type**: Single view type cho mỗi adapter

## Sample Data

Ứng dụng bao gồm 9 categories với tổng cộng 48 apps:

1. **Suggested for you** (Sponsored) - 5 apps
2. **Recommended for you** - 6 apps
3. **Top free games** - 7 apps
4. **New & updated apps** - 6 apps
5. **Boost your productivity** - 6 apps
6. **Capture every moment** - 5 apps
7. **Stay healthy** - 5 apps
8. **Shop the latest** - 5 apps
9. **Learn something new** - 6 apps

## Use Cases

Pattern này phù hợp cho:
- App stores (Google Play, App Store)
- Video streaming platforms (Netflix, Disney+)
- Music streaming (Spotify, Apple Music)
- E-commerce (Amazon, Shopee)
- Content discovery apps
- News and media apps

## Yêu cầu Hệ thống

- **Min SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 36
- **Compile SDK**: 36
- **Kotlin**: 2.0.21
- **Android Gradle Plugin**: 8.13.1

## Dependencies

```kotlin
implementation("androidx.core:core-ktx:1.17.0")
implementation("androidx.appcompat:appcompat:1.7.1")
implementation("com.google.android.material:material:1.13.0")
implementation("androidx.constraintlayout:constraintlayout:2.2.0")
implementation("androidx.recyclerview:recyclerview:1.4.0")
```

