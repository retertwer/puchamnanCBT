package com.kiip.premium.app

import android.graphics.Bitmap
import java.text.DateFormat
import java.util.Date
import android.app.Activity
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import java.io.File
import java.io.FileOutputStream
import android.util.Log
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.PermissionRequest
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.LocalActivityResultRegistryOwner
import androidx.activity.result.ActivityResultRegistryOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.LifecycleOwner
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items as lazyRowItems
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.guava.await
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.google.firebase.vertexai.vertexAI
import com.google.firebase.vertexai.type.content
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfig
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.takeOrElse
import com.kiip.premium.app.ui.theme.MyApplicationQuiz2Theme
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import android.widget.VideoView
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColorInt
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.border
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Badge
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.TabRow
import androidx.compose.material3.Tab
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.InfiniteTransition
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import android.content.res.Configuration
import android.content.ContextWrapper
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.zIndex
import android.webkit.JavascriptInterface
import android.speech.tts.TextToSpeech
import java.util.Locale as JavaLocale
import android.graphics.ImageDecoder
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.RecognitionListener
import androidx.core.content.FileProvider
import android.graphics.BitmapFactory
import android.graphics.Matrix
import androidx.exifinterface.media.ExifInterface
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException

import com.github.barteksc.pdfviewer.PDFView
import com.github.barteksc.pdfviewer.util.FitPolicy
import com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asComposePath
import java.io.ByteArrayOutputStream
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.TransformOrigin
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.korean.KoreanTextRecognizerOptions
import android.net.Uri
import com.google.mlkit.vision.barcode.BarcodeScanner
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import androidx.camera.core.ImageProxy
import androidx.camera.view.PreviewView
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import java.util.concurrent.Executors

data class ChatMessage(val text: String, val isUser: Boolean, val image: Bitmap? = null)

@Composable fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    Column(Modifier.padding(top = 20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
            Box(Modifier
                .size(12.dp, 2.dp)
                .background(MaterialTheme.colorScheme.primary))
            Spacer(Modifier.width(8.dp))
            Text(
                title.uppercase(), 
                style = MaterialTheme.typography.labelLarge, 
                color = MaterialTheme.colorScheme.primary, 
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
        }
        Card(
            Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(), 
            colors = CardDefaults.cardColors(
                containerColor = if (isDark) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f)
            ),
            shape = RoundedCornerShape(12.dp), 
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
        ) { Column(content = content) }
    }
}


@Composable fun SettingSwitchItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier
        .fillMaxWidth()
        .padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary); Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) { 
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) 
        }
        Switch(checked, onCheckedChange)
    }
}



@Composable fun SettingClickItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    Row(Modifier
        .fillMaxWidth()
        .clickable(onClick = onClick)
        .padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary); Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) { 
            Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) 
        }
        Icon(Icons.Default.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}



@Composable fun SettingDropdownItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, selected: String, options: List<String>, onSelect: (String) -> Unit) {
    var exp by remember { mutableStateOf(false) }
    Box {
        Row(Modifier
            .fillMaxWidth()
            .clickable { exp = true }
            .padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary); Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) { 
                Text(title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
                Text(selected, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) 
            }
            Icon(Icons.Default.ArrowDropDown, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        DropdownMenu(exp, { exp = false }) { options.forEach { DropdownMenuItem(text = { Text(it) }, onClick = { onSelect(it); exp = false }) } }
    }
}



@Composable fun AttachmentItem(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier
        .clickable(onClick = onClick)
        .padding(8.dp)) {
        Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.size(50.dp)) {
            Icon(icon, null, modifier = Modifier.padding(12.dp), tint = MaterialTheme.colorScheme.primary)
        }
        Spacer(Modifier.height(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}




@Composable fun SettingSliderItem(title: String, value: Float, range: ClosedFloatingPointRange<Float>, onValueChange: (Float) -> Unit) {
    Column(Modifier.padding(16.dp)) { 
        Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
        Slider(value, onValueChange, valueRange = range, modifier = Modifier.fillMaxWidth()) 
    }
}




fun isSameLangCode(code1: String, code2: String): Boolean {
    if (code1.equals(code2, ignoreCase = true)) return true
    val c1 = code1.lowercase()
    val c2 = code2.lowercase()
    val koreanSet = setOf("ko-kr", "kr-kr", "ko", "kr")
    if (c1 in koreanSet && c2 in koreanSet) return true
    val khmerSet = setOf("km-kh", "km", "kh")
    if (c1 in khmerSet && c2 in khmerSet) return true
    return c1.split("-")[0] == c2.split("-")[0]
}

data class AppSection(val id: Int, val title: String, val type: String, val extraUrl: String? = null, val isVisible: Boolean = true)
data class AppLanguage(val name: String, val code: String, val flag: String)

val SupportedLanguages = listOf(
    AppLanguage("Khmer", "km-KH", "🇰🇭"),
    AppLanguage("Korean", "ko-KR", "🇰🇷"),
    AppLanguage("English", "en-US", "🇺🇸")
)

val AllAppLanguages = listOf(
    AppLanguage("Khmer", "km-KH", "🇰🇭"),
    AppLanguage("Korean", "ko-KR", "🇰🇷"),
    AppLanguage("English", "en-US", "🇺🇸"),
    AppLanguage("Chinese", "zh-CN", "🇨🇳"),
    AppLanguage("Thai", "th-TH", "🇹🇭"),
    AppLanguage("Vietnamese", "vi-VN", "🇻🇳"),
    AppLanguage("Filipino", "fil-PH", "🇵🇭"),
    AppLanguage("Mongolian", "mn-MN", "🇲🇳"),
    AppLanguage("Indonesian", "id-ID", "🇮🇩"),
    AppLanguage("Japanese", "ja-JP", "🇯🇵"),
    AppLanguage("Burmese", "my-MM", "🇲🇲"),
    AppLanguage("Russian", "ru-RU", "🇷🇺"),
    AppLanguage("Uzbek", "uz-UZ", "🇺🇿"),
    AppLanguage("Nepalese", "ne-NP", "🇳🇵"),
    AppLanguage("Bengali", "bn-BD", "🇧🇩"),
    AppLanguage("Sri Lankan", "si-LK", "🇱🇰")
)
data class Lesson(val id: Int, val title: String, val url: String, val response: String = "", val isRemote: Boolean = false, var isDownloaded: Boolean = false, val docPath: String = "")
data class RelatedQuiz(val title: String, val url: String, val aiPrompt: String? = null, val response: String? = null, val id: String? = null)
data class QuizLevel(val levelName: String, val levelNumber: String, val color: Color, val id: Int = 0)
data class PdfBook(val title: String, val fileName: String, val color: Color, val downloadUrl: String? = null, val url: String? = null)
data class AppNotification(val id: Int, val title: String, val message: String, val time: String)
data class RecentActivity(val title: String, val status: String, val time: String)
data class CommunityMessage(val id: String = "", val text: String = "", val senderId: String = "", val senderName: String = "", val timestamp: Long = System.currentTimeMillis())
data class PrivateMessage(val id: String = "", val text: String = "", val senderId: String = "", val timestamp: Long = System.currentTimeMillis(), val type: String = "TEXT", val mediaUrl: String? = null)
data class PrivateChat(val chatId: String = "", val participantIds: List<String> = listOf(), val lastMessage: String = "", val lastMessageTime: Long = 0, val lastSenderId: String = "", val otherUserName: String = "")
data class GroupChat(val groupId: String = "", val groupName: String = "", val members: List<String> = listOf(), val lastMessage: String = "", val lastMessageTime: Long = 0)
data class FriendRequest(val id: String = "", val fromId: String = "", val fromName: String = "", val toId: String = "", val status: String = "PENDING", val timestamp: Long = System.currentTimeMillis())
data class Friend(val uid: String = "", val studentId: String = "")
data class TutorChatSession(val id: String = System.currentTimeMillis().toString(), val title: String, val messages: List<ChatMessage>, val timestamp: Long = System.currentTimeMillis(), val isPinned: Boolean = false)

/**
 * SpeakingScenario: គ្រោងសន្ទនាសម្រាប់ហាត់និយាយ (Thread)
 */
data class SpeakingScenario(
    val id: String,
    val title: String,
    val description: String,
    val initialMessage: String,
    val systemPrompt: String,
    val imageRes: Int? = null,
    val imageUrl: String? = null,
    val hints: List<String> = emptyList()
)


// មុខងារជំនួយសម្រាប់បង្វិលរូបភាពឱ្យត្រឹមត្រូវតាមទូរស័ព្ទ
fun rotateImage(source: Bitmap, angle: Float): Bitmap {
    val matrix = Matrix()
    matrix.postRotate(angle)
    return Bitmap.createBitmap(source, 0, 0, source.width, source.height, matrix, true)
}

fun Context.imageProxyToBitmap(imageProxy: androidx.camera.core.ImageProxy): Bitmap {
    val rotationDegrees = imageProxy.imageInfo.rotationDegrees
    val bitmap = try {
        val planeProxy = imageProxy.planes[0]
        val buffer = planeProxy.buffer
        val pixelStride = planeProxy.pixelStride
        val rowStride = planeProxy.rowStride
        val rowPadding = rowStride - pixelStride * imageProxy.width
        
        val b = Bitmap.createBitmap(imageProxy.width + rowPadding / pixelStride, imageProxy.height, Bitmap.Config.ARGB_8888)
        b.copyPixelsFromBuffer(buffer)
        
        // កាត់យកតែទំហំដែលត្រូវ
        val cropped = Bitmap.createBitmap(b, 0, 0, imageProxy.width, imageProxy.height)
        b.recycle()
        cropped
    } catch (e: Exception) {
        Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
    }
    
    return if (rotationDegrees != 0) rotateImage(bitmap, rotationDegrees.toFloat()) else bitmap
}

fun Context.findActivity(): Activity? {
    var context = this
    while (context is ContextWrapper) {
        if (context is Activity) return context
        context = context.baseContext
    }
    return null
}

object FirebaseHelper {
    private val db by lazy { Firebase.firestore }
    private val storage by lazy { Firebase.storage }

    // Upload File (Image, Voice, Doc)
    fun uploadMedia(context: Context, uri: android.net.Uri, folder: String, onDone: (String?) -> Unit) {
        val ref = storage.reference.child("$folder/${System.currentTimeMillis()}")
        
        // ឆែកមើលថាជាប្រភេទរូបភាពមែនទេ?
        val type = context.contentResolver.getType(uri)
        if (type?.startsWith("image/") == true) {
            try {
                // បើជាររូបភាព យើងបង្វិលវាឱ្យត្រូវសិន ចាំ Upload ដើម្បីកុំឱ្យផ្ដេក
                val inputStream = context.contentResolver.openInputStream(uri)
                val bitmap = android.graphics.BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                
                if (bitmap != null) {
                    val exInputStream = context.contentResolver.openInputStream(uri)
                    val ei = exInputStream?.let { ExifInterface(it) }
                    val orientation = ei?.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED) ?: ExifInterface.ORIENTATION_UNDEFINED
                    exInputStream?.close()
                    
                    val rotatedBitmap = when (orientation) {
                        ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(bitmap, 90f)
                        ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(bitmap, 180f)
                        ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(bitmap, 270f)
                        else -> bitmap
                    }
                    
                    val baos = java.io.ByteArrayOutputStream()
                    rotatedBitmap.compress(Bitmap.CompressFormat.JPEG, 85, baos)
                    val data = baos.toByteArray()
                    ref.putBytes(data).addOnSuccessListener { ref.downloadUrl.addOnSuccessListener { onDone(it.toString()) } }.addOnFailureListener { onDone(null) }
                    return
                }
            } catch (e: Exception) {
                Log.e("FirebaseHelper", "Upload rotation error: ${e.message}")
            }
        }
        
        // បើមិនមែនរូបភាព ឬបរាជ័យ ប្រើវិធីធម្មតា
        ref.putFile(uri).addOnSuccessListener { ref.downloadUrl.addOnSuccessListener { onDone(it.toString()) } }.addOnFailureListener { onDone(null) }
    }

    // Create Group
    fun createGroup(name: String, members: List<String>) {
        val ref = db.collection("groups").document()
        ref.set(GroupChat(ref.id, name, members))
    }

    // Fetch Speaking Scenarios from Firestore
    fun fetchSpeakingScenarios(onDone: (List<SpeakingScenario>) -> Unit) {
        db.collection("speaking_scenarios").orderBy("id").get().addOnSuccessListener { res ->
            val list = res.mapNotNull { d ->
                SpeakingScenario(
                    id = d.getString("id") ?: "",
                    title = d.getString("title") ?: "",
                    description = d.getString("description") ?: "",
                    initialMessage = d.getString("initialMessage") ?: "",
                    systemPrompt = d.getString("systemPrompt") ?: "",
                    imageUrl = d.getString("imageUrl"),
                    hints = d.get("hints") as? List<String> ?: emptyList()
                )
            }
            onDone(list)
        }.addOnFailureListener { onDone(emptyList()) }
    }
    fun fetchAppSections(onS: (List<AppSection>) -> Unit) { db.collection("home_sections").orderBy("id").get().addOnSuccessListener { res -> onS(res.mapNotNull { d -> try { if (!(d.getBoolean("isVisible") ?: true)) null else AppSection(d.get("id")?.toString()?.toIntOrNull() ?: 0, d.getString("title") ?: "", d.getString("type") ?: "", d.getString("extraUrl"), true) } catch (e: Exception) { null } }) } }
    fun fetchPdfBooks(onS: (List<PdfBook>) -> Unit) { db.collection("pdf_books").get().addOnSuccessListener { res -> onS(res.mapNotNull { d -> try { if (!(d.getBoolean("isVisible") ?: true)) null else PdfBook(d.getString("title") ?: "", d.getString("fileName") ?: "", Color((d.getString("color") ?: "#9C27B0").toColorInt()), d.getString("downloadUrl"), d.getString("url")) } catch (e: Exception) { null } }) } }
    fun fetchRelatedQuizzes(p: String, onS: (List<RelatedQuiz>) -> Unit) { 
        if (p.isBlank()) return onS(emptyList())
        db.document(p).collection("related_quizzes").get().addOnSuccessListener { res -> 
            onS(res.mapNotNull { d -> 
                val ai = d.getString("aiPrompt")
                RelatedQuiz(
                    d.getString("title") ?: (if (ai != null) "AI Quiz" else "Quiz"), 
                    d.getString("url") ?: "", 
                    ai, 
                    d.getString("response"),
                    d.id
                ) 
            }) 
        } 
    }
    fun deletePinnedQuiz(docPath: String, quizId: String, onD: (Boolean) -> Unit) {
        db.document(docPath).collection("related_quizzes").document(quizId).delete()
            .addOnSuccessListener { onD(true) }
            .addOnFailureListener { onD(false) }
    }
    fun pinQuizToLesson(docPath: String, quiz: GeneratedQuiz, onD: (Boolean, String?) -> Unit) {
        if (docPath.isBlank()) return onD(false, "Invalid path")
        val data = mapOf(
            "title" to "Admin Pin ${DateFormat.getTimeInstance(DateFormat.SHORT).format(Date())}",
            "response" to quiz.response,
            "url" to "",
            "aiPrompt" to quiz.prompt,
            "timestamp" to System.currentTimeMillis()
        )
        db.document(docPath).collection("related_quizzes").add(data)
            .addOnSuccessListener { onD(true, null) }
            .addOnFailureListener { onD(false, it.localizedMessage) }
    }
    fun saveQuizToLesson(docPath: String, quiz: GeneratedQuiz, onD: (Boolean, String?) -> Unit) {
        val u = FirebaseAuth.getInstance().currentUser ?: return onD(false, "Login first")
        val data = mapOf(
            "title" to "AI ${DateFormat.getTimeInstance(DateFormat.SHORT).format(Date())}",
            "response" to quiz.response, 
            "url" to "", 
            "docPath" to docPath, 
            "timestamp" to System.currentTimeMillis()
        )
        db.collection("users").document(u.uid).collection("lesson_quizzes").add(data)
            .addOnSuccessListener { onD(true, null) }
            .addOnFailureListener { onD(false, it.localizedMessage) }
    }
    fun fetchUserLessonQuizzes(uid: String, docPath: String, onS: (List<RelatedQuiz>) -> Unit) {
        db.collection("users").document(uid).collection("lesson_quizzes").whereEqualTo("docPath", docPath).get().addOnSuccessListener { res -> onS(res.map { d -> RelatedQuiz(d.getString("title") ?: "AI Quiz", "", null, d.getString("response"), d.id) }) }.addOnFailureListener { onS(emptyList()) }
    }
    fun deleteUserLessonQuiz(uid: String, quizId: String, onD: (Boolean) -> Unit) {
        db.collection("users").document(uid).collection("lesson_quizzes").document(quizId).delete().addOnSuccessListener { onD(true) }.addOnFailureListener { onD(false) }
    }
    private fun normalizeDigits(s: String): String {
        return s.map { c ->
            when (c) {
                '០' -> '0'; '១' -> '1'; '២' -> '2'; '៣' -> '3'; '៤' -> '4'
                '៥' -> '5'; '៦' -> '6'; '៧' -> '7'; '៨' -> '8'; '៩' -> '9'
                else -> c
            }
        }.joinToString("")
    }

    private fun extractLessonNumberFromTitle(title: String): Int {
        val norm = normalizeDigits(title)
        val regex = Regex("""(?:មេរៀនទី|មេរៀន|lesson|제)\s*(\d+)""", RegexOption.IGNORE_CASE)
        val match = regex.find(norm)
        if (match != null) {
            val num = match.groupValues[1].toIntOrNull()
            if (num != null) return num
        }
        val digits = norm.filter { it.isDigit() }
        return digits.toIntOrNull() ?: 0
    }

    private fun isWrongLevelContent(title: String, currentLevelNum: String): Boolean {
        val normTitle = normalizeDigits(title)
        
        val allLevels = listOf("1", "2", "3", "4", "5")
        for (lvl in allLevels) {
            if (lvl != currentLevelNum) {
                val patterns = listOf(
                    "កម្រិត $lvl",
                    "កម្រិត$lvl",
                    "level $lvl",
                    "level$lvl",
                    "단계 $lvl",
                    "단계$lvl"
                )
                for (p in patterns) {
                    if (normTitle.contains(p, ignoreCase = true)) {
                        return true
                    }
                }
            }
        }
        return false
    }

    fun fetchLessons(ctx: Context, lvl: String, onS: (List<Lesson>) -> Unit) {
        val numStr = normalizeDigits(lvl).filter { it.isDigit() }
        if (numStr.isEmpty()) return onS(emptyList())
        
        // ១. ទាញយកមេរៀនពី Collection Group "lessons" (មេរៀនទូទៅ)
        db.collectionGroup("lessons").get().addOnSuccessListener { globalRes ->
            val globalLessons = globalRes.mapNotNull { d ->
                try {
                    val docIdRaw = normalizeDigits(d.get("id")?.toString() ?: "")
                    val docLevelRaw = normalizeDigits(d.get("level")?.toString() ?: "").filter { it.isDigit() }
                    val docPathNormalized = normalizeDigits(d.reference.path)
                    
                    val pathMatches = docPathNormalized.contains("study_levels/$numStr/")
                    val idMatches = docIdRaw.startsWith(numStr) || docIdRaw.startsWith("$numStr-")
                    val levelMatches = docLevelRaw == numStr
                    
                    val isMatch = pathMatches || idMatches || levelMatches
                    
                    if (isMatch) {
                        val u = d.getString("url") ?: d.getString("link") ?: ""
                        val r = d.getString("response") ?: ""
                        val t = d.getString("title") ?: d.getString("name") ?: "Lesson"
                        
                        if (isWrongLevelContent(t, numStr)) return@mapNotNull null
                        
                        val idFromTitle = extractLessonNumberFromTitle(t)
                        val rawFieldId = d.get("id")?.toString()?.let { normalizeDigits(it).filter { c -> c.isDigit() }.toIntOrNull() } ?: 0
                        val idRaw = if (idFromTitle > 0) idFromTitle else rawFieldId
                        
                        if (u.isEmpty() && r.isEmpty()) null
                        else Lesson(idRaw, t, u, r, true, File(ctx.filesDir, "q_${u.hashCode()}.html").exists(), d.reference.path)
                    } else null
                } catch (e: Exception) { null }
            }.distinctBy { it.title.trim() }

            // ២. ឆែកមើលក្នុង study_levels ក្រែងលោមានមេរៀនក្នុង Sub-collection ផ្ទាល់ (ករណីចាស់)
            db.collection("study_levels").get().addOnSuccessListener { levels ->
                val levelDoc = levels.documents.find { 
                    normalizeDigits(it.id) == numStr || 
                    normalizeDigits(it.get("id")?.toString() ?: "") == numStr || 
                    normalizeDigits(it.getString("levelName") ?: "").filter { c -> c.isDigit() } == numStr
                }

                if (levelDoc != null) {
                    levelDoc.reference.collection("lessons").get().addOnSuccessListener { subRes ->
                        val subLessons = subRes.mapNotNull { d ->
                            try {
                                val docIdRaw = normalizeDigits(d.get("id")?.toString() ?: "")
                                val docLevelRaw = normalizeDigits(d.get("level")?.toString() ?: "").filter { it.isDigit() }
                                val docPathNormalized = normalizeDigits(d.reference.path)
                                
                                val pathMatches = docPathNormalized.contains("study_levels/$numStr/")
                                val idMatches = docIdRaw.startsWith(numStr) || docIdRaw.startsWith("$numStr-")
                                val levelMatches = docLevelRaw == numStr
                                
                                val isMatch = pathMatches || idMatches || levelMatches
                                
                                if (isMatch) {
                                    val u = d.getString("url") ?: d.getString("link") ?: ""
                                    val r = d.getString("response") ?: ""
                                    val t = d.getString("title") ?: d.getString("name") ?: "Lesson"
                                    
                                    if (isWrongLevelContent(t, numStr)) return@mapNotNull null
                                    
                                    val idFromTitle = extractLessonNumberFromTitle(t)
                                    val rawFieldId = d.get("id")?.toString()?.let { normalizeDigits(it).filter { c -> c.isDigit() }.toIntOrNull() } ?: 0
                                    val idRaw = if (idFromTitle > 0) idFromTitle else rawFieldId
                                    
                                    if (u.isEmpty() && r.isEmpty()) null
                                    else Lesson(idRaw, t, u, r, true, File(ctx.filesDir, "q_${u.hashCode()}.html").exists(), d.reference.path)
                                } else null
                            } catch (e: Exception) { null }
                        }
                        
                        // បញ្ចូលគ្នា និងដកទិន្នន័យជាន់គ្នា ផ្អែកលើ Title
                        val allLessons = (globalLessons + subLessons)
                            .distinctBy { it.title.trim() }
                            .sortedBy { if (it.id > 0) it.id else Int.MAX_VALUE }
                        onS(allLessons)
                    }.addOnFailureListener { 
                        onS(globalLessons.distinctBy { it.title.trim() }.sortedBy { if (it.id > 0) it.id else Int.MAX_VALUE }) 
                    }
                } else {
                    onS(globalLessons.distinctBy { it.title.trim() }.sortedBy { if (it.id > 0) it.id else Int.MAX_VALUE })
                }
            }.addOnFailureListener { 
                onS(globalLessons.distinctBy { it.title.trim() }.sortedBy { if (it.id > 0) it.id else Int.MAX_VALUE }) 
            }
        }.addOnFailureListener { onS(emptyList()) }
    }

    fun fetchHomeLessons(onS: (List<PdfBook>) -> Unit) { db.collection("home_lessons").get().addOnSuccessListener { res -> onS(res.mapNotNull { d -> try { if (!(d.getBoolean("isVisible") ?: true)) null else PdfBook(d.getString("title") ?: "", d.getString("fileName") ?: "", Color((d.getString("color") ?: "#9C27B0").toColorInt()), d.getString("downloadUrl"), d.getString("url")) } catch (e: Exception) { null } }) } }
    fun fetchStudyLevels(onS: (List<QuizLevel>) -> Unit) { 
        db.collection("study_levels").get().addOnSuccessListener { res -> 
            onS(res.mapNotNull { d -> 
                try { 
                    if (!(d.getBoolean("isVisible") ?: true)) null 
                    else {
                        // ព្យាយាមយក ID ពី field id បើគ្មាន យកពី ID របស់ Document ផ្ទាល់
                        val idRaw = d.get("id")?.toString()?.substringBefore(".")?.toIntOrNull() 
                                    ?: d.id.filter { it.isDigit() }.toIntOrNull() 
                                    ?: 0
                        QuizLevel(d.getString("levelName") ?: "", d.getString("levelNumber") ?: "", Color((d.getString("color") ?: "#4CAF50").toColorInt()), idRaw) 
                    }
                } catch (e: Exception) { null } 
            }.sortedBy { it.id }) 
        } 
    }
    fun fetchAppConfig(onS: (Boolean, Boolean, Boolean, Boolean, Boolean, List<String>, List<String>, List<String>, String?, String?, Map<String, String>) -> Unit) { 
        db.collection("app_config").document("ai_settings").get().addOnSuccessListener { d -> 
            try { 
                val isAiEnabled = d.getBoolean("isAiEnabled") ?: true
                val isStatsEnabled = d.getBoolean("isStatsEnabled") ?: true
                val isProfileEnabled = d.getBoolean("isProfileEnabled") ?: true
                val isBackgroundEnabled = d.getBoolean("isBackgroundEnabled") ?: true
                val isThemeEnabled = d.getBoolean("isThemeEnabled") ?: true
                
                // ១. ទាញយកបញ្ជី AI Models (Boolean)
                val enabledModels = mutableListOf<String>()
                AiModelType.entries.forEach { if (d.getBoolean(it.name) == true) enabledModels.add(it.name) }
                
                // ២. ទាញយកបញ្ជី Keys (Boolean)
                val enabledKeys = mutableListOf<String>()
                AiKeyType.entries.forEach { if (d.getBoolean("KEY_${it.name}") == true) enabledKeys.add(it.name) }

                // ៣. ទាញយកបញ្ជី Systems (Boolean) - ប្រើ SYS_LEGACY, SYS_VERTEX
                val enabledSystems = mutableListOf<String>()
                AiSystemType.entries.forEach { if (d.getBoolean("SYS_${it.name}") == true) enabledSystems.add(it.name) }
                
                // ៤. ទាញយក Key នីមួយៗផ្ទាល់
                val keysMap = mutableMapOf<String, String>()
                val keyNames = listOf(
                    "GEMINI_KEY_1", "GEMINI_KEY_2", "GEMINI_KEY_3", "GEMINI_KEY_4",
                    "GITHUB_TOKEN", "DEEPSEEK_V3_DEMO_KEY", "LLAMA4_KEY", "LLAMA3_3_KEY",
                    "PHI4_KEY", "PHI4_REASONING_KEY", "GPT4_1_NANO_KEY", "OPENAI_KEY",
                    "DEEPSEEK_KEY", "CLAUDE_KEY"
                )
                keyNames.forEach { name ->
                    d.getString(name)?.let { if (it.isNotBlank()) keysMap[name] = it }
                }
                onS(isAiEnabled, isStatsEnabled, isProfileEnabled, isBackgroundEnabled, isThemeEnabled, enabledModels, enabledKeys, enabledSystems, d.getString("backgroundStyle"), d.getString("themeType"), keysMap) 
            } catch (e: Exception) { 
                onS(true, true, true, true, true, listOf(), listOf(), listOf(), null, null, emptyMap()) 
            } 
        } 
    }
    fun fetchUserStats(uid: String, onS: (Map<String, Any>) -> Unit) { db.collection("user_stats").document(uid).get().addOnSuccessListener { d -> onS(d.data ?: emptyMap()) } }
    fun fetchUserData(uid: String, onS: (Map<String, Any>) -> Unit) { db.collection("users").document(uid).get().addOnSuccessListener { d -> onS(d.data ?: emptyMap()) } }
    fun searchUserByStudentId(sid: String, onS: (List<Map<String, Any>>) -> Unit) { 
        db.collection("users")
            .orderBy("studentId")
            .startAt(sid)
            .endAt(sid + "\uf8ff")
            .get()
            .addOnSuccessListener { res -> onS(res.map { it.data.plus("uid" to it.id) }) } 
    }
    fun sendCommunityMessage(m: CommunityMessage, onD: (Boolean) -> Unit) { db.collection("community_messages").add(m).addOnSuccessListener { onD(true) }.addOnFailureListener { onD(false) } }
    fun listenToCommunityMessages(onU: (List<CommunityMessage>) -> Unit): com.google.firebase.firestore.ListenerRegistration { return db.collection("community_messages").orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING).limit(50).addSnapshotListener { s, _ -> s?.let { onU(it.toObjects(CommunityMessage::class.java)) } } }
    fun getPrivateChatId(u1: String, u2: String) = if (u1 < u2) "${u1}_${u2}" else "${u2}_${u1}"
    fun sendFriendRequest(fromId: String, fromName: String, toId: String) {
        val ref = db.collection("friend_requests").document()
        ref.set(FriendRequest(ref.id, fromId, fromName, toId))
    }
    fun listenToFriendRequests(uid: String, onU: (List<FriendRequest>) -> Unit): com.google.firebase.firestore.ListenerRegistration {
        return db.collection("friend_requests").whereEqualTo("toId", uid).whereEqualTo("status", "PENDING").addSnapshotListener { s, _ -> s?.let { onU(it.toObjects(FriendRequest::class.java)) } }
    }
    fun respondToFriendRequest(reqId: String, accept: Boolean, fromId: String, toId: String, fromName: String, toName: String) {
        val status = if (accept) "ACCEPTED" else "REJECTED"
        db.collection("friend_requests").document(reqId).update("status", status).addOnSuccessListener {
            if (accept) {
                db.collection("users").document(toId).collection("friends").document(fromId).set(mapOf("uid" to fromId, "studentId" to fromName))
                db.collection("users").document(fromId).collection("friends").document(toId).set(mapOf("uid" to toId, "studentId" to toName))
            }
        }
    }
    fun listenToFriends(uid: String, onU: (List<Friend>) -> Unit): com.google.firebase.firestore.ListenerRegistration {
        return db.collection("users").document(uid).collection("friends").addSnapshotListener { s, _ -> s?.let { onU(it.toObjects(Friend::class.java)) } }
    }
    fun cancelFriendRequest(reqId: String) { db.collection("friend_requests").document(reqId).delete() }
    fun sendPrivateMessage(cid: String, m: PrivateMessage, pids: List<String>) { val ref = db.collection("private_chats").document(cid); db.runTransaction { t -> t.set(ref.collection("messages").document(), m); t.set(ref, mapOf("chatId" to cid, "participantIds" to pids, "lastMessage" to m.text, "lastMessageTime" to m.timestamp, "lastSenderId" to m.senderId), com.google.firebase.firestore.SetOptions.merge()) } }
    fun listenToPrivateMessages(cid: String, onU: (List<PrivateMessage>) -> Unit): com.google.firebase.firestore.ListenerRegistration { return db.collection("private_chats").document(cid).collection("messages").orderBy("timestamp", com.google.firebase.firestore.Query.Direction.ASCENDING).addSnapshotListener { s, _ -> s?.let { onU(it.toObjects(PrivateMessage::class.java)) } } }
    fun listenToUserPrivateChats(uid: String, onU: (List<PrivateChat>?, String?) -> Unit): com.google.firebase.firestore.ListenerRegistration { return db.collection("private_chats").whereArrayContains("participantIds", uid).orderBy("lastMessageTime", com.google.firebase.firestore.Query.Direction.DESCENDING).addSnapshotListener { s, e -> if (e != null) onU(null, e.localizedMessage) else s?.let { onU(it.toObjects(PrivateChat::class.java), null) } } }
    fun uploadQuizToCloud(q: GeneratedQuiz, onD: (Boolean, String?) -> Unit) { 
        val u = FirebaseAuth.getInstance().currentUser ?: return onD(false, "Login first")
        if (q.response.isBlank()) return onD(false, "Response is empty")
        val id = "q_${q.timestamp}"
        
        val data = mapOf(
            "id" to id,
            "uid" to u.uid,
            "response" to q.response,
            "model" to q.modelName,
            "timestamp" to q.timestamp,
            "isSaved" to true
        )
        
        db.collection("users").document(u.uid).collection("saved_quizzes").document(id)
            .set(data)
            .addOnSuccessListener { onD(true, null) }
            .addOnFailureListener { onD(false, it.localizedMessage) }
    }
    
    fun fetchSavedQuizzes(uid: String, onS: (List<GeneratedQuiz>) -> Unit) {
        db.collection("users").document(uid).collection("saved_quizzes")
            .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { res ->
                onS(res.mapNotNull { d ->
                    try {
                        GeneratedQuiz(
                            d.getString("prompt") ?: "",
                            d.getString("response") ?: "",
                            d.getString("model") ?: "",
                            d.getLong("timestamp") ?: 0L,
                            true
                        )
                    } catch (e: Exception) { null }
                })
            }
            .addOnFailureListener { onS(emptyList()) }
    }

    // Share / Replace Translation to Cloud (For Admins)
    fun publishPageTranslation(bookTitle: String, langCode: String, pageIndex: Int, bitmap: Bitmap) {
        val sanitizedTitle = bookTitle.replace(" ", "_").replace(".", "_")
        val folder = "shared_translations/$sanitizedTitle/$langCode"
        val refParen = storage.reference.child("$folder/page ($pageIndex).jpg")
        val refUnderscore = storage.reference.child("$folder/page_$pageIndex.jpg")
        
        Log.d("FirebaseHelper", "Starting upload to: ${refParen.path}")
        
        val baos = java.io.ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, baos)
        val data = baos.toByteArray()
        
        refParen.putBytes(data).addOnSuccessListener {
            refUnderscore.putBytes(data)
            Log.d("FirebaseHelper", "Upload success: ${refParen.path}")
            db.collection("shared_translations").document(sanitizedTitle)
                .collection(langCode).document("page_$pageIndex")
                .set(mapOf("lastUpdated" to System.currentTimeMillis()))
            markLangAsAvailable(bookTitle, langCode)
        }.addOnFailureListener { e ->
            Log.e("FirebaseHelper", "Upload failed for ${refParen.path}: ${e.message}")
        }
    }

    // Check if cloud translations exist for a book
    fun fetchAvailableCloudLangs(bookTitle: String, onDone: (List<String>) -> Unit) {
        val sanitizedTitle = bookTitle.replace(" ", "_").replace(".", "_")
        db.collection("shared_translations").document(sanitizedTitle)
            .collection("config").document("languages")
            .get().addOnSuccessListener { d -> 
                val langs = d.get("available") as? List<String> ?: emptyList()
                onDone(langs) 
            }.addOnFailureListener { onDone(emptyList()) }
    }
    
    fun markLangAsAvailable(bookTitle: String, langCode: String) {
        val sanitizedTitle = bookTitle.replace(" ", "_").replace(".", "_")
        val doc = db.collection("shared_translations").document(sanitizedTitle)
            .collection("config").document("languages")
        doc.get().addOnSuccessListener { d ->
            val currentLangs = if (d.exists()) {
                (d.get("available") as? List<String>) ?: emptyList()
            } else {
                emptyList()
            }
            
            if (!currentLangs.contains(langCode)) {
                val newLangs = currentLangs + langCode
                doc.set(mapOf("available" to newLangs))
                    .addOnSuccessListener { Log.d("FirebaseHelper", "Marked $langCode as available for $sanitizedTitle") }
                    .addOnFailureListener { e -> Log.e("FirebaseHelper", "Failed to mark lang: ${e.message}") }
            }
        }
    }

    fun generateCloudPageUrl(bookFolder: String, langCode: String, pageNumber: Int): String {
        val sanitizedFolder = bookFolder.replace(" ", "_").replace(".", "_")
        val path = "shared_translations/$sanitizedFolder/$langCode/page ($pageNumber).jpg"
        val encodedPath = path.replace("/", "%2F").replace(" ", "%20")
        return "https://firebasestorage.googleapis.com/v0/b/myapplicationquiz2.firebasestorage.app/o/$encodedPath?alt=media"
    }

    private val bookPathPatterns = java.util.concurrent.ConcurrentHashMap<String, Triple<String, String, String>>()

    suspend fun downloadDirectHttpToFile(url: String, targetFile: File): Boolean = withContext(Dispatchers.IO) {
        try {
            val request = Request.Builder().url(url).build()
            val response = sharedClient.newCall(request).execute()
            if (response.isSuccessful) {
                val body = response.body ?: return@withContext false
                body.byteStream().use { input ->
                    FileOutputStream(targetFile).use { output ->
                        input.copyTo(output)
                    }
                }
                return@withContext targetFile.exists() && targetFile.length() > 0
            }
        } catch (e: Exception) { }
        return@withContext false
    }

    suspend fun downloadCloudPageFile(context: Context, bookTitle: String, langCode: String, pageIndex: Int, targetFile: File): Boolean {
        if (targetFile.exists() && targetFile.length() > 0) return true
        val sanitizedTitle = bookTitle.replace(" ", "_").replace(".", "_")

        // ១. ព្យាយាមទាញយកតាម Direct HTTP Media Link ជាមុន (Fast Direct HTTP Stream)
        val possibleLangCodes = when (langCode.lowercase()) {
            "ko-kr", "kr-kr", "ko", "kr" -> listOf("ko-KR", "kr-KR", "ko", "kr")
            "km-kh", "km", "kh" -> listOf("km-KH", "km", "kh")
            else -> listOf(langCode, langCode.split("-")[0])
        }.distinct()

        for (lCode in possibleLangCodes) {
            val directUrl = generateCloudPageUrl(sanitizedTitle, lCode, pageIndex + 1)
            if (downloadDirectHttpToFile(directUrl, targetFile)) return true
        }

        // ២. បើ Direct HTTP រកមិនឃើញ ទើបប្រើប្រាស់ Firebase Storage SDK ជា Fallback
        val patternKey = "$sanitizedTitle:$langCode"
        val cachedPattern = bookPathPatterns[patternKey]

        if (cachedPattern != null) {
            val (folder, lCode, nameFormat) = cachedPattern
            val name = when (nameFormat) {
                "P1_PAREN" -> "page (${pageIndex + 1}).jpg"
                "P1_UNDERSCORE" -> "page_${pageIndex + 1}.jpg"
                "P0_PAREN" -> "page ($pageIndex).jpg"
                else -> "page_$pageIndex.jpg"
            }
            val ref = storage.reference.child("shared_translations/$folder/$lCode/$name")
            try {
                ref.getFile(targetFile).await()
                if (targetFile.exists() && targetFile.length() > 0) return true
            } catch (e: Exception) {
                bookPathPatterns.remove(patternKey)
            }
        }

        val levelNum = bookTitle.filter { it.isDigit() }.ifEmpty { "0" }
        val isWorkBook = bookTitle.contains("Work", ignoreCase = true) || bookTitle.contains("WB", ignoreCase = true)

        val possibleFolders = listOf(
            sanitizedTitle,
            sanitizedTitle.lowercase(),
            if (isWorkBook) "Work_Book_Level_$levelNum" else "Study_Book_Level_$levelNum",
            if (isWorkBook) "work_book_level_$levelNum" else "study_book_level_$levelNum",
            if (isWorkBook) "wb_level_$levelNum" else "sb_level_$levelNum",
            if (isWorkBook) "WB_Level_$levelNum" else "SB_Level_$levelNum",
            "Level_$levelNum",
            "level_$levelNum"
        ).distinct()

        val sdkPossibleLangCodes = when (langCode.lowercase()) {
            "ko-kr", "kr-kr", "ko", "kr" -> listOf(langCode, "ko-KR", "kr-KR", "ko", "kr")
            "km-kh", "km", "kh" -> listOf(langCode, "km-KH", "km", "kh")
            "en-us", "en" -> listOf(langCode, "en-US", "en")
            else -> listOf(langCode, langCode.split("-")[0])
        }.distinct()

        val possibleNameSpecs = listOf(
            "page (${pageIndex + 1}).jpg" to "P1_PAREN", 
            "page_${pageIndex + 1}.jpg" to "P1_UNDERSCORE",
            "page ($pageIndex).jpg" to "P0_PAREN",
            "page_$pageIndex.jpg" to "P0_UNDERSCORE"
        )

        for (folder in possibleFolders) {
            for (lCode in sdkPossibleLangCodes) {
                for ((name, formatTag) in possibleNameSpecs) {
                    val ref = storage.reference.child("shared_translations/$folder/$lCode/$name")
                    try {
                        ref.getFile(targetFile).await()
                        if (targetFile.exists() && targetFile.length() > 0) {
                            bookPathPatterns[patternKey] = Triple(folder, lCode, formatTag)
                            return true
                        }
                    } catch (e: Exception) { }
                }
            }
        }
        return false
    }

    suspend fun downloadCloudPage(context: Context, bookTitle: String, langCode: String, pageIndex: Int): Bitmap? {
        val sanitizedTitle = bookTitle.replace(" ", "_").replace(".", "_")
        val cacheFolder = File(context.filesDir, "cloud_cache/$sanitizedTitle/$langCode")
        if (!cacheFolder.exists()) cacheFolder.mkdirs()
        val cacheFile = File(cacheFolder, "page_$pageIndex.jpg")

        val success = downloadCloudPageFile(context, bookTitle, langCode, pageIndex, cacheFile)
        return if (success && cacheFile.exists() && cacheFile.length() > 0) {
            BitmapFactory.decodeFile(cacheFile.absolutePath)
        } else null
    }

    private val sharedClient = OkHttpClient.Builder()
        .connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
        .build()

    // Engine v2.0 Memory Cache for Bitmaps
    private val imageCache = android.util.LruCache<String, Bitmap>(50)

    fun downloadPdf(ctx: Context, name: String, url: String, onP: (Float) -> Unit, onD: (File?, String?) -> Unit) { val f = File(ctx.cacheDir, name); if (f.exists() && f.length() > 0) return onD(f, null); sharedClient.newCall(Request.Builder().url(url.trim()).build()).enqueue(object : Callback { override fun onFailure(c: Call, e: IOException) = onD(null, e.localizedMessage); override fun onResponse(c: Call, r: Response) { if (!r.isSuccessful) return onD(null, "Err ${r.code}"); val b = r.body ?: return onD(null, "Empty"); try { val i = b.byteStream(); val o = FileOutputStream(f); val buf = ByteArray(64*1024); var n: Int; var tr: Long = 0; val total = b.contentLength(); while (i.read(buf).also { n = it } != -1) { o.write(buf, 0, n); tr += n; if (total > 0) onP(100f * tr / total) }; o.close(); i.close(); onD(f, null) } catch (e: Exception) { if (f.exists()) f.delete(); onD(null, e.localizedMessage) } } }) }
    fun downloadHtml(ctx: Context, url: String, onD: (String) -> Unit) { if (url.startsWith("file://")) return onD(url); val f = File(ctx.filesDir, "q_${url.hashCode()}.html"); if (f.exists()) return onD("file://${f.absolutePath}"); sharedClient.newCall(Request.Builder().url(url.trim()).build()).enqueue(object : Callback { override fun onFailure(c: Call, e: IOException) = onD(url); override fun onResponse(c: Call, r: Response) { try { f.writeText(r.body!!.string()); onD("file://${f.absolutePath}") } catch (e: Exception) { onD(url) } } }) }
    suspend fun downloadImageAsBitmap(url: String): Bitmap? = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
        imageCache.get(url)?.let { return@withContext it }
        try {
            val response = sharedClient.newCall(Request.Builder().url(url).build()).execute()
            if (response.isSuccessful) {
                response.body?.bytes()?.let { bytes ->
                    val bitmap = android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                    if (bitmap != null) {
                        // បន្ថែមការឆែក EXIF សម្រាប់រូបភាពពី URL ដើម្បីកុំឱ្យផ្ដេក
                        val inputStream = java.io.ByteArrayInputStream(bytes)
                        val ei = ExifInterface(inputStream)
                        val orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED)
                        val rotatedBitmap = when (orientation) {
                            ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(bitmap, 90f)
                            ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(bitmap, 180f)
                            ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(bitmap, 270f)
                            else -> bitmap
                        }
                        imageCache.put(url, rotatedBitmap)
                        return@withContext rotatedBitmap
                    }
                }
            }
            null
        } catch (e: Exception) { null }
    }

    fun saveBitmapToGallery(context: Context, bitmap: Bitmap, name: String) {
        val folderName = name.replace(" ", "_")
        val filename = "KIIP_${System.currentTimeMillis()}.jpg"
        try {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val contentValues = android.content.ContentValues().apply {
                    put(android.provider.MediaStore.MediaColumns.DISPLAY_NAME, filename)
                    put(android.provider.MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
                    put(android.provider.MediaStore.MediaColumns.RELATIVE_PATH, android.os.Environment.DIRECTORY_PICTURES + "/KIIP_Study/$folderName")
                    put(android.provider.MediaStore.MediaColumns.IS_PENDING, 1)
                }
                val imageUri = resolver.insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
                imageUri?.let { uri ->
                    resolver.openOutputStream(uri)?.use { 
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, it)
                    }
                    contentValues.clear()
                    contentValues.put(android.provider.MediaStore.MediaColumns.IS_PENDING, 0)
                    resolver.update(uri, contentValues, null, null)
                }
            } else {
                val imagesDir = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES).toString()
                val dir = File(imagesDir, "KIIP_Study/$folderName")
                if (!dir.exists()) dir.mkdirs()
                val image = File(dir, filename)
                java.io.FileOutputStream(image).use {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, it)
                }
                // Notify gallery about the new file for older Android versions
                android.media.MediaScannerConnection.scanFile(context, arrayOf(image.absolutePath), null, null)
            }
        } catch (e: Exception) {
            Log.e("FirebaseHelper", "Save to gallery error: ${e.message}")
        }
    }

    suspend fun downloadAndSaveAllToGallery(context: Context, urls: List<String>, bookName: String, onProgress: (Int, Int) -> Unit) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            urls.forEachIndexed { index, url ->
                // ១. ព្យាយាមរកមើលរូបភាពដែលបានបកប្រែក្នុងម៉ាស៊ីនជាមុនសិន
                // ឆែកទាំងឈ្មោះមាន _ និងគ្មាន _ ដើម្បីឱ្យប្រាកដថាស្វែងរកឃើញ
                val possibleNames = listOf(
                    "translated_${bookName}_$index.jpg",
                    "translated_${bookName.replace("_", " ")}_$index.jpg"
                )
                
                var bitmap: Bitmap? = null
                for (name in possibleNames) {
                    val file = File(context.filesDir, name)
                    if (file.exists()) {
                        try {
                            bitmap = android.graphics.BitmapFactory.decodeFile(file.absolutePath)
                            if (bitmap != null) break
                        } catch (e: Exception) { }
                    }
                }

                // ២. បើរកមិនឃើញរូបភាពបកប្រែក្នុងម៉ាស៊ីនទេ ទើបដោនឡូតរូបភាពដើម
                if (bitmap == null) {
                    bitmap = downloadImageAsBitmap(url)
                }

                if (bitmap != null) {
                    saveBitmapToGallery(context, bitmap, bookName)
                    kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                        onProgress(index + 1, urls.size)
                    }
                }
            }
        }
    }

    suspend fun downloadAllCloudPages(
        context: Context,
        bookTitle: String,
        langCode: String,
        pageCount: Int,
        isPausedCheck: () -> Boolean = { false },
        isCancelledCheck: () -> Boolean = { false },
        onProgress: (Int, Int) -> Unit
    ) = withContext(Dispatchers.IO) {
        val sanitizedTitle = bookTitle.replace(" ", "_").replace(".", "_")
        val cacheFolder = File(context.filesDir, "cloud_cache/$sanitizedTitle/$langCode")
        if (!cacheFolder.exists()) cacheFolder.mkdirs()

        val baseFolder = File(context.filesDir, "pre_translated/$sanitizedTitle/$langCode")
        if (!baseFolder.exists()) baseFolder.mkdirs()

        // ១. រកមើល និងកំណត់ Path Pattern ស្វ័យប្រវត្តិតាមរយៈទំព័រទី០ ឬទី១ ជាមុន
        try {
            downloadCloudPageFile(context, bookTitle, langCode, 0, File(cacheFolder, "page_0.jpg"))
                || downloadCloudPageFile(context, bookTitle, langCode, 1, File(cacheFolder, "page_1.jpg"))
        } catch (e: Exception) { }

        // ២. ទាញយកម្ដង ១ ទំព័រតាមលំដាប់ផ្ទាល់រលូន (Simple Pure Sequential Download - Zero Parallel Overhead)
        for (i in 0 until pageCount) {
            if (isCancelledCheck()) break

            while (isPausedCheck() && !isCancelledCheck()) {
                delay(200)
            }
            if (isCancelledCheck()) break

            try {
                val cacheFile = File(cacheFolder, "page_$i.jpg")
                val file = File(baseFolder, "page_$i.jpg")

                val success = if (cacheFile.exists() && cacheFile.length() > 0) {
                    true
                } else {
                    downloadCloudPageFile(context, bookTitle, langCode, i, cacheFile)
                }

                if (success && cacheFile.exists() && (!file.exists() || file.length() == 0L)) {
                    try {
                        cacheFile.copyTo(file, overwrite = true)
                    } catch (e: Exception) { }
                }
            } catch (e: Exception) {
                Log.e("FirebaseHelper", "Error page $i: ${e.message}")
            } finally {
                onProgress(i + 1, pageCount)
            }
        }
    }
}




/**
 * GlobalAudioManager: គ្រប់គ្រងសំឡេង និង WebView ទាំងអស់ក្នុងអេប ឱ្យឈប់ស្វ័យប្រវត្តិពេលចេញពីអេប
 */
object GlobalAudioManager {
    private val activeTtsBridges = java.util.Collections.synchronizedMap(java.util.WeakHashMap<TtsBridge, Boolean>())
    private val activeWebViews = java.util.Collections.synchronizedMap(java.util.WeakHashMap<WebView, Boolean>())

    fun registerTtsBridge(ttsBridge: TtsBridge) {
        activeTtsBridges[ttsBridge] = true
    }

    fun unregisterTtsBridge(ttsBridge: TtsBridge) {
        activeTtsBridges.remove(ttsBridge)
    }

    fun registerWebView(webView: WebView) {
        activeWebViews[webView] = true
    }

    fun unregisterWebView(webView: WebView) {
        activeWebViews.remove(webView)
    }

    fun stopAllAudio() {
        // ១. បញ្ឈប់គ្រប់ករណី TTS / MediaPlayer ក្នុង TtsBridge
        try {
            val bridges = activeTtsBridges.keys.toList()
            bridges.forEach { bridge ->
                try {
                    bridge?.stop()
                } catch (e: Exception) { }
            }
        } catch (e: Exception) { }

        // ២. បិទការតភ្ជាប់ Gemini Live កុំឱ្យបាញ់សំឡេងមក
        try {
            GeminiLiveHelper.disconnect()
        } catch (e: Exception) { }

        // ៣. បញ្ឈប់សំឡេង <audio>, <video>, និង SpeechSynthesis ក្នុងគ្រប់ WebView
        try {
            val webViews = activeWebViews.keys.toList()
            webViews.forEach { webView ->
                try {
                    webView?.evaluateJavascript("""
                        (function() {
                            if (window.speechSynthesis) {
                                window.speechSynthesis.cancel();
                            }
                            if (window.AndroidTTS) {
                                window.AndroidTTS.stop();
                            }
                            var audios = document.getElementsByTagName('audio');
                            for (var i = 0; i < audios.length; i++) {
                                audios[i].pause();
                                audios[i].currentTime = 0;
                            }
                            var videos = document.getElementsByTagName('video');
                            for (var j = 0; j < videos.length; j++) {
                                videos[j].pause();
                            }
                        })();
                    """.trimIndent(), null)
                    webView?.onPause()
                    webView?.pauseTimers()
                } catch (e: Exception) { }
            }
        } catch (e: Exception) { }
    }

    fun resumeWebViews() {
        try {
            val webViews = activeWebViews.keys.toList()
            webViews.forEach { webView ->
                try {
                    webView?.onResume()
                    webView?.resumeTimers()
                } catch (e: Exception) { }
            }
        } catch (e: Exception) { }
    }
}

/**
 * TtsBridge: ស្ពានតភ្ជាប់ពី WebView ទៅកាន់ Native Android TTS
 * ជួយឱ្យសំឡេងអានដើរ ១០០% ទោះបីជា WebView Engine មានបញ្ហាក៏ដោយ
 */
class TtsBridge(private val context: Context) {
    private var tts: TextToSpeech? = null
    private var isReady = false
    private val mediaPlayer = android.media.MediaPlayer()
    var isGoogleEnabled = true
    var isNativeEnabled = true
    var speechRate: Float = 1.0f
        private set
    private var currentSpeechId: Long = 0
    var onSpeechFinished: (() -> Unit)? = null
    
    // Limits for Google TTS (Google fails if text > 200 chars)
    private val CHUNK_LIMIT = 180

    init {
        GlobalAudioManager.registerTtsBridge(this)
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                isReady = true
                tts?.language = JavaLocale.KOREAN 
                
                tts?.setOnUtteranceProgressListener(object : android.speech.tts.UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        if (utteranceId?.startsWith("tts_") == true) {
                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                onSpeechFinished?.invoke()
                            }
                        }
                    }
                    override fun onError(utteranceId: String?) {
                        Log.e("TtsBridge", "TTS Error: $utteranceId")
                    }
                })
            }
        }
        
        // Setup MediaPlayer with modern AudioAttributes
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            mediaPlayer.setAudioAttributes(
                android.media.AudioAttributes.Builder()
                    .setUsage(android.media.AudioAttributes.USAGE_MEDIA)
                    .setContentType(android.media.AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
        } else {
            mediaPlayer.setAudioStreamType(android.media.AudioManager.STREAM_MUSIC)
        }

        mediaPlayer.setOnErrorListener { mp, what, extra ->
            Log.e("TtsBridge", "MediaPlayer error: $what, $extra")
            mp.reset()
            true
        }
        
        mediaPlayer.setOnCompletionListener {
            onSpeechFinished?.invoke()
        }
    }

    @JavascriptInterface
    fun setSpeechRate(rate: Float) {
        this.speechRate = rate
        try { tts?.setSpeechRate(rate) } catch (e: Exception) {}
    }

    @JavascriptInterface
    fun stop() {
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            performStop()
        }
    }

    private fun performStop() {
        currentSpeechId++ // Invalidate old async tasks
        try {
            if (mediaPlayer.isPlaying) {
                mediaPlayer.stop()
            }
            mediaPlayer.reset()
        } catch (e: Exception) {
            // បង្កើត MediaPlayer ថ្មីបើវាគាំងខ្លាំង
            try { mediaPlayer.reset() } catch (ex: Exception) {}
        }
        try {
            tts?.stop()
        } catch (e: Exception) {}
    }
    
    @JavascriptInterface
    fun speak(text: String, lang: String) {
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            Log.d("TtsBridge", "speak: $lang - $text")
            processSpeak(text, lang)
        }
    }

    @JavascriptInterface
    fun speak(text: String) {
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            processSpeak(text, "ko-KR")
        }
    }

    private fun processSpeak(text: String, lang: String) {
        if (text.isBlank()) return
        
        performStop()
        val speechId = currentSpeechId
        
        // Clean text (remove formatting symbols like asterisks, markdown, brackets)
        val cleanText = text
            .replace(Regex("\\[\\s*_{3,}\\s*\\]"), " ")
            .replace(Regex("_{3,}"), " ")
            .replace(Regex("\\.{4,}"), " ")
            .replace("*", "")
            .replace("។", " ")
            .replace("#", " ")
            .replace(Regex("\\s+"), " ")
            .trim()

        if (cleanText.isBlank()) return

        // 1. Split by Language
        val langSegments = splitTextByLanguage(cleanText, lang)
        
        // 2. Further split long segments into chunks (Fix for Google TTS limit)
        val finalQueue = mutableListOf<Pair<String, String>>()
        for (seg in langSegments) {
            if (seg.first.length > CHUNK_LIMIT) {
                val chunks = chunkText(seg.first, CHUNK_LIMIT)
                chunks.forEach { finalQueue.add(it to seg.second) }
            } else {
                finalQueue.add(seg)
            }
        }

        if (finalQueue.isEmpty()) return
        playSegmentQueue(finalQueue, 0, speechId)
    }

    private fun chunkText(text: String, limit: Int): List<String> {
        val result = mutableListOf<String>()
        var current = text
        while (current.length > limit) {
            var splitIndex = current.lastIndexOf(' ', limit)
            if (splitIndex == -1) splitIndex = limit
            result.add(current.substring(0, splitIndex).trim())
            current = current.substring(splitIndex).trim()
        }
        if (current.isNotEmpty()) result.add(current)
        return result
    }

    private fun splitTextByLanguage(text: String, targetLang: String = "km-KH"): List<Pair<String, String>> {
        val result = mutableListOf<Pair<String, String>>()
        // បំបែកអត្ថបទជាផ្នែកៗតាមភាសា (Detect Korean, Khmer, English/Latin)
        val regex = Regex("([\\uAC00-\\uD7AF\\u1100-\\u11FF\\u3130-\\u318F]+|[\\u1780-\\u17FF]+|[a-zA-Z0-9\\s\\p{Punct}]+|[^\\uAC00-\\uD7AF\\u1100-\\u11FF\\u3130-\\u318F\\u1780-\\u17FF\\sa-zA-Z0-9\\p{Punct}]+)")
        val matches = regex.findAll(text)
        
        for (match in matches) {
            val part = match.value.trim()
            if (part.isEmpty()) continue
            
            val hasKorean = part.any { it.code in 0xAC00..0xD7AF || it.code in 0x1100..0x11FF || it.code in 0x3130..0x318F }
            val hasKhmer = part.any { it.code in 0x1780..0x17FF }
            val hasLatin = part.any { it in 'a'..'z' || it in 'A'..'Z' }
            val isNeutral = part.all { it.isDigit() || !it.isLetter() }
            
            val detectedLang = when {
                hasKorean -> "ko-KR"
                hasKhmer -> "km-KH"
                hasLatin -> "en-US"
                isNeutral && result.isNotEmpty() -> result.last().second
                else -> targetLang
            }
            
            if (result.isNotEmpty() && result.last().second == detectedLang) {
                val last = result.removeAt(result.size - 1)
                result.add("${last.first} $part" to detectedLang)
            } else {
                result.add(part to detectedLang)
            }
        }
        return result
    }

    private fun playSegmentQueue(segments: List<Pair<String, String>>, index: Int, speechId: Long) {
        if (index >= segments.size || speechId != currentSpeechId) {
            onSpeechFinished?.invoke()
            return
        }

        val (text, lang) = segments[index]
        
        if (isGoogleEnabled) {
            playGoogleTts(text, lang, speechId) {
                android.os.Handler(android.os.Looper.getMainLooper()).post {
                    playSegmentQueue(segments, index + 1, speechId)
                }
            }
        } else {
            playNativeTts(text, lang) {
                android.os.Handler(android.os.Looper.getMainLooper()).post {
                    playSegmentQueue(segments, index + 1, speechId)
                }
            }
        }
    }

    private fun playGoogleTts(text: String, lang: String, speechId: Long, onDone: (() -> Unit)? = null) {
        try {
            if (speechId != currentSpeechId) return
            
            mediaPlayer.reset()
            val tl = lang.split("-")[0]
            val encodedText = java.net.URLEncoder.encode(text, "UTF-8")
            val url = "https://translate.google.com/translate_tts?ie=UTF-8&client=gtx&tl=$tl&q=$encodedText"
            val headers = mapOf(
                "User-Agent" to "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36",
                "Referer" to "https://translate.google.com/"
            )
            mediaPlayer.setDataSource(context, android.net.Uri.parse(url), headers)
            
            mediaPlayer.setOnCompletionListener { 
                if (onDone != null) onDone() else onSpeechFinished?.invoke()
            }
            
            mediaPlayer.prepareAsync()
            mediaPlayer.setOnPreparedListener { mp ->
                if (speechId == currentSpeechId) {
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                        try {
                            val params = mp.playbackParams
                            params.speed = speechRate
                            mp.playbackParams = params
                        } catch (e: Exception) {}
                    }
                    mp.start()
                } else {
                    mp.reset()
                }
            }
            mediaPlayer.setOnErrorListener { mp, what, extra -> 
                Log.e("TtsBridge", "MediaPlayer Error: $what, $extra")
                mp.reset()
                if (speechId == currentSpeechId && isNativeEnabled) playNativeTts(text, lang, onDone)
                else onDone?.invoke()
                true
            }
        } catch (e: Exception) {
            Log.e("TtsBridge", "playGoogleTts exception: ${e.message}")
            if (speechId == currentSpeechId && isNativeEnabled) playNativeTts(text, lang, onDone)
            else onDone?.invoke()
        }
    }

    private fun playNativeTts(text: String, lang: String, onDone: (() -> Unit)? = null) {
        try {
            if (!isReady || tts == null) {
                onDone?.invoke()
                return
            }
            
            val parts = lang.split("-")
            val locale = if (parts.size > 1) JavaLocale(parts[0], parts[1]) else JavaLocale(parts[0])
            
            // Native TTS support check
            val availability = tts?.isLanguageAvailable(locale) ?: TextToSpeech.LANG_NOT_SUPPORTED
            if (availability < TextToSpeech.LANG_AVAILABLE) {
                // Fallback to English if Korean/Khmer is missing and we aren't using Google
                if (lang == "ko-KR") tts?.language = JavaLocale.KOREAN
                else tts?.language = JavaLocale.US
            } else {
                tts?.setLanguage(locale)
            }
            
            tts?.setSpeechRate(speechRate)
            val utteranceId = "tts_${System.currentTimeMillis()}"
            
            tts?.setOnUtteranceProgressListener(object : android.speech.tts.UtteranceProgressListener() {
                override fun onStart(id: String?) {}
                override fun onDone(id: String?) { if (id == utteranceId) onDone?.invoke() }
                override fun onError(id: String?) { if (id == utteranceId) onDone?.invoke() }
            })
            
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } catch (e: Exception) {
            onDone?.invoke()
        }
    }

    fun destroy() {
        GlobalAudioManager.unregisterTtsBridge(this)
        performStop()
        try {
            if (mediaPlayer.isPlaying) mediaPlayer.stop()
            mediaPlayer.release()
        } catch (e: Exception) {}
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (e: Exception) {}
    }
}




/**
 * បង្រួបបង្រួមការកំណត់ WebView គ្រប់កម្រិតឱ្យដើរប្រព័ន្ធតែមួយ
 */
fun WebView.configureAppWebView(
    ttsBridge: TtsBridge?,
    quizBridge: QuizResultBridge?,
    wvTextZoom: Int,
    wvDesktop: Boolean,
    wvHW: Boolean,
    htmlTtsEnabled: Boolean = true, // Keep for signature compatibility but we'll use global
    speechRate: Float = 1.0f
) {
    GlobalAudioManager.registerWebView(this)
    
    isFocusable = true
    isFocusableInTouchMode = true
    isClickable = true
    
    setOnTouchListener { v, event ->
        if (event.action == android.view.MotionEvent.ACTION_DOWN) {
            if (!v.hasFocus()) {
                v.requestFocus()
                v.requestFocusFromTouch()
            }
        }
        false
    }

    settings.apply {
        javaScriptEnabled = true
        domStorageEnabled = true
        databaseEnabled = true
        allowFileAccess = true
        allowContentAccess = true
        allowFileAccessFromFileURLs = true
        allowUniversalAccessFromFileURLs = true
        
        useWideViewPort = true
        loadWithOverviewMode = true
        setSupportZoom(true)
        builtInZoomControls = true
        displayZoomControls = false
        
        textZoom = wvTextZoom
        setSupportMultipleWindows(false)
        mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        
        if (wvDesktop) {
            userAgentString = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Safari/537.36"
        } else {
            userAgentString = "Mozilla/5.0 (Linux; Android 13; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Mobile Safari/537.36"
        }
    }
    
    if (wvHW) {
        setLayerType(android.view.View.LAYER_TYPE_HARDWARE, null)
    } else {
        setLayerType(android.view.View.LAYER_TYPE_SOFTWARE, null)
    }
    
    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
        settings.offscreenPreRaster = true
    }
    
    settings.cacheMode = android.webkit.WebSettings.LOAD_DEFAULT
    settings.mediaPlaybackRequiresUserGesture = false 
    android.webkit.CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)

    ttsBridge?.let { addJavascriptInterface(it, "AndroidTTS") }
    quizBridge?.let { addJavascriptInterface(it, "AndroidQuiz") }
    
    // Dynamic polyfill generator to ensure settings are always current on injection
    fun getPolyfill() = """
        (function() {
            window.isAndroidTtsEnabled = ${AiQuizStore.isHtmlTtsEnabled};
            window.speechRate = ${ttsBridge?.speechRate ?: 1.0f};
            
            // រក្សាទុក Native Speech API ដើមទុក (បើមាន)
            if (window.speechSynthesis && !window.speechSynthesis.isMock) {
                window.nativeSpeechSynthesis = window.speechSynthesis;
            }

            window.smartSpeak = function(text, lang, rate) {
                if (!text || text.trim() === '') return false;
                var tl = lang || 'ko-KR';
                
                if (window.AndroidTTS && window.isAndroidTtsEnabled) {
                    try {
                        var finalRate = rate || window.speechRate || 1.0;
                        window.AndroidTTS.setSpeechRate(parseFloat(finalRate));
                        window.AndroidTTS.speak(text, tl);
                        return true;
                    } catch(e) { console.error('Bridge Speak Error', e); }
                }
                return false;
            };

            // បង្កើត Mock Synthesis ដើម្បីបញ្ឆោត HTML ឱ្យមកប្រើ Bridge យើងវិញ
            var mockSpeechSynthesis = {
                isMock: true,
                speaking: false,
                pending: false,
                onvoiceschanged: null,
                speak: function(u) { 
                    var text = (typeof u === 'string') ? u : (u ? (u.text || '') : '');
                    var lang = (u && u.lang) ? u.lang : 'ko-KR';
                    var rate = (u && u.rate) ? u.rate : 1.0;
                    
                    if (!text || text.trim() === '') return;

                    if (window.smartSpeak(text, lang, rate)) {
                        this.speaking = true;
                        if (u && u.onstart) try { u.onstart(); } catch(e){}
                        setTimeout(() => { 
                            this.speaking = false;
                            if (u && u.onend) try { u.onend(); } catch(e){} 
                        }, Math.max(500, text.length * 80)); 
                        return;
                    }
                    
                    if (window.nativeSpeechSynthesis) {
                        try {
                            window.nativeSpeechSynthesis.speak(u);
                        } catch(e) { console.error('Native Speech Synthesis Error', e); }
                    } else {
                        var tlBase = lang.split('-')[0];
                        var url = "https://translate.google.com/translate_tts?ie=UTF-8&client=gtx&tl=" + tlBase + "&q=" + encodeURIComponent(text);
                        var audio = new Audio();
                        audio.src = url;
                        audio.playbackRate = rate || window.speechRate || 1.0;
                        audio.play().catch(function(e) { console.error('Audio play failed', e); });
                    }
                },
                cancel: function() { 
                    if(window.AndroidTTS) window.AndroidTTS.stop(); 
                    if(window.nativeSpeechSynthesis) window.nativeSpeechSynthesis.cancel();
                    this.speaking = false;
                },
                pause: function() { if(window.nativeSpeechSynthesis) window.nativeSpeechSynthesis.pause(); },
                resume: function() { if(window.nativeSpeechSynthesis) window.nativeSpeechSynthesis.resume(); },
                getVoices: function() { return window.nativeSpeechSynthesis ? window.nativeSpeechSynthesis.getVoices() : []; }
            };

            // ប្តូរ Constructor របស់ Utterance ឱ្យមកប្រើជាមួយ Mock យើងដែរ
            if (typeof window.SpeechSynthesisUtterance === 'undefined' || !window.SpeechSynthesisUtterance.isMock) {
                var OldUtterance = window.SpeechSynthesisUtterance;
                window.SpeechSynthesisUtterance = function(text) {
                    this.text = text || "";
                    this.lang = "ko-KR";
                    this.rate = 1.0;
                    this.pitch = 1.0;
                    this.volume = 1.0;
                    this.onstart = null;
                    this.onend = null;
                    this.onerror = null;
                };
                window.SpeechSynthesisUtterance.isMock = true;
            }

            if (typeof window.speechSynthesis === 'undefined' || !window.speechSynthesis.isMock) {
                window.speechSynthesis = mockSpeechSynthesis;
            }

            // Fix for HTML <select> dropdowns in Android WebView
            function fixSelectElements() {
                try {
                    var selects = document.querySelectorAll('select');
                    selects.forEach(function(sel) {
                        if (!sel.getAttribute('data-select-fixed')) {
                            sel.setAttribute('data-select-fixed', 'true');
                            sel.style.pointerEvents = 'auto';
                            sel.style.touchAction = 'manipulation';
                            sel.style.webkitUserSelect = 'auto';
                            sel.style.userSelect = 'auto';
                            sel.style.opacity = '1';
                            
                            sel.addEventListener('touchstart', function(e) {
                                e.stopPropagation();
                                sel.focus();
                            }, { passive: true });

                            sel.addEventListener('click', function(e) {
                                sel.focus();
                            });
                        }
                    });
                } catch(e) { console.error('Select Fix Error', e); }
            }

            if (document.readyState === 'loading') {
                document.addEventListener('DOMContentLoaded', fixSelectElements);
            } else {
                fixSelectElements();
            }
            setInterval(fixSelectElements, 1000);
        })();
    """.trimIndent()

    webChromeClient = object : WebChromeClient() {
        override fun onProgressChanged(view: WebView?, newProgress: Int) {
            super.onProgressChanged(view, newProgress)
            if (newProgress > 20) {
                view?.evaluateJavascript(getPolyfill(), null)
            }
        }
        override fun onJsAlert(view: WebView?, url: String?, message: String?, result: android.webkit.JsResult?): Boolean {
            android.app.AlertDialog.Builder(context).setMessage(message).setPositiveButton("OK") { _, _ -> result?.confirm() }.setCancelable(false).show()
            return true
        }
    }
    
    webViewClient = object : WebViewClient() {
        override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
            super.onPageStarted(view, url, favicon)
            view?.evaluateJavascript(getPolyfill(), null)
        }
        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)
            view?.evaluateJavascript(getPolyfill(), null)
        }
    }
}




/**
 * SmartSyncBridge: ស្ពានតភ្ជាប់រវាង WebView និង Kotlin សម្រាប់ចាប់លេខទំព័រស្វ័យប្រវត្តិ
 */
class SmartSyncBridge(private val onPageChange: (Int) -> Unit) {
    @JavascriptInterface
    fun updatePage(page: Int) {
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            onPageChange(page)
        }
    }
}




/**
 * QuizResultBridge: ស្ពានតភ្ជាប់លទ្ធផលប្រឡងពី WebView មកកាន់ Native Android
 * ជួយឱ្យអេបដឹងពីពិន្ទុដែលសិស្សធ្វើបានភ្លាមៗ
 */
class QuizResultBridge(private val context: Context, private val onResultReceived: (Int, Int, String) -> Unit) {
    @JavascriptInterface
    fun submitResult(score: Int, total: Int, lessonName: String) {
        android.os.Handler(android.os.Looper.getMainLooper()).post {
            onResultReceived(score, total, lessonName)
        }
    }
}




/**
 * Config: ផ្ទុកទិន្នន័យសម្ងាត់ និងការកំណត់ផ្សេងៗ
 * សម្គាល់៖ ក្នុងផលិតកម្មពិតប្រាកដ អ្នកគួរប្រើ BuildConfig ឬបំប្លែង Key ទាំងនេះជាមួយ ProGuard/DexGuard
 */
object AiConfig {
    var GEMINI_KEY_1 = "AQ.Ab8RN6IhELvfxXR_r90yEyxTEsQLegMuvT9baherhQARHKas5w"
    var GEMINI_KEY_2 = "AQ.Ab8RN6Lt0D9BHgAVcDHHnhrA45aVKzXROPiJgmS-otYBh8m9xw"
    var GEMINI_KEY_3 = "AQ.Ab8RN6IH229wEkq4qPeOghLhn8Ab2chqJHwEBQT_qqzjJWEkvg"
    var GEMINI_KEY_4 = "AQ.Ab8RN6JWC6MGvELQ0LA8aQivX_TG5oiiT3VtyOoq14L7qAayHw"
    var GITHUB_TOKEN = "11AXBDITI0KNf1I77j1R8w_C1u3BoNqfmuGIVxosfeCRHu8YTi9CPOZzxrTUY83R1TC6DBUEGUpmYhdBpE"
    var DEEPSEEK_V3_DEMO_KEY = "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"

    var LLAMA4_KEY = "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"
    var LLAMA3_3_KEY = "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"

    var PHI4_KEY = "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"
    var PHI4_REASONING_KEY = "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"
    var GPT4_1_NANO_KEY = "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"
    var OPENAI_KEY = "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"
    var DEEPSEEK_KEY = "sk-3cd25c000c7c4af58de7f675344d5b6c"
    var CLAUDE_KEY = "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"
    const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/"
}

/**
 * OpenAiHelper: មុខងារសម្រាប់ទាក់ទងជាមួយ Google Gemini API (តាមរយៈ HTTP)
 */
/**
 * GeminiLiveHelper: មុខងារសម្រាប់ទាក់ទងជាមួយ Gemini Multimodal Live API (WebSocket)
 * សម្រាប់បកប្រែសំឡេងក្នុងពេលជាក់ស្ដែង (Real-time Speech-to-Speech Translation)
 */
object GeminiLiveHelper {
    private val client = OkHttpClient()
    private var webSocket: WebSocket? = null
    private var audioTrack: android.media.AudioTrack? = null
    private var audioRecord: android.media.AudioRecord? = null
    private var isRecording = false

    fun connect(
        apiKey: String,
        targetLangCode: String,
        onText: (String) -> Unit,
        onStatus: (String) -> Unit
    ) {
        val model = "gemini-3.5-live-translate-preview"
        val url = "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=$apiKey"
        val request = Request.Builder().url(url).build()

        webSocket = client.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                onStatus("Connected")
                val setup = JSONObject().apply {
                    put("setup", JSONObject().apply {
                        put("model", "models/$model")
                        put("generationConfig", JSONObject().apply {
                            put("responseModalities", JSONArray().apply { put("AUDIO") })
                            put("inputAudioTranscription", JSONObject())
                            put("outputAudioTranscription", JSONObject())
                            put("translationConfig", JSONObject().apply {
                                put("targetLanguageCode", targetLangCode)
                                put("echoTargetLanguage", true)
                            })
                        })
                    })
                }
                webSocket.send(setup.toString())
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                try {
                    val json = JSONObject(text)
                    val serverContent = json.optJSONObject("serverContent") ?: return
                    
                    val inputTranscription = serverContent.optJSONObject("inputTranscription")
                    inputTranscription?.let { onText("In: ${it.optString("text")}") }
                    
                    val outputTranscription = serverContent.optJSONObject("outputTranscription")
                    outputTranscription?.let { onText("Out: ${it.optString("text")}") }
                    
                    val modelTurn = serverContent.optJSONObject("modelTurn")
                    val parts = modelTurn?.optJSONArray("parts")
                    if (parts != null) {
                        for (i in 0 until parts.length()) {
                            val part = parts.getJSONObject(i)
                            val inlineData = part.optJSONObject("inlineData")
                            if (inlineData != null) {
                                val base64Audio = inlineData.optString("data")
                                playAudio(base64Audio)
                            }
                        }
                    }
                } catch (e: Exception) {
                    Log.e("GeminiLive", "Error parsing message: ${e.message}")
                }
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                onStatus("Error: ${t.message}")
            }

            override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
                onStatus("Disconnected")
            }
        })
    }

    private fun playAudio(base64Data: String) {
        try {
            val audioData = android.util.Base64.decode(base64Data, android.util.Base64.DEFAULT)
            if (audioTrack == null) {
                val sampleRate = 24000 // Gemini outputs 24kHz
                val minBufSize = android.media.AudioTrack.getMinBufferSize(sampleRate, android.media.AudioFormat.CHANNEL_OUT_MONO, android.media.AudioFormat.ENCODING_PCM_16BIT)
                audioTrack = android.media.AudioTrack(
                    android.media.AudioManager.STREAM_MUSIC,
                    sampleRate,
                    android.media.AudioFormat.CHANNEL_OUT_MONO,
                    android.media.AudioFormat.ENCODING_PCM_16BIT,
                    minBufSize.coerceAtLeast(audioData.size),
                    android.media.AudioTrack.MODE_STREAM
                )
                audioTrack?.play()
            }
            audioTrack?.write(audioData, 0, audioData.size)
        } catch (e: Exception) {
            Log.e("GeminiLive", "Playback error: ${e.message}")
        }
    }

    fun startStreaming(context: android.content.Context) {
        if (isRecording) return
        isRecording = true
        
        val sampleRate = 16000
        val bufferSize = android.media.AudioRecord.getMinBufferSize(sampleRate, android.media.AudioFormat.CHANNEL_IN_MONO, android.media.AudioFormat.ENCODING_PCM_16BIT)
        
        if (androidx.core.app.ActivityCompat.checkSelfPermission(context, android.Manifest.permission.RECORD_AUDIO) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            return
        }

        audioRecord = android.media.AudioRecord(
            android.media.MediaRecorder.AudioSource.MIC,
            sampleRate,
            android.media.AudioFormat.CHANNEL_IN_MONO,
            android.media.AudioFormat.ENCODING_PCM_16BIT,
            bufferSize
        )

        audioRecord?.startRecording()
        
        Thread {
            val buffer = ByteArray(bufferSize)
            while (isRecording) {
                val read = audioRecord?.read(buffer, 0, buffer.size) ?: 0
                if (read > 0) {
                    val base64 = android.util.Base64.encodeToString(buffer, 0, read, android.util.Base64.NO_WRAP)
                    sendAudioChunk(base64)
                }
            }
            audioRecord?.stop()
            audioRecord?.release()
            audioRecord = null
        }.start()
    }

    private fun sendAudioChunk(base64: String) {
        val message = JSONObject().apply {
            put("realtimeInput", JSONObject().apply {
                put("mediaChunks", JSONArray().apply {
                    put(JSONObject().apply {
                        put("mimeType", "audio/pcm;rate=16000")
                        put("data", base64)
                    })
                })
            })
        }
        webSocket?.send(message.toString())
    }

    fun stopStreaming() {
        isRecording = false
    }

    fun disconnect() {
        stopStreaming()
        webSocket?.close(1000, "Normal Closure")
        webSocket = null
        audioTrack?.stop()
        audioTrack?.release()
        audioTrack = null
    }
}




object OpenAiHelper {
    private val client = OkHttpClient.Builder()
        .connectTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
        .build()

    /**
     * បញ្ជូនសារទៅកាន់ AI និងទទួលយកលទ្ធផលក្នុងទម្រង់ Streaming
     * @param mid: Model ID (ឧទាហរណ៍៖ gemini-1.5-flash)
     * @param sys: ការណែនាំប្រព័ន្ធ (System Instruction)
     * @param msgs: ប្រវត្តិសារដែលត្រូវផ្ញើ
     * @param pdf: ទិន្នន័យឯកសារ PDF (បើមាន)
     * @param keyType: ប្រភេទ Key ដែលត្រូវប្រើ
     * @param onChunk: មុខងារហៅមកវិញរាល់ពេលមានអត្ថបទថ្មី (Streaming)
     */
    suspend fun sendMessage(
        model: AiModelType, 
        sys: String, 
        msgs: List<ChatMessage>, 
        pdf: ByteArray? = null, 
        keyType: AiKeyType = AiKeyType.AUTO, 
        onChunk: (String) -> Unit
    ): String {
        return when (model.provider) {
            "GITHUB" -> sendGithubMessage(model.modelId, sys, msgs, onChunk)
            "OPENAI" -> sendOpenAiMessage(model.modelId, sys, msgs, onChunk)
            "DEEPSEEK" -> sendDeepSeekMessage(model.modelId, sys, msgs, onChunk)
            "CLAUDE" -> sendClaudeMessage(model.modelId, sys, msgs, onChunk)
            else -> sendGeminiMessage(model.modelId, sys, msgs, pdf, keyType, onChunk)
        }
    }

    private suspend fun sendOpenAiMessage(
        mid: String,
        sys: String,
        msgs: List<ChatMessage>,
        onChunk: (String) -> Unit
    ): String {
        val url = "https://api.openai.com/v1/chat/completions"
        val body = JSONObject().apply {
            put("model", mid)
            val messages = JSONArray()
            messages.put(JSONObject().apply {
                put("role", "system")
                put("content", sys)
            })
            msgs.forEach { m ->
                messages.put(JSONObject().apply {
                    put("role", if (m.isUser) "user" else "assistant")
                    put("content", m.text)
                })
            }
            put("messages", messages)
            put("stream", true)
        }

        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val req = Request.Builder()
                .url(url)
                .addHeader("Authorization", "Bearer ${AiConfig.OPENAI_KEY}")
                .addHeader("Content-Type", "application/json")
                .post(body.toString().toRequestBody("application/json".toMediaType()))
                .build()

            try {
                client.newCall(req).execute().use { response ->
                    if (!response.isSuccessful) return@withContext "Error: ${response.code}"
                    val source = response.body?.source() ?: return@withContext "Error: No Body"
                    var fullText = ""
                    while (!source.exhausted()) {
                        val line = source.readUtf8Line() ?: break
                        if (line.startsWith("data: ") && !line.contains("[DONE]")) {
                            try {
                                val json = JSONObject(line.substring(6))
                                val delta = json.getJSONArray("choices").getJSONObject(0).getJSONObject("delta")
                                if (!delta.isNull("content")) {
                                    val content = delta.optString("content", "")
                                    if (content.isNotEmpty() && content != "null") {
                                        fullText += content
                                        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onChunk(fullText) }
                                    }
                                }
                            } catch (e: Exception) {}
                        }
                    }
                    fullText
                }
            } catch (e: Exception) { "Error: ${e.localizedMessage}" }
        }
    }

    private suspend fun sendDeepSeekMessage(
        mid: String,
        sys: String,
        msgs: List<ChatMessage>,
        onChunk: (String) -> Unit
    ): String {
        val url = "https://api.deepseek.com/chat/completions"
        val body = JSONObject().apply {
            put("model", mid)
            val messages = JSONArray()
            messages.put(JSONObject().apply {
                put("role", "system")
                put("content", sys)
            })
            msgs.forEach { m ->
                messages.put(JSONObject().apply {
                    put("role", if (m.isUser) "user" else "assistant")
                    put("content", m.text)
                })
            }
            put("messages", messages)
            put("stream", true)
        }

        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val req = Request.Builder()
                .url(url)
                .addHeader("Authorization", "Bearer ${AiConfig.DEEPSEEK_KEY}")
                .addHeader("Content-Type", "application/json")
                .post(body.toString().toRequestBody("application/json".toMediaType()))
                .build()

            try {
                client.newCall(req).execute().use { response ->
                    if (!response.isSuccessful) return@withContext "Error: ${response.code}"
                    val source = response.body?.source() ?: return@withContext "Error: No Body"
                    var fullText = ""
                    while (!source.exhausted()) {
                        val line = source.readUtf8Line() ?: break
                        if (line.startsWith("data: ") && !line.contains("[DONE]")) {
                            try {
                                val json = JSONObject(line.substring(6))
                                val delta = json.getJSONArray("choices").getJSONObject(0).getJSONObject("delta")
                                if (!delta.isNull("content")) {
                                    val content = delta.optString("content", "")
                                    if (content.isNotEmpty() && content != "null") {
                                        fullText += content
                                        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onChunk(fullText) }
                                    }
                                }
                            } catch (e: Exception) {}
                        }
                    }
                    fullText
                }
            } catch (e: Exception) { "Error: ${e.localizedMessage}" }
        }
    }

    private suspend fun sendGithubMessage(
        mid: String,
        sys: String,
        msgs: List<ChatMessage>,
        onChunk: (String) -> Unit
    ): String {
        val url = "https://models.inference.ai.azure.com/chat/completions"
        val body = JSONObject().apply {
            put("model", mid)
            val messages = JSONArray()
            messages.put(JSONObject().apply {
                put("role", "system")
                put("content", sys)
            })
            msgs.forEach { m ->
                messages.put(JSONObject().apply {
                    put("role", if (m.isUser) "user" else "assistant")
                    put("content", m.text)
                })
            }
            put("messages", messages)
            put("stream", true)
            put("max_tokens", 8192)
            put("temperature", 0.7)
        }

        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val token = when {

                mid.contains("Llama-4", ignoreCase = true) -> AiConfig.LLAMA4_KEY
                mid.contains("Llama-3.3", ignoreCase = true) -> AiConfig.LLAMA3_3_KEY

                mid.contains("DeepSeek-V3-0324", ignoreCase = true) -> AiConfig.DEEPSEEK_V3_DEMO_KEY
                mid.contains("Phi-4-multimodal", ignoreCase = true) -> AiConfig.PHI4_KEY
                mid.contains("Phi-4", ignoreCase = true) -> AiConfig.PHI4_REASONING_KEY
                mid.contains("gpt-4.1-nano", ignoreCase = true) -> AiConfig.GPT4_1_NANO_KEY
                else -> AiConfig.GITHUB_TOKEN
            }
            val req = Request.Builder()
                .url(url)
                .addHeader("Authorization", "Bearer $token")
                .addHeader("Content-Type", "application/json")
                .post(body.toString().toRequestBody("application/json".toMediaType()))
                .build()

            try {
                client.newCall(req).execute().use { response ->
                    if (!response.isSuccessful) return@withContext "Error: ${response.code}"
                    val source = response.body?.source() ?: return@withContext "Error: No Body"
                    var fullText = ""
                    while (!source.exhausted()) {
                        val line = source.readUtf8Line() ?: break
                        if (line.startsWith("data: ") && !line.contains("[DONE]")) {
                            try {
                                val json = JSONObject(line.substring(6))
                                val delta = json.getJSONArray("choices").getJSONObject(0).getJSONObject("delta")
                                if (!delta.isNull("content")) {
                                    val content = delta.optString("content", "")
                                    if (content.isNotEmpty() && content != "null") {
                                        fullText += content
                                        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onChunk(fullText) }
                                    }
                                }
                            } catch (e: Exception) {}
                        }
                    }
                    fullText
                }
            } catch (e: Exception) { "Error: ${e.localizedMessage}" }
        }
    }

    private suspend fun sendClaudeMessage(
        mid: String,
        sys: String,
        msgs: List<ChatMessage>,
        onChunk: (String) -> Unit
    ): String {
        val url = "https://api.anthropic.com/v1/messages"
        val body = JSONObject().apply {
            put("model", mid)
            put("max_tokens", 8192)
            put("system", sys)
            val messages = JSONArray()
            msgs.forEach { m ->
                messages.put(JSONObject().apply {
                    put("role", if (m.isUser) "user" else "assistant")
                    put("content", m.text)
                })
            }
            put("messages", messages)
            put("stream", true)
        }

        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val req = Request.Builder()
                .url(url)
                .addHeader("x-api-key", AiConfig.CLAUDE_KEY)
                .addHeader("anthropic-version", "2023-06-01")
                .addHeader("Content-Type", "application/json")
                .post(body.toString().toRequestBody("application/json".toMediaType()))
                .build()

            try {
                client.newCall(req).execute().use { response ->
                    if (!response.isSuccessful) return@withContext "Error: ${response.code} ${response.body?.string()}"
                    val source = response.body?.source() ?: return@withContext "Error: No Body"
                    var fullText = ""
                    while (!source.exhausted()) {
                        val line = source.readUtf8Line() ?: break
                        if (line.startsWith("data: ")) {
                            try {
                                val json = JSONObject(line.substring(6))
                                if (json.optString("type") == "content_block_delta") {
                                    val delta = json.getJSONObject("delta")
                                    val content = delta.optString("text", "")
                                    if (content.isNotEmpty()) {
                                        fullText += content
                                        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onChunk(fullText) }
                                    }
                                }
                            } catch (e: Exception) {}
                        }
                    }
                    fullText
                }
            } catch (e: Exception) { "Error: ${e.localizedMessage}" }
        }
    }

    private suspend fun sendGeminiMessage(
        mid: String, 
        sys: String, 
        msgs: List<ChatMessage>, 
        pdf: ByteArray? = null, 
        keyType: AiKeyType = AiKeyType.AUTO, 
        onChunk: (String) -> Unit
    ): String {
        // កំណត់ URL ទៅតាមម៉ូដែល (Gemini ប្រើ SSE សម្រាប់ Streaming)
        val url = "${AiConfig.GEMINI_BASE_URL}${mid.removeSuffix("-std")}:streamGenerateContent?alt=sse"
        
        // រៀបចំតួសេចក្តី (Payload) ក្នុងទម្រង់ JSON
        val body = JSONObject().apply {
            val contents = JSONArray()
            
            // បន្ថែមទិន្នន័យ PDF ប្រសិនបើមាន
            pdf?.let { 
                contents.put(JSONObject().apply {
                    put("role", "user")
                    put("parts", JSONArray().put(JSONObject().apply {
                        put("inline_data", JSONObject().apply {
                            put("mime_type", "application/pdf")
                            put("data", android.util.Base64.encodeToString(it, android.util.Base64.NO_WRAP))
                        })
                    }))
                })
            }
            
            // បន្ថែមសារទាំងអស់ចូលក្នុង contents
            msgs.forEach { m ->
                val parts = JSONArray()
                
                // បើមានរូបភាព ត្រូវបំលែងជារូបភាព Base64
                m.image?.let { img ->
                    val s = ByteArrayOutputStream()
                    img.compress(Bitmap.CompressFormat.JPEG, 80, s)
                    parts.put(JSONObject().apply {
                        put("inline_data", JSONObject().apply {
                            put("mime_type", "image/jpeg")
                            put("data", android.util.Base64.encodeToString(s.toByteArray(), android.util.Base64.NO_WRAP))
                        })
                    })
                }
                
                parts.put(JSONObject().put("text", m.text))
                contents.put(JSONObject().apply {
                    put("role", if (m.isUser) "user" else "model")
                    put("parts", parts)
                })
            }
            
            put("contents", contents)
            put("system_instruction", JSONObject().put("parts", JSONArray().put(JSONObject().put("text", sys))))
            put("generationConfig", JSONObject().apply {
                put("maxOutputTokens", 8192)
                put("temperature", 0.7)
            })
        }

        // កំណត់បញ្ជី Key ដែលត្រូវប្រើ
        val keys = when (keyType) {
            AiKeyType.G1 -> listOf(AiConfig.GEMINI_KEY_1)
            AiKeyType.G2 -> listOf(AiConfig.GEMINI_KEY_2)
            AiKeyType.G3 -> listOf(AiConfig.GEMINI_KEY_3)
            AiKeyType.G4 -> listOf(AiConfig.GEMINI_KEY_4)
            AiKeyType.OPENAI -> listOf(AiConfig.OPENAI_KEY)
            AiKeyType.DEEPSEEK -> listOf(AiConfig.DEEPSEEK_KEY)
            AiKeyType.CLAUDE -> listOf(AiConfig.CLAUDE_KEY)
            AiKeyType.AUTO -> listOf(AiConfig.GEMINI_KEY_1, AiConfig.GEMINI_KEY_2, AiConfig.GEMINI_KEY_3, AiConfig.GEMINI_KEY_4)
        }

        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            var lastError = "Unknown Error"
            
            // សាកល្បង Key នីមួយៗ (បើមួយបរាជ័យ វានឹងប្រើមួយទៀតក្នុងរបៀប AUTO)
            for (k in keys) {
                val req = Request.Builder()
                    .url(url)
                    .addHeader("x-goog-api-key", k)
                    .post(body.toString().toRequestBody("application/json".toMediaType()))
                    .build()

                try {
                    client.newCall(req).execute().use { response ->
                        if (!response.isSuccessful) {
                            val errorBody = response.body?.string() ?: ""
                            lastError = "HTTP ${response.code}: $errorBody"
                            return@use // បន្តទៅ Key បន្ទាប់
                        }

                        val source = response.body?.source() ?: return@withContext "Error: No Response Body"
                        var fullText = ""
                        
                        // អានទិន្នន័យដែលបាញ់មកជាបន្តបន្ទាប់ (Server-Sent Events)
                        while (!source.exhausted()) {
                            val line = source.readUtf8Line() ?: break
                            if (line.startsWith("data: ")) {
                                try {
                                    val json = JSONObject(line.substring(6))
                                    val partText = json.getJSONArray("candidates")
                                        .getJSONObject(0)
                                        .getJSONObject("content")
                                        .getJSONArray("parts")
                                        .getJSONObject(0)
                                        .optString("text", "")
                                    
                                    if (partText.isNotEmpty()) {
                                        fullText += partText
                                        // បោះទិន្នន័យទៅកាន់ UI ភ្លាមៗ
                                        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                                            onChunk(fullText)
                                        }
                                    }
                                } catch (e: Exception) {
                                    Log.e("GeminiSSE", "Parse Error: ${e.message}")
                                }
                            }
                        }
                        return@withContext fullText // ជោគជ័យ
                    }
                } catch (e: IOException) {
                    lastError = "Network Error: ${e.localizedMessage}"
                } catch (e: Exception) {
                    lastError = "Error: ${e.localizedMessage}"
                }
            }
            "បរាជ័យ៖ $lastError" // បញ្ជូនកំហុសចុងក្រោយទៅកាន់អ្នកប្រើប្រាស់
        }
    }
}




val LocalAppLanguageContext = staticCompositionLocalOf<Context> { error("No Context") }
object LocaleHelper { 
    fun getLocalizedContext(context: Context, langCode: String): Context { 
        val locale = java.util.Locale(langCode)
        java.util.Locale.setDefault(locale)
        
        val resources = context.resources
        val config = Configuration(resources.configuration)
        
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        
        return context.createConfigurationContext(config)
    } 
}
object NotificationStore { val notifications = mutableStateListOf<AppNotification>(); fun addNotification(n: AppNotification) { notifications.add(0, n) }; fun removeNotification(id: Int) { notifications.removeAll { it.id == id } }; fun clearAll() { notifications.clear() } }
object ActivityStore {
    val activities = mutableStateListOf<RecentActivity>()
    fun addActivity(title: String, status: String) {
        val time = java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT).format(java.util.Date())
        activities.add(0, RecentActivity(title, status, time))
        if (activities.size > 50) activities.removeAt(activities.size - 1)
    }
}



data class AdConfig(
    val adUnitId: String = "",
    val position: String = "Bottom",
    val size: String = "Normal",
    val showInChats: Boolean = false,
    val provider: String = "NONE",
    val isEnabled: Boolean = false,
    
    // Interstitial Settings
    val interstitialId: String = "",
    val interstitialFrequency: Int = 4,
    val showOnLaunch: Boolean = false,
    val interstitialLaunchFrequency: Int = 4,
    val showOnFirstLaunch: Boolean = true,
    val appOpenAdId: String = "",
    
    // In-Chat Ads Settings
    val inChatProvider: String = "NONE",
    val inChatId: String = "",
    val inChatFirstTime: Int = 4,
    val inChatInterval: Int = 20,
    
    // Native Ads Settings
    val nativeProfileId: String = "",
    val nativeProfileProvider: String = "NONE",
    val nativeMenuId: String = "",
    val nativeMenuProvider: String = "NONE",
    
    // Rewarded Ads Settings
    val rewardedId: String = "",
    val rewardedMessage: String = "",
    val rewardedInterval: String = "Show only 1 time"
)

object HomeCacheStore {
    val levels = mutableStateListOf<QuizLevel>()
    val pdfBooks = mutableStateListOf<PdfBook>()
    val allowedModels = mutableStateListOf<String>()
    val allowedKeys = mutableStateListOf<String>()
    val allowedSystems = mutableStateListOf<String>()
    var adConfig by mutableStateOf(AdConfig())
    var isDataLoaded by mutableStateOf(false)
    var isFetching by mutableStateOf(false)

    // Counter for Interstitial
    var pageViewCount by mutableIntStateOf(0)
    
    // Status for Rewarded Content
    val unlockedSections = mutableStateMapOf<String, Boolean>()

    fun triggerInterstitialIfReady(context: Context, isAppLaunch: Boolean = false) {
        if (!adConfig.isEnabled || adConfig.interstitialId.isEmpty()) return
        
        if (isAppLaunch) {
            if (!adConfig.showOnLaunch) return
            
            val prefs = context.getSharedPreferences("ads_prefs", Context.MODE_PRIVATE)
            val launchCount = prefs.getInt("launch_count", 0) + 1
            val isFirstLaunch = launchCount == 1
            
            prefs.edit().putInt("launch_count", launchCount).apply()
            
            if (isFirstLaunch && !adConfig.showOnFirstLaunch) return
            
            if (launchCount % adConfig.interstitialLaunchFrequency == 0) {
                // បង្ហាញ Interstitial ពេលបើក App
                android.util.Log.d("AdsManager", "Showing Launch Interstitial Ad: ${adConfig.interstitialId}")
            }
        } else {
            pageViewCount++
            if (pageViewCount >= adConfig.interstitialFrequency) {
                pageViewCount = 0
                // កន្លែងសម្រាប់បង្ហាញ Interstitial Ad ពិតប្រាកដ
                // ឧទាហរណ៍៖ AdmobInterstitial.show(context, adConfig.interstitialId)
                android.util.Log.d("AdsManager", "Showing Page Interstitial Ad: ${adConfig.interstitialId}")
            }
        }
    }

    fun refreshData() {
        if (isFetching || isDataLoaded) return
        isFetching = true
        
        // ១. ទាញយកការកំណត់ Ads
        Firebase.firestore.collection("app_config").document("ads_settings").get().addOnSuccessListener { d ->
            adConfig = AdConfig(
                adUnitId = d.getString("admob_id") ?: "",
                position = d.getString("ads_position") ?: "Bottom",
                size = d.getString("ads_size") ?: "Normal",
                showInChats = d.getBoolean("show_in_chats") ?: false,
                provider = d.getString("active_provider") ?: "NONE",
                isEnabled = d.getBoolean("isEnabled") ?: false,
                
                interstitialId = d.getString("interstitial_id") ?: "",
                interstitialFrequency = d.getLong("interstitial_frequency")?.toInt() ?: 4,
                showOnLaunch = d.getBoolean("show_on_launch") ?: false,
                interstitialLaunchFrequency = d.getLong("interstitial_launch_freq")?.toInt() ?: 4,
                showOnFirstLaunch = d.getBoolean("show_on_first_launch") ?: true,
                appOpenAdId = d.getString("app_open_id") ?: "",
                
                inChatProvider = d.getString("in_chat_provider") ?: "NONE",
                inChatId = d.getString("in_chat_id") ?: "",
                inChatFirstTime = d.getLong("in_chat_first")?.toInt() ?: 4,
                inChatInterval = d.getLong("in_chat_interval")?.toInt() ?: 20,
                
                nativeProfileId = d.getString("native_profile_id") ?: "",
                nativeProfileProvider = d.getString("native_profile_provider") ?: "NONE",
                
                nativeMenuId = d.getString("native_menu_id") ?: "",
                nativeMenuProvider = d.getString("native_menu_provider") ?: "NONE",
                
                rewardedId = d.getString("rewarded_id") ?: "",
                rewardedMessage = d.getString("rewarded_message") ?: "សូមទស្សនាវីដេអូពាណិជ្ជកម្ម ដើម្បីចូលទៅកាន់មាតិកានេះ",
                rewardedInterval = d.getString("rewarded_interval") ?: "Show only 1 time"
            )
        }

        // ២. ទាញយកការកំណត់ទូទៅ (AI Enabled, Models, Keys, Systems)
        FirebaseHelper.fetchAppConfig { ai, stats, profile, bg, theme, models, keys, systems, bgStyle, themeType, keysMap ->
            allowedModels.clear()
            allowedModels.addAll(models)
            
            allowedKeys.clear()
            allowedKeys.addAll(keys)

            allowedSystems.clear()
            allowedSystems.addAll(systems)

            // អាប់ដេត AiConfig ជាមួយ Key ថ្មីពី Firebase
            keysMap["GEMINI_KEY_1"]?.let { AiConfig.GEMINI_KEY_1 = it }
            keysMap["GEMINI_KEY_2"]?.let { AiConfig.GEMINI_KEY_2 = it }
            keysMap["GEMINI_KEY_3"]?.let { AiConfig.GEMINI_KEY_3 = it }
            keysMap["GEMINI_KEY_4"]?.let { AiConfig.GEMINI_KEY_4 = it }
            keysMap["GITHUB_TOKEN"]?.let { AiConfig.GITHUB_TOKEN = it }
            keysMap["DEEPSEEK_V3_DEMO_KEY"]?.let { AiConfig.DEEPSEEK_V3_DEMO_KEY = it }
            keysMap["LLAMA4_KEY"]?.let { AiConfig.LLAMA4_KEY = it }
            keysMap["LLAMA3_3_KEY"]?.let { AiConfig.LLAMA3_3_KEY = it }
            keysMap["PHI4_KEY"]?.let { AiConfig.PHI4_KEY = it }
            keysMap["PHI4_REASONING_KEY"]?.let { AiConfig.PHI4_REASONING_KEY = it }
            keysMap["GPT4_1_NANO_KEY"]?.let { AiConfig.GPT4_1_NANO_KEY = it }
            keysMap["OPENAI_KEY"]?.let { AiConfig.OPENAI_KEY = it }
            keysMap["DEEPSEEK_KEY"]?.let { AiConfig.DEEPSEEK_KEY = it }
            keysMap["CLAUDE_KEY"]?.let { AiConfig.CLAUDE_KEY = it }
            
            val blacklist = listOf(
                "KIIP_Work_book_level4", "KIIP_Work_book_level3", "KIIP_Work_book_level2", "KIIP_Work_book_level1",
                "KIIP_level4_Study_book", "KIIP_level3_Study_book", "KIIP_level2_Study_book", "KIIP_level1_Study_book",
                "L3_L1"
            )

            FirebaseHelper.fetchStudyLevels { fetchedLevels ->
                levels.clear()
                levels.addAll(fetchedLevels)
                
                // បន្ថែម កម្រិត ៥ សម្រាប់តេស្ត Live Web View
                if (levels.none { it.levelNumber == "5" }) {
                    levels.add(QuizLevel("កម្រិត ៥ (KIIP 5)", "5", Color(0xFFE91E63), 5))
                }
                
                FirebaseHelper.fetchPdfBooks { fetchedBooks ->
                    pdfBooks.clear()
                    val filteredCloud = fetchedBooks.filter { book ->
                        val titleMatch = blacklist.any { it.equals(book.title.trim(), ignoreCase = true) }
                        val fileMatch = blacklist.any { it.equals(book.fileName.removeSuffix(".pdf").trim(), ignoreCase = true) }
                        val hasLink = !book.downloadUrl.isNullOrBlank() || !book.url.isNullOrBlank()
                        !titleMatch && !fileMatch && hasLink
                    }
                    pdfBooks.addAll(filteredCloud)
                    
                    FirebaseHelper.fetchHomeLessons { homeBooks ->
                        val filteredHome = homeBooks.filter { book ->
                            val titleMatch = blacklist.any { it.equals(book.title.trim(), ignoreCase = true) }
                            val fileMatch = blacklist.any { it.equals(book.fileName.removeSuffix(".pdf").trim(), ignoreCase = true) }
                            val hasLink = !book.downloadUrl.isNullOrBlank() || !book.url.isNullOrBlank()
                            !titleMatch && !fileMatch && hasLink
                        }
                        val combined = (pdfBooks + filteredHome).distinctBy { it.fileName.ifEmpty { it.title } }
                        pdfBooks.clear()
                        pdfBooks.addAll(combined)
                        
                        isDataLoaded = true
                        isFetching = false
                    }
                }
            }
        }
    }
}

object GlobalDownloadManager {
    var isDownloading by mutableStateOf(false)
    var isPaused by mutableStateOf(false)
    var currentBookTitle by mutableStateOf("")
    var currentLangCode by mutableStateOf("")
    var downloadProgress by mutableStateOf(0 to 0)

    private var downloadJob: Job? = null
    private val managerScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    fun startDownload(context: Context, bookTitle: String, langCode: String, totalPages: Int) {
        if (isDownloading && currentBookTitle == bookTitle && currentLangCode == langCode) {
            if (isPaused) {
                isPaused = false
            }
            return
        }

        val appContext = context.applicationContext
        downloadJob?.cancel()
        isDownloading = true
        isPaused = false
        currentBookTitle = bookTitle
        currentLangCode = langCode
        downloadProgress = 0 to totalPages

        downloadJob = managerScope.launch {
            try {
                FirebaseHelper.downloadAllCloudPages(
                    appContext, bookTitle, langCode, totalPages,
                    isPausedCheck = { isPaused },
                    isCancelledCheck = { !isDownloading }
                ) { current, total ->
                    downloadProgress = current to total
                }
            } catch (e: Exception) {
                Log.e("GlobalDownloadManager", "Download error: ${e.message}")
            } finally {
                withContext(Dispatchers.Main) {
                    val wasCancelled = !isDownloading
                    isDownloading = false
                    isPaused = false
                    if (!wasCancelled) {
                        Toast.makeText(appContext, "ទាញយក $bookTitle ទុកក្នុងម៉ាស៊ីនរួចរាល់ 100%!", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    fun pauseDownload() {
        if (isDownloading) {
            isPaused = true
        }
    }

    fun resumeDownload(context: Context, totalPages: Int) {
        if (isDownloading && isPaused) {
            isPaused = false
        } else if (!isDownloading && currentBookTitle.isNotEmpty()) {
            startDownload(context, currentBookTitle, currentLangCode, totalPages)
        }
    }

    fun cancelDownload() {
        isDownloading = false
        isPaused = false
        downloadJob?.cancel()
    }
}

@Composable
fun GlobalDownloadBanner() {
    val context = LocalContext.current
    if (!GlobalDownloadManager.isDownloading) return

    val current = GlobalDownloadManager.downloadProgress.first
    val total = GlobalDownloadManager.downloadProgress.second
    val progressFloat = current.toFloat() / total.coerceAtLeast(1).toFloat()
    val isPaused = GlobalDownloadManager.isPaused

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF1E293B),
        tonalElevation = 8.dp,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(36.dp)) {
                CircularProgressIndicator(
                    progress = { progressFloat },
                    color = Color(0xFFFFC107),
                    strokeWidth = 3.dp,
                    modifier = Modifier.fillMaxSize()
                )
                Icon(
                    imageVector = if (isPaused) Icons.Default.Pause else Icons.Default.CloudDownload,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    text = GlobalDownloadManager.currentBookTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1
                )
                Text(
                    text = if (isPaused) "បានផ្អាក ($current / $total)" else "កំពុងទាញយក... $current / $total (${(progressFloat * 100).toInt()}%)",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isPaused) Color(0xFFFFC107) else Color.White.copy(0.7f)
                )
            }

            Spacer(Modifier.width(8.dp))

            // Pause / Play Button
            IconButton(
                onClick = {
                    if (isPaused) {
                        GlobalDownloadManager.resumeDownload(context, total)
                    } else {
                        GlobalDownloadManager.pauseDownload()
                    }
                },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                    contentDescription = "Pause/Resume",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Cancel Button
            IconButton(
                onClick = { GlobalDownloadManager.cancelDownload() },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Cancel",
                    tint = Color(0xFFFF5252),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}



object AiChatStore { 
    var isTutorChatStarted by mutableStateOf(false)
    val tutorMessages = mutableStateListOf<ChatMessage>()
    val chatHistory = mutableStateListOf<TutorChatSession>()
    var currentSessionId by mutableStateOf<String?>(null)
    val pdfChats = mutableMapOf<String, SnapshotStateList<ChatMessage>>()
    fun getPdfMessages(f: String) = pdfChats.getOrPut(f) { mutableStateListOf() } 

    fun saveHistory(c: Context) {
        val arr = JSONArray()
        chatHistory.forEach { session ->
            val sObj = JSONObject()
            sObj.put("id", session.id)
            sObj.put("title", session.title)
            sObj.put("timestamp", session.timestamp)
            sObj.put("isPinned", session.isPinned)
            val mArr = JSONArray()
            session.messages.forEach { m ->
                val mObj = JSONObject()
                mObj.put("text", m.text)
                mObj.put("isUser", m.isUser)
                // Skip images for now in persistent history to keep it simple
                mArr.put(mObj)
            }
            sObj.put("messages", mArr)
            arr.put(sObj)
        }
        c.getSharedPreferences("ai_tutor_chat_history", Context.MODE_PRIVATE).edit().putString("sessions", arr.toString()).apply()
    }

    fun loadHistory(c: Context) {
        val json = c.getSharedPreferences("ai_tutor_chat_history", Context.MODE_PRIVATE).getString("sessions", null) ?: return
        try {
            val arr = JSONArray(json)
            chatHistory.clear()
            for (i in 0 until arr.length()) {
                val sObj = arr.getJSONObject(i)
                val mArr = sObj.getJSONArray("messages")
                val msgs = mutableListOf<ChatMessage>()
                for (j in 0 until mArr.length()) {
                    val mObj = mArr.getJSONObject(j)
                    msgs.add(ChatMessage(mObj.getString("text"), mObj.getBoolean("isUser")))
                }
                chatHistory.add(TutorChatSession(sObj.getString("id"), sObj.getString("title"), msgs, sObj.getLong("timestamp"), sObj.optBoolean("isPinned", false)))
            }
        } catch (e: Exception) { }
    }

    fun updateCurrentSession() {
        if (tutorMessages.size < 2) return 
        val firstUserMsg = tutorMessages.find { it.isUser }?.text?.take(30) ?: "New Chat"
        val sessionId = currentSessionId ?: System.currentTimeMillis().toString()
        currentSessionId = sessionId
        
        val existing = chatHistory.find { it.id == sessionId }
        val newSession = TutorChatSession(sessionId, firstUserMsg, tutorMessages.toList(), isPinned = existing?.isPinned ?: false)
        val index = chatHistory.indexOfFirst { it.id == sessionId }
        if (index != -1) {
            chatHistory[index] = newSession
        } else {
            chatHistory.add(0, newSession)
        }
        sortHistory()
        if (chatHistory.size > 20) {
            // Try to remove unpinned items first if history is too long
            val unpinned = chatHistory.filter { !it.isPinned }
            if (unpinned.isNotEmpty()) {
                chatHistory.remove(unpinned.last())
            } else {
                chatHistory.removeAt(chatHistory.lastIndex)
            }
        }
    }

    fun togglePin(sessionId: String, context: Context) {
        val index = chatHistory.indexOfFirst { it.id == sessionId }
        if (index != -1) {
            val current = chatHistory[index]
            chatHistory[index] = current.copy(isPinned = !current.isPinned)
            sortHistory()
            saveHistory(context)
        }
    }
    
    private fun sortHistory() {
        val sorted = chatHistory.sortedWith(compareByDescending<TutorChatSession> { it.isPinned }.thenByDescending { it.timestamp })
        chatHistory.clear()
        chatHistory.addAll(sorted)
    }
}



object UserStore {
    var isAdmin by mutableStateOf(false)
    var studentId by mutableStateOf("")
}
data class GeneratedQuiz(val prompt: String, val response: String, val modelName: String, val timestamp: Long = System.currentTimeMillis(), val isSaved: Boolean = false)
object AiQuizStore {
    val history = mutableStateListOf<GeneratedQuiz>(); var isGenerating by mutableStateOf(false); var currentResponse by mutableStateOf(""); var currentPrompt by mutableStateOf(""); var currentModelName by mutableStateOf(""); var selectedSystem by mutableStateOf(AiSystemType.LEGACY); var selectedKey by mutableStateOf(AiKeyType.AUTO)
    var isVoiceEnabled by mutableStateOf(true)
    var isAutoContinueEnabled by mutableStateOf(true)
    var isCleanHtmlEnabled by mutableStateOf(true)
    var isHtmlTtsEnabled by mutableStateOf(true)
    var currentStep by mutableStateOf("")
    
    private val scope = kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main + kotlinx.coroutines.SupervisorJob())

    fun saveHistory(c: Context) { 
        val arr = JSONArray()
        history.forEach { 
            // ១. រក្សាទុកកូដ HTML ទៅជាហ្វាយពិតប្រាកដក្នុង Storage របស់អេប
            val fileName = "quiz_${it.timestamp}.html"
            try {
                c.openFileOutput(fileName, Context.MODE_PRIVATE).use { output ->
                    output.write(it.response.toByteArray())
                }
            } catch (e: Exception) { Log.e("AiQuizStore", "Error saving HTML file", e) }

            // ២. រក្សាទុកព័ត៌មានមេតាទិន្នន័យក្នុង SharedPreferences (ដក response ចេញដើម្បីកុំឱ្យលើសទំហំ)
            arr.put(JSONObject().apply { 
                put("prompt", it.prompt)
                put("modelName", it.modelName)
                put("timestamp", it.timestamp)
                put("isSaved", it.isSaved) 
            }) 
        }
        c.getSharedPreferences("ai_quiz_history", Context.MODE_PRIVATE).edit().putString("history_data", arr.toString()).apply() 
    }
    fun loadHistory(c: Context) { 
        val d = c.getSharedPreferences("ai_quiz_history", Context.MODE_PRIVATE).getString("history_data", null) ?: return
        try { 
            val arr = JSONArray(d)
            history.clear()
            for (i in 0 until arr.length()) { 
                val o = arr.getJSONObject(i)
                val timestamp = o.getLong("timestamp")
                
                // ព្យាយាមអានពីហ្វាយ
                var response = ""
                val fileName = "quiz_${timestamp}.html"
                try {
                    c.openFileInput(fileName).use { input ->
                        response = input.bufferedReader().use { it.readText() }
                    }
                } catch (e: Exception) { }

                history.add(GeneratedQuiz(o.getString("prompt"), response, o.getString("modelName"), timestamp, o.optBoolean("isSaved", false))) 
            } 
        } catch (e: Exception) {} 
    }

    fun generateQuiz(context: Context, prompt: String, model: AiModelType, levelName: String, system: AiSystemType) {
        if (prompt.isBlank() || isGenerating) return
        val currentLanguage = context.getSharedPreferences("app_config_prefs", Context.MODE_PRIVATE).getString("lang", "km") ?: "km"
        isGenerating = true; currentPrompt = prompt; currentResponse = ""; currentModelName = model.displayName
        currentStep = "កំពុងផ្ទៀងផ្ទាត់ទិន្នន័យ..."
        scope.launch {
            try {
                val detectedLevel = if (prompt.contains("Level 1", true) || levelName.contains("1")) "1"
                else if (prompt.contains("Level 2", true) || levelName.contains("2")) "2"
                else if (prompt.contains("Level 3", true) || levelName.contains("3")) "3"
                else if (prompt.contains("Level 4", true) || levelName.contains("4")) "4"
                else levelName.filter { it.isDigit() }.ifEmpty { "4" }

                currentStep = "កំពុងបើកសៀវភៅមេរៀន Premium Level $detectedLevel..."
                delay(600)
                
                val pdfBytes = AssetHelper.readPdfBytes(context, "KIIP_level${detectedLevel}_Study_book.pdf")
                
                val systemInstruction = when(currentLanguage) {
                    "ko" -> """
                        당신은 "수석 교육 콘텐츠 엔지니어"입니다.
                        1단계: 프롬프트 "$prompt"와 제공된 KIIP 학습서 레벨 $detectedLevel 을 분석하십시오.
                        2단계: 완전한 HTML5 파일을 제공하십시오.
                        중요: 공간이 부족하면 논리적 지점에서 멈추십시오. 사용자가 "계속"을 요청할 수 있습니다.
                        필수: 완료 시 </html>로 끝내십시오.
                        주의: 출력물에 마크다운 형식(```html 등)을 사용하지 마십시오. <!DOCTYPE html>로 시작하는 원시 HTML 코드만 제공하십시오.
                    """.trimIndent()
                    "en" -> """
                        You are a "Senior Educational Content Engineer".
                        PHASE 1: Analyze the prompt "$prompt" and the provided KIIP Study Book Level $detectedLevel.
                        PHASE 2: Provide a COMPLETE HTML5 file. 
                        IMPORTANT: If you run out of space, stop at a logical point. The user can ask to "Continue".
                        Mandatory: End with </html> if finished.
                        Note: DO NOT use Markdown formatting (like ```html or ```) in your output. Provide only raw HTML code starting with <!DOCTYPE html>.
                    """.trimIndent()
                    else -> """
                        You are a "Senior Educational Content Engineer".
                        PHASE 1: Analyze the prompt "$prompt" and the provided KIIP Study Book Level $detectedLevel.
                        PHASE 2: Provide a COMPLETE HTML5 file. 
                        IMPORTANT: If you run out of space, stop at a logical point. The user can ask to "Continue".
                        Mandatory: End with </html> if finished.
                        Note: DO NOT use Markdown formatting (like ```html or ```) in your output. Provide only raw HTML code starting with <!DOCTYPE html>.
                        Note: DO NOT use Markdown bold (**) in the text content. Use <b> or <strong> HTML tags instead.
                        
                        DESIGN & COLOR PALETTE:
                        - Background: #0A0E1A
                        - Card/Surface: #161B2E
                        - Primary/Accent: #FFC107
                        - Correct Answer: #10B981
                        - Incorrect Answer: #EF4444
                        - Text: white and #94A3B8 (for translations/secondary text)
                        - Ensure the UI matches this modern dark palette.
                        
                        AUDIO/TTS INSTRUCTIONS:
                        - To enable audio/pronunciation, you MUST use the function `window.smartSpeak(text, lang)`.
                        - Default `lang` is 'ko-KR'. Use 'km-KH' for Khmer.
                        - Add "Play" icons (🔊) next to Korean words or sentences that call this function.
                        - Example: <button onclick="window.smartSpeak('안녕하세요', 'ko-KR')">🔊</button>
                    """.trimIndent()
                }

                currentStep = "កំពុងរៀបចំវិញ្ញាសា..."
                if (model.provider == "GEMINI" && system == AiSystemType.VERTEX) {
                    val generativeModel = Firebase.vertexAI.generativeModel(modelName = model.modelId, systemInstruction = content { text(systemInstruction) })
                    var fullResponse = ""
                    generativeModel.generateContentStream(content { if (pdfBytes != null) inlineData(pdfBytes, "application/pdf"); text(prompt) }).collect { chunk ->
                        fullResponse += chunk.text ?: ""
                        currentResponse = fullResponse
                    }
                    if (fullResponse.isNotBlank()) {
                        history.add(0, GeneratedQuiz(prompt, fullResponse, model.displayName))
                    }
                } else {
                    val result = OpenAiHelper.sendMessage(model, systemInstruction, listOf(ChatMessage(prompt, true)), pdfBytes, AiQuizStore.selectedKey) { currentResponse = it }
                    if (result.isNotBlank()) {
                        currentResponse = result
                        history.add(0, GeneratedQuiz(prompt, result, model.displayName))
                    }
                }
                if (history.size > 50) history.removeRange(50, history.size)
                ActivityStore.addActivity("បង្កើតវិញ្ញាសា AI: ${prompt.take(20)}...", "ជោគជ័យ")
                currentStep = "រួចរាល់!"
                saveHistory(context)
            } catch (e: Exception) {
                currentResponse = "Error: ${e.localizedMessage}"
            } finally { isGenerating = false }
        }
    }

    fun continueGeneration(context: Context, model: AiModelType, system: AiSystemType) {
        if (isGenerating || currentResponse.isEmpty() || currentResponse.contains("</html>")) return
        isGenerating = true
        currentStep = "កំពុងបន្តសរសេរកូដដែលនៅសល់..."
        scope.launch {
            try {
                val continuePrompt = "Your previous response was cut off. Please continue the HTML code EXACTLY from where you left off. Do not repeat anything. Start directly with the next characters of the code. Complete the file until </html>."
                val partialCode = currentResponse
                
                if (model.provider == "GEMINI" && system == AiSystemType.VERTEX) {
                    val generativeModel = Firebase.vertexAI.generativeModel(modelName = model.modelId)
                    var fullResponse = partialCode
                    generativeModel.generateContentStream(content { 
                        text("Previous partial code: $partialCode")
                        text(continuePrompt) 
                    }).collect { chunk ->
                        fullResponse += chunk.text ?: ""
                        currentResponse = fullResponse
                    }
                } else {
                    val result = OpenAiHelper.sendMessage(model, "Continue the following code. No explanations, just code.", listOf(ChatMessage("Code: $partialCode\n\n$continuePrompt", true)), null, selectedKey) {
                        currentResponse = partialCode + it
                    }
                    currentResponse = partialCode + result
                }
                currentStep = "ការបន្តកូដបានជោគជ័យ!"
                
                // អាប់ដេតកូដដែលបានបន្តទៅក្នុងបញ្ជី History ដើម្បីឱ្យការ Save ទៅ Cloud ពេញលេញ
                val index = history.indexOfFirst { it.prompt == currentPrompt || it.timestamp == history.firstOrNull()?.timestamp }
                if (index != -1) {
                    history[index] = history[index].copy(response = currentResponse)
                    saveHistory(context)
                }
            } catch (e: Exception) {
                currentStep = "បរាជ័យក្នុងការបន្ត"
            } finally { isGenerating = false }
        }
    }
}



enum class BackgroundAnimType(val displayName: String) {
    NONE("គ្មាន"),
    PREMIUM_FLUID("Fluid Gradient (Premium)"),
    DREAMY_HOLOGRAPH("Dreamy Holographic (Premium)"),
    STRIPE_MESH("Stripe Aesthetic (Mesh)"),
    APPLE_MINIMAL("Apple Minimalist (Dark)"),
    PLAYFUL_3D("Playful 3D (Fun Quiz)"),
    AIRBNB_LIFE("Airbnb Lifestyle (Warm)"),
    FORMAL_FLUID("Formal Fluid (Minimalist)")
}

@Composable
fun LiveBackground(type: BackgroundAnimType, isDark: Boolean) {
    val bgColor = if (isDark) Color(0xFF0A0E1A) else Color(0xFFF8FAFC)
    if (type == BackgroundAnimType.NONE) {
        Box(Modifier
            .fillMaxSize()
            .background(bgColor))
        return
    }
    val transition = rememberInfiniteTransition(label = "bg")
    Box(Modifier
        .fillMaxSize()
        .background(bgColor)) {
        when (type) {
            BackgroundAnimType.PREMIUM_FLUID -> PremiumFluidBackground(transition, isDark)
            BackgroundAnimType.DREAMY_HOLOGRAPH -> DreamyHolographicBackground(transition, isDark)
            BackgroundAnimType.STRIPE_MESH -> StripeMeshBackground(transition, isDark)
            BackgroundAnimType.APPLE_MINIMAL -> AppleMinimalistBackground(transition, isDark)
            BackgroundAnimType.PLAYFUL_3D -> Playful3DBackground(transition, isDark)
            BackgroundAnimType.AIRBNB_LIFE -> AirbnbLifestyleBackground(transition, isDark)
            BackgroundAnimType.FORMAL_FLUID -> FormalFluidBackground(transition, isDark)
            else -> {}
        }
    }
}





@Composable
fun FormalFluidBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing), RepeatMode.Restart),
        label = ""
    )
    val bgColor = if (isDark) Color(0xFF0A0E1A) else Color(0xFFF8FAFC)
    val softBlue = if (isDark) Color(0xFF3B82F6) else Color(0xFFBAE6FD)
    val mintGreen = if (isDark) Color(0xFF10B981) else Color(0xFFD1FAE5)

    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        val angle = (progress * 2 * Math.PI).toFloat()
        
        drawCircle(
            brush = Brush.radialGradient(colors = listOf(softBlue.copy(alpha = if(isDark) 0.2f else 0.4f), Color.Transparent), center = Offset(width * 0.3f, height * 0.4f), radius = 500.dp.toPx()),
            center = Offset(width * 0.3f + Math.cos(angle.toDouble()).toFloat() * 50.dp.toPx(), height * 0.4f), radius = 500.dp.toPx()
        )
        drawCircle(
            brush = Brush.radialGradient(colors = listOf(mintGreen.copy(alpha = if(isDark) 0.2f else 0.4f), Color.Transparent), center = Offset(width * 0.7f, height * 0.6f), radius = 600.dp.toPx()),
            center = Offset(width * 0.7f, height * 0.6f + Math.sin(angle.toDouble()).toFloat() * 70.dp.toPx()), radius = 600.dp.toPx()
        )
    }
}




@Composable
fun StripeMeshBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(12000, easing = LinearEasing), RepeatMode.Restart),
        label = ""
    )
    val bgColor = if (isDark) Color(0xFF1E293B) else Color(0xFFF8FAFC)
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        val angle = (progress * 2 * Math.PI).toFloat()
        drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFF4338CA).copy(alpha = if(isDark) 0.2f else 0.15f), Color.Transparent), radius = 600.dp.toPx()), center = Offset(width * 0.2f + Math.cos(angle.toDouble()).toFloat() * 80.dp.toPx(), height * 0.3f), radius = 600.dp.toPx())
        drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFF7E22CE).copy(alpha = if(isDark) 0.2f else 0.15f), Color.Transparent), radius = 700.dp.toPx()), center = Offset(width * 0.8f, height * 0.7f + Math.sin(angle.toDouble()).toFloat() * 100.dp.toPx()), radius = 700.dp.toPx())
    }
}




@Composable
fun AppleMinimalistBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(20000, easing = LinearEasing), RepeatMode.Restart),
        label = ""
    )
    val bgColor = if (isDark) Color(0xFF000000) else Color(0xFFF2F2F7)
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        repeat(3) { i ->
            val p = (progress + i * 0.33f) % 1f
            val color = if(i%2==0) Color(0xFF4C1D95) else Color(0xFF064E3B)
            val center = Offset(width * (0.2f + i * 0.3f), height * (0.3f + Math.sin(p * 2 * Math.PI).toFloat() * 0.1f))
            drawCircle(brush = Brush.radialGradient(colors = listOf(color.copy(alpha = if(isDark) 0.15f else 0.1f), Color.Transparent), center = center, radius = 400.dp.toPx()), center = center, radius = 400.dp.toPx())
        }
    }
}




@Composable
fun Playful3DBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(initialValue = 0f, targetValue = 1f, animationSpec = infiniteRepeatable(tween(8000, easing = LinearEasing), RepeatMode.Restart), label = "")
    val bgColor = if (isDark) Color(0xFF1E293B) else Color(0xFFF0F9FF)
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        val r = java.util.Random(42)
        repeat(12) { i ->
            val bounce = Math.sin((progress * 2 * Math.PI) + i).toFloat() * 20.dp.toPx()
            val color = listOf(Color(0xFFFFCF4D), Color(0xFF58CC02), Color(0xFF1CB0F6))[i % 3]
            drawCircle(color.copy(if(isDark) 0.2f else 0.15f), 15.dp.toPx(), Offset(r.nextFloat() * width, r.nextFloat() * height + bounce))
        }
    }
}




@Composable
fun AirbnbLifestyleBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(initialValue = 0f, targetValue = 1f, animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing), RepeatMode.Restart), label = "")
    val bgColor = if (isDark) Color(0xFF1E293B) else Color(0xFFF7F3E9)
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        repeat(4) { i ->
            val angle = Math.sin(progress * 2 * Math.PI + i).toFloat() * 3f
            rotate(angle, Offset(0f, 0f)) { drawOval(color = Color(0xFFE2725B).copy(alpha = if(isDark) 0.05f else 0.03f), topLeft = Offset(width * (0.1f * i), height * (0.2f + i * 0.1f)), size = androidx.compose.ui.geometry.Size(200.dp.toPx(), 400.dp.toPx())) }
        }
    }
}




@Composable
fun DreamyHolographicBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(initialValue = 0f, targetValue = 1f, animationSpec = infiniteRepeatable(tween(15000, easing = LinearEasing), RepeatMode.Restart), label = "")
    val bgColor = if (isDark) Color(0xFF0A0E1A) else Color(0xFFF8FAFC)
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        val angle = (progress * 2 * Math.PI).toFloat()
        drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFFB9E9FF).copy(alpha = if(isDark) 0.2f else 0.4f), Color.Transparent), radius = 500.dp.toPx()), center = Offset(width * 0.2f + Math.cos(angle.toDouble()).toFloat() * 100.dp.toPx(), height * 0.3f), radius = 500.dp.toPx())
        drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFFFFD1DC).copy(alpha = if(isDark) 0.2f else 0.4f), Color.Transparent), radius = 550.dp.toPx()), center = Offset(width * 0.8f, height * 0.7f + Math.sin(angle.toDouble()).toFloat() * 120.dp.toPx()), radius = 550.dp.toPx())
    }
}




@Composable
fun PremiumFluidBackground(t: InfiniteTransition, isDark: Boolean) {
    val progress by t.animateFloat(initialValue = 0f, targetValue = 1f, animationSpec = infiniteRepeatable(tween(10000, easing = LinearEasing), RepeatMode.Restart), label = "")
    val bgColor = if (isDark) Color(0xFF0A0E1A) else Color(0xFFF8FAFC)
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bgColor)
        val width = size.width
        val height = size.height
        val angle = (progress * 2 * Math.PI).toFloat()
        drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFF4F46E5).copy(alpha = if(isDark) 0.3f else 0.2f), Color.Transparent), radius = 300.dp.toPx()), center = Offset(width * 0.3f + Math.cos(angle.toDouble()).toFloat() * 100.dp.toPx(), height * 0.4f), radius = 300.dp.toPx())
        drawCircle(brush = Brush.radialGradient(colors = listOf(Color(0xFF9333EA).copy(alpha = if(isDark) 0.3f else 0.2f), Color.Transparent), radius = 350.dp.toPx()), center = Offset(width * 0.7f, height * 0.6f + Math.sin(angle.toDouble()).toFloat() * 100.dp.toPx()), radius = 350.dp.toPx())
    }
}




object AssetHelper { fun readPdfBytes(c: Context, f: String): ByteArray? = try { val file = File(c.cacheDir, f); if (file.exists()) file.readBytes() else c.assets.open(f).use { it.readBytes() } } catch (e: Exception) { null } }
fun String.cleanHtml(): String {
    if (!AiQuizStore.isCleanHtmlEnabled) return this
    
    var content = this.trim()
    
    // ១. ស្វែងរកចំណុចចាប់ផ្តើមនៃកូដ HTML
    val startMarkers = listOf("<!DOCTYPE", "<html")
    var bestStart = -1
    for (marker in startMarkers) {
        val index = content.indexOf(marker, ignoreCase = true)
        if (index != -1 && (bestStart == -1 || index < bestStart)) {
            bestStart = index
        }
    }
    
    if (bestStart != -1) {
        content = content.substring(bestStart)
    }
    
    // ២. សម្អាតសញ្ញា Markdown Code Blocks ចេញ ប្រសិនបើមាននៅសល់ខាងចុង
    val endMarkers = listOf("</html>", "</body>")
    var bestEnd = -1
    for (marker in endMarkers) {
        val index = content.lastIndexOf(marker, ignoreCase = true)
        if (index != -1) {
            val potentialEnd = index + marker.length
            if (potentialEnd > bestEnd) {
                bestEnd = potentialEnd
            }
        }
    }

    if (bestEnd != -1) {
        content = content.substring(0, bestEnd)
    }

    // ៣. លុប Markdown wrapper (```html ... ```) ចេញ ប្រសិនបើវានៅតែមាន
    content = content.replace(Regex("```(?:html|HTML|css|javascript)?", RegexOption.IGNORE_CASE), "")
                     .replace("```", "")
                     .trim()
                     
    return content
}
fun String.cleanMarkdown(): String = this.cleanHtml()
enum class AppThemeType { DEFAULT, OCEAN, MIDNIGHT, SUNSET }
enum class HomeScrollLayout(val displayName: String) { VERTICAL("បញ្ឈរ"), HORIZONTAL("ផ្ដេក") }
enum class AnimationType(val displayName: String) { 
    SLIDE_HORIZONTAL("Slide Horizontal"), 
    SLIDE_VERTICAL("Slide Vertical"), 
    FADE("Fade Pure"), 
    SCALE("Zoom Expand"), 
    SLIDE_FADE("Slide & Fade"), 
    BOUNCE("Physics Bounce"),
    REVEAL("Technical Reveal")
}
enum class EasingType(val displayName: String) {
    LINEAR("Linear"),
    EASE_IN("Ease In"),
    EASE_OUT("Ease Out"),
    EASE_IN_OUT("Ease In Out"),
    BOUNCE("Bounce Curve"),
    ELASTIC("Elastic Spring")
}
data class AppThemeColors(
    val primary: Color,
    val secondary: Color,
    val container: Color,
    val onContainer: Color,
    val surface: Color,
    val onSurface: Color,
    val error: Color = Color(0xFFEF4444),
    val translation: Color = Color(0xFF94A3B8)
)
object ThemeManager {
    fun getThemeColors(t: AppThemeType, d: Boolean): AppThemeColors = if (d) when (t) {
        AppThemeType.DEFAULT -> AppThemeColors(Color(0xFFFFC107), Color(0xFF10B981), Color(0xFF0A0E1A), Color.White, Color(0xFF161B2E), Color.White, Color(0xFFEF4444), Color(0xFF94A3B8))
        AppThemeType.OCEAN -> AppThemeColors(Color(0xFF0EA5E9), Color(0xFF38BDF8), Color(0xFF020617), Color(0xFFF0F9FF), Color(0xFF0C4A6E), Color(0xFFE0F2FE))
        AppThemeType.MIDNIGHT -> AppThemeColors(Color(0xFFA855F7), Color(0xFFC084FC), Color(0xFF020617), Color(0xFFFAF5FF), Color(0xFF3B0764), Color(0xFFF3E8FF))
        AppThemeType.SUNSET -> AppThemeColors(Color(0xFFF43F5E), Color(0xFFFB7185), Color(0xFF020617), Color(0xFFFFF1F2), Color(0xFF4C0519), Color(0xFFFFE4E6))
    } else when (t) {
        AppThemeType.DEFAULT -> AppThemeColors(Color(0xFF2563EB), Color(0xFF3B82F6), Color(0xFFF8FAFC), Color(0xFF0F172A), Color.White, Color(0xFF1E293B))
        AppThemeType.OCEAN -> AppThemeColors(Color(0xFF0284C7), Color(0xFF0EA5E9), Color(0xFFF0F9FF), Color(0xFF0C4A6E), Color.White, Color(0xFF0F172A))
        AppThemeType.MIDNIGHT -> AppThemeColors(Color(0xFF9333EA), Color(0xFFA855F7), Color(0xFFFAF5FF), Color(0xFF3B0764), Color.White, Color(0xFF0F172A))
        AppThemeType.SUNSET -> AppThemeColors(Color(0xFFE11D48), Color(0xFFF43F5E), Color(0xFFFFF1F2), Color(0xFF4C0519), Color.White, Color(0xFF0F172A))
    }
}



enum class AiSystemType(val displayName: String) { LEGACY("OpenAiHelper (Old)"), VERTEX("Vertex AI (New)") }
enum class AiKeyType(val displayName: String) { AUTO("Auto (G1-G2-G3-G4)"), G1("Key G1"), G2("Key G2"), G3("Key G3"), G4("Key G4"), OPENAI("OpenAI Key"), DEEPSEEK("DeepSeek Key"), CLAUDE("Claude Key")}
enum class AiModelType(val displayName: String, val modelId: String, val provider: String = "GEMINI") { 
    G15F("Gemini 1.5 Flash", "gemini-1.5-flash"),
    G20F("Gemini 2.0 Flash", "gemini-2.0-flash"),
    G35F("Gemini 3.5 Flash", "gemini-3.5-flash"),
    GPT55("GPT-5.5 (OpenAI)", "gpt-5.5", "OPENAI"),
    GPT54("GPT-5.4 (OpenAI)", "gpt-5.4", "OPENAI"),
    GPT54M("GPT-5.4 mini (OpenAI)", "gpt-5.4-mini", "OPENAI"),
    GPT4O("GPT-4o (OpenAI)", "gpt-4o", "OPENAI"),
    DEEPSEEK_CHAT("DeepSeek Chat", "deepseek-chat", "DEEPSEEK"),
    DEEPSEEK_REASONER("DeepSeek Reasoner", "deepseek-reasoner", "DEEPSEEK"),
    DEEPSEEK_V4_FLASH("DeepSeek-V4-Flash", "deepseek-v4-flash", "DEEPSEEK"),
    DEEPSEEK_V4_PRO("DeepSeek-V4-Pro", "deepseek-v4-pro", "DEEPSEEK"),
    DEEPSEEK_V3_DEMO("DeepSeek-V3-0324 Demo (GitHub)", "DeepSeek-V3-0324", "GITHUB"),
    CLAUDE_FABLE_5("Claude Fable 5", "claude-5-fable-20250125", "CLAUDE"),
    CLAUDE_MYTHOS_5("Claude Mythos 5", "claude-5-mythos-20250125", "CLAUDE"),
    CLAUDE_OPUS_4_8("Claude Opus 4.8", "claude-4.8-opus-20250125", "CLAUDE"),
    CLAUDE_SONNET_4_6("Claude Sonnet 4.6", "claude-4.6-sonnet-20250125", "CLAUDE"),
    CLAUDE_HAIKU_4_5("Claude Haiku 4.5", "claude-4.5-haiku-20250125", "CLAUDE"),
    LLAMA_3_3("Llama 3.3 70B (GitHub)", "Llama-3.3-70B-Instruct", "GITHUB"),
    LLAMA_4_SCOUT("Llama 4 Scout 17B 16E Instruct", "Llama-4-Scout-17B-16E-Instruct", "GITHUB"),
    PHI4("Phi-4 Multimodal (GitHub)", "Phi-4-multimodal-instruct", "GITHUB"),
    PHI4_REASONING("Phi-4 Reasoning (GitHub)", "Phi-4", "GITHUB"),
    GPT4_1_NANO("GPT-4.1 Nano (GitHub)", "gpt-4.1-nano", "GITHUB")
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ScannerScreen(
    model: AiModelType,
    system: AiSystemType,
    keyType: AiKeyType,
    currentLanguage: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val scope = rememberCoroutineScope()
    val lifecycleOwner = LocalLifecycleOwner.current
    
    var isArMode by remember { mutableStateOf(false) }
    var cameraSelector by remember { mutableStateOf(CameraSelector.DEFAULT_BACK_CAMERA) }
    var arBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isProcessing by remember { mutableStateOf(false) }
    var translationProgress by remember { mutableFloatStateOf(0f) }
    var arStatus by remember { mutableStateOf("") }
    var isShowingOriginal by remember { mutableStateOf(true) }
    
    // States ថ្មីសម្រាប់ Freeze & Translate
    var isArFrozen by remember { mutableStateOf(false) }
    var frozenOriginalBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var frozenTranslatedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    
    val previewView = remember { PreviewView(context) }
    var selectedLanguage by remember { mutableStateOf(SupportedLanguages.find { it.code.startsWith(currentLanguage) } ?: SupportedLanguages[0]) }
    var showLanguagePopup by remember { mutableStateOf(false) }
    
    var isGeminiLiveEnabled by remember { mutableStateOf(false) }
    var geminiLiveTranscript by remember { mutableStateOf("") }
    var geminiLiveStatus by remember { mutableStateOf("Disconnected") }

    DisposableEffect(isGeminiLiveEnabled) {
        if (isGeminiLiveEnabled) {
            val apiKey = when(keyType) {
                AiKeyType.G2 -> AiConfig.GEMINI_KEY_2
                AiKeyType.G3 -> AiConfig.GEMINI_KEY_3
                AiKeyType.G4 -> AiConfig.GEMINI_KEY_4
                else -> AiConfig.GEMINI_KEY_1
            }
            GeminiLiveHelper.connect(
                apiKey = apiKey,
                targetLangCode = selectedLanguage.code.split("-")[0],
                onText = { geminiLiveTranscript = it.cleanMarkdown() },
                onStatus = { geminiLiveStatus = it }
            )
            GeminiLiveHelper.startStreaming(context)
        } else {
            GeminiLiveHelper.disconnect()
        }
        onDispose { GeminiLiveHelper.disconnect() }
    }
    
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    
    // បញ្ជីរូបភាពដែលបានថត (សម្រាប់ Normal Mode)
    val capturedImages = remember { mutableStateListOf<Bitmap>() }
    val translatedImages = remember { mutableStateMapOf<Int, Bitmap>() }
    val pagerState = rememberPagerState { capturedImages.size.coerceAtLeast(1) }

    var isAutoTranslateEnabled by remember { mutableStateOf(false) }
    var isAutoSaveEnabled by remember { mutableStateOf(false) }
    var isAutoScrollEnabled by remember { mutableStateOf(false) }
    var showMenu by remember { mutableStateOf(false) }
    var isSavingAll by remember { mutableStateOf(false) }
    var saveProgress by remember { mutableStateOf(0 to 0) }
    
    // Position offset for the zoom control panel
    var zoomPanelOffset by remember { mutableStateOf(Offset.Zero) }

    val photoFile = remember { File(context.cacheDir, "temp_scan.jpg") }
    val photoUri = remember { FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", photoFile) }

    // មុខងារបកប្រែទំព័របច្ចុប្បន្ន (សម្រាប់ Normal Mode)
    suspend fun translateCurrentPage() {
        val pageIndex = pagerState.currentPage
        if (pageIndex !in capturedImages.indices || isProcessing) return
        
        isProcessing = true
        translationProgress = 10f
        try {
            val bitmap = capturedImages[pageIndex]
            translationProgress = 20f
            processArPhotoshopTranslation(
                context = context,
                imageUrl = "",
                inputBitmap = bitmap,
                model = model,
                system = system,
                keyType = keyType,
                targetLang = selectedLanguage.name
            ) { result, _, _ ->
                translationProgress = 80f
                if (result != null) {
                    translatedImages[pageIndex] = result
                    isShowingOriginal = false
                    translationProgress = 100f
                }
                isProcessing = false
            }
        } catch (e: Exception) {
            isProcessing = false
        }
    }

    // មុខងារសម្រាប់ថត និងបកប្រែភ្លាមៗ (Freeze & Translate)
    fun captureAndTranslate() {
        val bitmap = previewView.bitmap // ចាប់យករូបភាពពី PreviewView ផ្ទាល់
        if (bitmap != null) {
            isArFrozen = true
            frozenOriginalBitmap = bitmap
            isShowingOriginal = false
            
            scope.launch {
                isProcessing = true
                arStatus = "កំពុងបកប្រែរូបភាពដែលបានថត..."
                processArPhotoshopTranslation(context, "", bitmap, model, system, keyType, selectedLanguage.name) { result, status, _ ->
                    if (result != null && status == "Success") {
                        frozenTranslatedBitmap = result
                        arStatus = ""
                        if (isAutoSaveEnabled) FirebaseHelper.saveBitmapToGallery(context, result, "Scan_Auto_${System.currentTimeMillis()}")
                    } else {
                        arStatus = "កំហុស៖ $status"
                    }
                    isProcessing = false
                }
            }
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            val bitmap = BitmapFactory.decodeFile(photoFile.absolutePath)
            bitmap?.let {
                val ei = ExifInterface(photoFile.absolutePath)
                val orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED)
                val rotated = when (orientation) {
                    ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(it, 90f)
                    ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(it, 180f)
                    ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(it, 270f)
                    else -> it
                }
                capturedImages.add(rotated)
                scope.launch { pagerState.animateScrollToPage(capturedImages.size - 1) }
            }
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            try {
                val inputStream = context.contentResolver.openInputStream(it)
                val bitmap = BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                
                bitmap?.let { b ->
                    val exInputStream = context.contentResolver.openInputStream(it)
                    val ei = exInputStream?.let { ExifInterface(it) }
                    val orientation = ei?.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_UNDEFINED) ?: ExifInterface.ORIENTATION_UNDEFINED
                    exInputStream?.close()
                    
                    val rotated = when (orientation) {
                        ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(b, 90f)
                        ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(b, 180f)
                        ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(b, 270f)
                        else -> b
                    }

                    if (isArMode) {
                        isArFrozen = true
                        frozenOriginalBitmap = rotated
                        isShowingOriginal = false
                        
                        scope.launch {
                            isProcessing = true
                            arStatus = "កំពុងបកប្រែរូបភាព..."
                            processArPhotoshopTranslation(context, "", rotated, model, system, keyType, selectedLanguage.name) { result, status, _ ->
                                if (result != null && status == "Success") {
                                    frozenTranslatedBitmap = result
                                    arStatus = ""
                                } else {
                                    arStatus = "កំហុស៖ $status"
                                }
                                isProcessing = false
                            }
                        }
                    } else {
                        capturedImages.add(rotated)
                        scope.launch { pagerState.animateScrollToPage(capturedImages.size - 1) }
                    }
                }
            } catch (e: Exception) {
                Log.e("ScannerScreen", "Gallery error: ${e.message}")
            }
        }
    }

    val pdfLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            scope.launch(kotlinx.coroutines.Dispatchers.IO) {
                try {
                    context.contentResolver.openFileDescriptor(it, "r")?.use { pfd ->
                        val renderer = PdfRenderer(pfd)
                        for (i in 0 until renderer.pageCount) {
                            val page = renderer.openPage(i)
                            val bitmap = Bitmap.createBitmap(page.width * 2, page.height * 2, Bitmap.Config.ARGB_8888)
                            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                            page.close()
                            
                            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                                capturedImages.add(bitmap)
                            }
                        }
                        renderer.close()
                        if (renderer.pageCount > 0) {
                            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
                                pagerState.animateScrollToPage(capturedImages.size - 1)
                            }
                        }
                    }
                } catch (e: Exception) {
                    Log.e("ScannerScreen", "PDF error: ${e.message}")
                }
            }
        }
    }

    LaunchedEffect(pagerState.currentPage) {
        if (isAutoTranslateEnabled && capturedImages.isNotEmpty() && !translatedImages.containsKey(pagerState.currentPage)) {
            translateCurrentPage()
            if (isAutoScrollEnabled && pagerState.currentPage < capturedImages.size - 1) {
                delay(2000)
                pagerState.animateScrollToPage(pagerState.currentPage + 1)
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (isArMode) "AR Live Translator" else "AI Book Scanner", fontWeight = FontWeight.Black) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                actions = {
                    val current = if (!isArMode && capturedImages.isNotEmpty()) pagerState.currentPage else -1
                    
                    if (isArMode) {
                        if (arBitmap != null) {
                            IconButton(onClick = { isShowingOriginal = !isShowingOriginal }) {
                                Icon(
                                    if (isShowingOriginal) Icons.Default.Translate else Icons.Default.VisibilityOff, 
                                    null, 
                                    tint = if(!isShowingOriginal) Color(0xFF4CAF50) else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    } else if (current != -1) {
                        if (translatedImages.containsKey(current)) {
                            IconButton(onClick = { isShowingOriginal = !isShowingOriginal }) {
                                Icon(
                                    if (isShowingOriginal) Icons.Default.Translate else Icons.Default.VisibilityOff, 
                                    null, 
                                    tint = if(!isShowingOriginal) Color(0xFF4CAF50) else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        IconButton(onClick = { 
                            val bitmap = translatedImages[current] ?: capturedImages[current]
                            FirebaseHelper.saveBitmapToGallery(context, bitmap, "Scan_$current")
                        }) {
                            Icon(Icons.Default.Save, null, tint = MaterialTheme.colorScheme.onSurface)
                        }
                    }
                    
                    // ប៊ូតុង Gemini 3.5 Live Translate
                    IconButton(onClick = { isGeminiLiveEnabled = !isGeminiLiveEnabled }) {
                        Icon(
                            if (isGeminiLiveEnabled) Icons.Default.Mic else Icons.Default.MicNone, 
                            null, 
                            tint = if (isGeminiLiveEnabled) Color(0xFF4CAF50) else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // ប៊ូតុងប្តូរទៅ AR Mode
                    IconButton(onClick = { isArMode = !isArMode }) {
                        Icon(if (isArMode) Icons.Default.PhotoCamera else Icons.Default.AutoAwesome, null, tint = if(isArMode) Color(0xFFFFC107) else MaterialTheme.colorScheme.onSurface)
                    }

                    // ប៊ូតុង ត្រេ៣ (Hamburger Menu) - Show Progress on Icon
                    IconButton(onClick = { showMenu = true }) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Menu, "Menu", tint = MaterialTheme.colorScheme.onSurface)
                            if (isSavingAll) {
                                CircularProgressIndicator(
                                    progress = { saveProgress.first.toFloat() / saveProgress.second.coerceAtLeast(1).toFloat() },
                                    modifier = Modifier.size(24.dp),
                                    color = Color(0xFFFFC107),
                                    strokeWidth = 2.dp
                                )
                            }
                        }
                    }

                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false },
                        modifier = Modifier.width(220.dp)
                    ) {
                        if (isSavingAll) {
                            DropdownMenuItem(
                                text = { 
                                    Column(Modifier.fillMaxWidth()) {
                                        Text("កំពុងរក្សាទុក... ${saveProgress.first} / ${saveProgress.second}", style = MaterialTheme.typography.labelSmall)
                                        LinearProgressIndicator(
                                            progress = { saveProgress.first.toFloat() / saveProgress.second.coerceAtLeast(1).toFloat() },
                                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                            color = Color(0xFFFFC107)
                                        )
                                    }
                                },
                                onClick = { }
                            )
                            HorizontalDivider(color = Color.White.copy(0.1f))
                        }
                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Auto Translate", modifier = Modifier.weight(1f))
                                    Switch(isAutoTranslateEnabled, { isAutoTranslateEnabled = it })
                                }
                            },
                            onClick = { }
                        )
                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Auto Save", modifier = Modifier.weight(1f))
                                    Switch(isAutoSaveEnabled, { isAutoSaveEnabled = it })
                                }
                            },
                            onClick = { }
                        )
                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("Auto Scroll", modifier = Modifier.weight(1f))
                                    Switch(isAutoScrollEnabled, { isAutoScrollEnabled = it })
                                }
                            },
                            onClick = { }
                        )
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(0.1f))
                        DropdownMenuItem(
                            text = { Text("រក្សាទុកក្នុងទូរស័ព្ទ (Gallery)") },
                            onClick = {
                                val currentIdx = pagerState.currentPage
                                if (currentIdx in capturedImages.indices) {
                                    val bitmap = translatedImages[currentIdx] ?: capturedImages[currentIdx]
                                    FirebaseHelper.saveBitmapToGallery(context, bitmap, "Scan_$currentIdx")
                                }
                                showMenu = false
                            },
                            leadingIcon = { Icon(Icons.Default.Download, null, tint = Color(0xFFFFC107)) }
                        )
                        DropdownMenuItem(
                            text = { Text("រក្សាទុកទាំងអស់ (Gallery)") },
                            onClick = {
                                isSavingAll = true
                                showMenu = false
                                scope.launch {
                                    capturedImages.forEachIndexed { index, bitmap ->
                                        saveProgress = (index + 1) to capturedImages.size
                                        val toSave = translatedImages[index] ?: bitmap
                                        FirebaseHelper.saveBitmapToGallery(context, toSave, "Scan_All_$index")
                                        delay(100)
                                    }
                                    isSavingAll = false
                                }
                            },
                            leadingIcon = { Icon(Icons.Default.CloudDownload, null, tint = Color(0xFFFFC107)) }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            if (!isArMode) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    FloatingActionButton(onClick = { pdfLauncher.launch("application/pdf") }) {
                        Icon(Icons.Default.PictureAsPdf, "PDF")
                    }
                    FloatingActionButton(onClick = { galleryLauncher.launch("image/*") }) {
                        Icon(Icons.Default.PhotoLibrary, null)
                    }
                    FloatingActionButton(onClick = { cameraLauncher.launch(photoUri) }) {
                        Icon(Icons.Default.AddAPhoto, null)
                    }
                }
            }
        }
    ) { padding ->
        Box(Modifier
            .padding(padding)
            .fillMaxSize()
            .background(Color.Black)) {
            if (isArMode) {
                // --- AR MODE: Camera Preview or Frozen Image ---
                if (!isArFrozen) {
                    AndroidView(
                        factory = { previewView },
                        modifier = Modifier.fillMaxSize(),
                        update = { pv ->
                            val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
                            cameraProviderFuture.addListener({
                                val cameraProvider = cameraProviderFuture.get()
                                val preview = Preview.Builder().build().also { it.setSurfaceProvider(pv.surfaceProvider) }
                                try {
                                    cameraProvider.unbindAll()
                                    cameraProvider.bindToLifecycle(lifecycleOwner, cameraSelector, preview)
                                } catch (e: Exception) { }
                            }, ContextCompat.getMainExecutor(context))
                        }
                    )
                } else {
                    // បង្ហាញរូបភាពដែលបានស្កុប (Frozen View)
                    Box(Modifier.fillMaxSize()) {
                        frozenOriginalBitmap?.let {
                            Image(
                                bitmap = it.asImageBitmap(),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Fit
                            )
                        }
                        
                        if (!isShowingOriginal) {
                            frozenTranslatedBitmap?.let {
                                Image(
                                    bitmap = it.asImageBitmap(),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        }
                    }
                }
                
                // ប៊ូតុងបញ្ជាសម្រាប់ AR Mode (ថត ឬ ត្រឡប់ទៅ Live)
                Box(Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 40.dp)
                    .fillMaxWidth(), contentAlignment = Alignment.Center) {
                    if (!isArFrozen) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(40.dp)
                        ) {
                            // ប៊ូតុង Upload រូបភាព (Gallery)
                            IconButton(
                                onClick = { galleryLauncher.launch("image/*") },
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
                            ) {
                                Icon(Icons.Default.PhotoLibrary, null, tint = Color.White, modifier = Modifier.size(28.dp))
                            }

                            // ប៊ូតុងថត (Shutter)
                            FloatingActionButton(
                                onClick = { captureAndTranslate() },
                                containerColor = Color.White,
                                contentColor = Color.Black,
                                shape = CircleShape,
                                modifier = Modifier
                                    .size(72.dp)
                                    .border(4.dp, Color.White.copy(0.3f), CircleShape)
                            ) {
                                Icon(Icons.Default.CameraAlt, null, modifier = Modifier.size(36.dp))
                            }

                            // ប៊ូតុងប្តូរកាមេរ៉ា
                            IconButton(
                                onClick = { 
                                    cameraSelector = if (cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) 
                                        CameraSelector.DEFAULT_FRONT_CAMERA 
                                    else CameraSelector.DEFAULT_BACK_CAMERA 
                                },
                                modifier = Modifier
                                    .size(56.dp)
                                    .background(Color.White.copy(alpha = 0.2f), CircleShape)
                            ) {
                                Icon(Icons.Default.FlipCameraAndroid, null, tint = Color.White, modifier = Modifier.size(28.dp))
                            }
                        }
                    } else {
                        // ប៊ូតុងត្រឡប់ទៅ Live វិញ
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            FloatingActionButton(
                                onClick = { 
                                    isArFrozen = false
                                    frozenOriginalBitmap = null
                                    frozenTranslatedBitmap = null
                                    arStatus = ""
                                },
                                containerColor = Color(0xFFFFC107),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Refresh, null)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Live ឡើងវិញ", fontWeight = FontWeight.Bold)
                                }
                            }
                            
                            // ប៊ូតុង Save រូបភាពដែលបានបកប្រែរួច
                            if (frozenTranslatedBitmap != null) {
                                FloatingActionButton(
                                    onClick = { FirebaseHelper.saveBitmapToGallery(context, frozenTranslatedBitmap!!, "AR_Scan_${System.currentTimeMillis()}") },
                                    containerColor = Color(0xFF4CAF50)
                                ) {
                                    Icon(Icons.Default.Save, null, tint = Color.White)
                                }
                            }
                        }
                    }
                }
                
                if (isProcessing) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center), color = Color(0xFFFFC107))
                }
                
                if (arStatus.isNotEmpty()) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(top = 100.dp),
                        color = Color.Black.copy(0.6f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(arStatus, color = Color.White, modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), fontSize = 12.sp)
                    }
                }

                // បង្ហាញអត្ថបទបកប្រែសំឡេង Gemini Live (Overlay)
                if (isGeminiLiveEnabled && geminiLiveTranscript.isNotEmpty()) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 16.dp)
                            .padding(horizontal = 32.dp),
                        color = Color.Black.copy(0.7f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Translate, null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(geminiLiveTranscript, color = Color.White, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                        }
                    }
                }
            } else {
                // --- NORMAL MODE: Captured Pages ---
                if (capturedImages.isEmpty()) {
                    Text("សូមថតរូបមេរៀន", color = Color.Gray, modifier = Modifier.align(Alignment.Center))
                } else {
                    Box(Modifier.fillMaxSize()) {
                        HorizontalPager(state = pagerState) { page ->
                            WorkbookPageItem(
                                url = "scan_$page",
                                originalBitmap = capturedImages[page],
                                translatedBitmap = translatedImages[page],
                                isShowingOriginal = isShowingOriginal || !translatedImages.containsKey(page)
                            )
                        }

                        // ប៊ូតុងប្តូរទំព័រ (Overlay Side Arrows)
                        if (pagerState.currentPage > 0) {
                            IconButton(
                                onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } },
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(0.2f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.NavigateBefore, null, tint = Color.White, modifier = Modifier.size(36.dp))
                            }
                        }
                        if (pagerState.currentPage < capturedImages.size - 1) {
                            IconButton(
                                onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(0.2f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.NavigateNext, null, tint = Color.White, modifier = Modifier.size(36.dp))
                            }
                        }
                    }
                }
            }

            // --- UI ត្រួតពីលើ (Language & Translation Controls) ---
            if (isArMode || capturedImages.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = if (isArMode) 32.dp else 80.dp) // ខ្ពស់ជាង FAB បន្តិចបើនៅ Normal Mode
                        .padding(horizontal = 16.dp),
                    color = Color.Black.copy(0.7f),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Row(
                        Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // ប៊ូតុងជ្រើសរើសភាសា
                        Box {
                            IconButton(onClick = { showLanguagePopup = true }, modifier = Modifier.size(36.dp)) {
                                Text(selectedLanguage.flag, fontSize = 20.sp)
                            }
                            DropdownMenu(
                                expanded = showLanguagePopup,
                                onDismissRequest = { showLanguagePopup = false },
                                modifier = Modifier.background(Color(0xFF1E293B))
                            ) {
                                SupportedLanguages.forEach { lang ->
                                    DropdownMenuItem(
                                        text = { 
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(lang.flag, fontSize = 18.sp)
                                                Spacer(Modifier.width(12.dp))
                                                Text(lang.name, color = Color.White)
                                            }
                                        },
                                        onClick = { 
                                            selectedLanguage = lang
                                            showLanguagePopup = false
                                        }
                                    )
                                }
                            }
                        }

                        // ប៊ូតុងបកប្រែសម្រាប់ Normal Mode
                        if (!isArMode && capturedImages.isNotEmpty()) {
                            val isPageTranslated = translatedImages.containsKey(pagerState.currentPage)
                            Button(
                                onClick = { scope.launch { translateCurrentPage() } },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isPageTranslated) Color(0xFF4CAF50) else Color(0xFFFFC107)
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                modifier = Modifier.height(36.dp)
                            ) {
                                if (isProcessing) {
                                    Box(contentAlignment = Alignment.Center) {
                                        CircularProgressIndicator(
                                            progress = { translationProgress / 100f },
                                            modifier = Modifier.size(24.dp),
                                            color = Color.White,
                                            strokeWidth = 2.dp
                                        )
                                        Text(
                                            text = "${translationProgress.toInt()}%",
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )
                                    }
                                } else {
                                    Icon(Icons.Default.Translate, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text(if (isPageTranslated) "Re-Translate" else "Translate", fontSize = 12.sp)
                                }
                            }
                            
                            // ប៊ូតុងលុបរូបដែលថតខុស
                            IconButton(onClick = { 
                                val idx = pagerState.currentPage
                                if (idx in capturedImages.indices) {
                                    capturedImages.removeAt(idx)
                                    val updates = mutableMapOf<Int, Bitmap>()
                                    translatedImages.forEach { (k, v) ->
                                        if (k < idx) updates[k] = v
                                        else if (k > idx) updates[k - 1] = v
                                    }
                                    translatedImages.clear()
                                    translatedImages.putAll(updates)
                                }
                            }, modifier = Modifier.size(36.dp)) {
                                Icon(Icons.Default.Delete, null, tint = Color.White.copy(0.7f))
                            }
                        } else if (isArMode) {
                            Text("Auto-Translating to ${selectedLanguage.name}", color = Color.White, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp))
                        }
                    }
                }
            }


        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModelSelectionDialog(
    currentModel: AiModelType,
    onModelSelected: (AiModelType) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(Modifier.fillMaxSize()) {
                TopAppBar(
                    title = { Text("ជ្រើសរើសម៉ូដែល AI", fontWeight = FontWeight.Black) },
                    navigationIcon = {
                        IconButton(onClick = onDismiss) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
                    },
                    actions = {
                        IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, null) }
                    }
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val availableModels = AiModelType.entries.filter { 
                        HomeCacheStore.allowedModels.isEmpty() || HomeCacheStore.allowedModels.contains(it.name) 
                    }
                    
                    items(availableModels) { model ->
                        val isSelected = model == currentModel
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                onModelSelected(model)
                                onDismiss()
                            },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                            ),
                            border = if (isSelected) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            ListItem(
                                headlineContent = { Text(model.displayName, fontWeight = FontWeight.Bold) },
                                supportingContent = { 
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(4.dp)
                                        ) {
                                            Text(
                                                model.provider, 
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(Modifier.width(8.dp))
                                        Text("Model ID: ${model.modelId}", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                                    }
                                },
                                leadingContent = {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .background(
                                                if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.1f) else Color.Gray.copy(alpha = 0.1f),
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AutoAwesome,
                                            contentDescription = null,
                                            tint = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                },
                                trailingContent = {
                                    if (isSelected) {
                                        Icon(Icons.Default.CheckCircle, null, tint = MaterialTheme.colorScheme.primary)
                                    }
                                },
                                colors = ListItemDefaults.colors(containerColor = Color.Transparent)
                            )
                        }
                    }
                }
            }
        }
    }
}




@Composable
fun ModelDetailRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
        Icon(icon, null, modifier = Modifier.size(14.dp), tint = Color.Gray)
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
    }
}








@Composable
fun VoiceWaveform(isActive: Boolean) {
    val infiniteTransition = rememberInfiniteTransition(label = "waveform")
    val animProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "anim"
    )

    Canvas(modifier = Modifier.size(200.dp, 80.dp)) {
        val width = size.width
        val height = size.height
        val centerY = height / 2
        val barCount = 30
        val barWidth = width / barCount * 0.6f
        val gap = width / barCount * 0.4f

        repeat(barCount) { i ->
            val relativePos = i.toFloat() / barCount
            val factor = if (isActive) {
                Math.sin((relativePos + animProgress) * 2 * Math.PI).toFloat().absoluteValue
            } else {
                0.1f
            }
            
            val barHeight = (height * 0.8f * factor).coerceAtLeast(4.dp.toPx())
            val x = i * (barWidth + gap)
            
            drawRoundRect(
                color = if (isActive) Color(0xFF1967D2) else Color.LightGray,
                topLeft = Offset(x, centerY - barHeight / 2),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4.dp.toPx())
            )
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YoutubeLiveTranslatorScreen(
    initialModel: AiModelType,
    currentLanguage: String,
    wvTextZoom: Int = 100,
    wvDesktop: Boolean = false,
    wvHW: Boolean = true,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val scope = rememberCoroutineScope()
    
    var isSettingsOpen by remember { mutableStateOf(false) }
    var selectedModel by remember { mutableStateOf(initialModel) }
    var systemInstruction by remember { mutableStateOf("You are a professional 'Simultaneous Interpreter'. The user is watching a YouTube video. Your job is to translate speech/text into the target language naturally. Be concise.") }
    var selectedLanguage by remember { mutableStateOf(SupportedLanguages.find { it.code.startsWith(currentLanguage) } ?: SupportedLanguages[0]) }
    
    var urlInput by remember { mutableStateOf("https://m.youtube.com") }
    var webView: WebView? by remember { mutableStateOf(null) }
    var isTranslating by remember { mutableStateOf(false) }
    var translatedText by remember { mutableStateOf("") }
    var liveStatus by remember { mutableStateOf("Ready") }

    var customView by remember { mutableStateOf<android.view.View?>(null) }
    var customViewCallback by remember { mutableStateOf<WebChromeClient.CustomViewCallback?>(null) }

    val ttsBridge = remember { TtsBridge(context) }
    var isModelSelectionOpen by remember { mutableStateOf(false) }

    if (isModelSelectionOpen) {
        ModelSelectionDialog(
            currentModel = selectedModel,
            onModelSelected = { selectedModel = it },
            onDismiss = { isModelSelectionOpen = false }
        )
    }

    DisposableEffect(Unit) { onDispose { ttsBridge.destroy() } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    TextField(
                        value = urlInput,
                        onValueChange = { urlInput = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Search or enter YouTube URL") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                        keyboardActions = KeyboardActions(onGo = { webView?.loadUrl(if (urlInput.startsWith("http")) urlInput else "https://www.youtube.com/results?search_query=$urlInput") }),
                        colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent)
                    )
                },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                actions = {
                    IconButton(onClick = { isSettingsOpen = !isSettingsOpen }) {
                        Icon(if (isSettingsOpen) Icons.Default.ChevronRight else Icons.Default.Settings, null)
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { isTranslating = !isTranslating },
                containerColor = if (isTranslating) Color.Red else MaterialTheme.colorScheme.primary
            ) {
                Icon(if (isTranslating) Icons.Default.Stop else Icons.Default.Translate, null)
            }
        }
    ) { padding ->
        Row(Modifier
            .padding(padding)
            .fillMaxSize()) {
            Box(Modifier
                .weight(1f)
                .fillMaxHeight()) {
                AndroidView(
                    factory = { ctx ->
                        WebView(ctx).apply {
                            configureAppWebView(ttsBridge, null, wvTextZoom, wvDesktop, wvHW, AiQuizStore.isHtmlTtsEnabled, ttsBridge.speechRate)
                            webChromeClient = object : WebChromeClient() {
                                override fun onShowCustomView(view: android.view.View?, callback: WebChromeClient.CustomViewCallback?) {
                                    if (customView != null) {
                                        callback?.onCustomViewHidden()
                                        return
                                    }
                                    customView = view
                                    customViewCallback = callback
                                    // ប្តូរទៅ Landscape ពេល Fullscreen
                                    (context as? Activity)?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                                }

                                override fun onHideCustomView() {
                                    customView = null
                                    customViewCallback?.onCustomViewHidden()
                                    customViewCallback = null
                                    // ត្រឡប់មកធម្មតាវិញ
                                    (context as? Activity)?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                                }
                            }
                            loadUrl(urlInput)
                            webView = this
                        }
                    },
                    update = { view ->
                        view.evaluateJavascript("window.isAndroidTtsEnabled = ${AiQuizStore.isHtmlTtsEnabled};", null)
                        view.evaluateJavascript("window.speechRate = ${ttsBridge.speechRate};", null)
                    },
                    modifier = Modifier.fillMaxSize()
                )

                if (customView != null) {
                    androidx.compose.ui.window.Dialog(
                        onDismissRequest = { 
                            customView = null
                            customViewCallback?.onCustomViewHidden()
                            customViewCallback = null
                            (context as? Activity)?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                        },
                        properties = androidx.compose.ui.window.DialogProperties(
                            usePlatformDefaultWidth = false,
                            dismissOnBackPress = true,
                            dismissOnClickOutside = false
                        )
                    ) {
                        // បង្ហាញ CustomView (វីដេអូ) ពេញអេក្រង់
                        AndroidView(
                            factory = { _ ->
                                android.widget.FrameLayout(context).apply {
                                    layoutParams = android.widget.FrameLayout.LayoutParams(
                                        android.widget.FrameLayout.LayoutParams.MATCH_PARENT,
                                        android.widget.FrameLayout.LayoutParams.MATCH_PARENT
                                    )
                                    setBackgroundColor(android.graphics.Color.BLACK)
                                    // បន្ថែម View វីដេអូចូល
                                    (customView?.parent as? android.view.ViewGroup)?.removeView(customView)
                                    addView(customView)
                                }
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                        
                        // លាក់ Status Bar ពេល Fullscreen
                        DisposableEffect(Unit) {
                            val activity = context as? Activity
                            val window = activity?.window
                            window?.addFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN)
                            onDispose {
                                window?.clearFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN)
                            }
                        }
                    }
                }

                if (isTranslating) {
                    LaunchedEffect(Unit) {
                        val recognizer = TextRecognition.getClient(KoreanTextRecognizerOptions.Builder().build())
                        while (isTranslating) {
                            webView?.let { view ->
                                val videoHeight = (view.height * 0.4).toInt() 
                                val bitmap = Bitmap.createBitmap(view.width, videoHeight, Bitmap.Config.ARGB_8888)
                                val canvas = android.graphics.Canvas(bitmap)
                                view.draw(canvas)
                                
                                try {
                                    val visionText = recognizer.process(InputImage.fromBitmap(bitmap, 0)).await()
                                    val cleanText = visionText.textBlocks.maxByOrNull { it.text.length }?.text?.trim() ?: ""

                                    if (cleanText.isNotEmpty() && cleanText.length > 3) {
                                        liveStatus = "Interpreting..."
                                        val response = OpenAiHelper.sendMessage(
                                            model = selectedModel,
                                            sys = "$systemInstruction Target Language: ${selectedLanguage.name}",
                                            msgs = listOf(ChatMessage(cleanText, true)),
                                            keyType = AiKeyType.AUTO
                                        ) { }
                                        
                                        if (response.isNotEmpty() && !response.startsWith("Error")) {
                                            val cleaned = response.cleanMarkdown()
                                            translatedText = cleaned
                                            ttsBridge.speak(cleaned, selectedLanguage.code)
                                        }
                                    }
                                } catch (e: Exception) { }
                                bitmap.recycle()
                            }
                            delay(2500)
                        }
                        recognizer.close()
                    }
                }

                if (translatedText.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 100.dp)
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Transparent,
                                        Color.Black.copy(0.8f)
                                    )
                                )
                            )
                            .padding(20.dp)
                    ) {
                        Text(
                            text = translatedText,
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, shadow = androidx.compose.ui.graphics.Shadow(Color.Black, Offset(2f, 2f), 4f)),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            }

            // Sidebar
            AnimatedVisibility(
                visible = isSettingsOpen,
                enter = expandHorizontally(expandFrom = Alignment.End),
                exit = shrinkHorizontally(shrinkTowards = Alignment.End)
            ) {
                Surface(
                    modifier = Modifier
                        .width(300.dp)
                        .fillMaxHeight(),
                    color = Color(0xFFF8F9FA),
                    border = BorderStroke(1.dp, Color.LightGray.copy(0.3f))
                ) {
                    Column(Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())) {
                        Text("Run settings", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(24.dp))
                        
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, Color.LightGray.copy(0.5f)),
                            onClick = { isModelSelectionOpen = true }
                        ) {
                            Column(Modifier.padding(12.dp)) {
                                Text(selectedModel.displayName, fontWeight = FontWeight.Bold)
                                Text("Real-time translation.", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                            }
                        }

                        Spacer(Modifier.height(24.dp))
                        Text("Target Language", fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        Spacer(Modifier.height(8.dp))
                        
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(SupportedLanguages) { lang ->
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (selectedLanguage == lang) MaterialTheme.colorScheme.primary.copy(
                                                0.2f
                                            ) else Color.Transparent
                                        )
                                        .border(
                                            2.dp,
                                            if (selectedLanguage == lang) MaterialTheme.colorScheme.primary else Color.Transparent,
                                            CircleShape
                                        )
                                        .clickable { selectedLanguage = lang },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(lang.flag, fontSize = 24.sp)
                                }
                            }
                        }
                        
                        Text(selectedLanguage.name, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 4.dp))

                        Spacer(Modifier.height(24.dp))
                        Text("System instructions", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                        OutlinedTextField(
                            value = systemInstruction,
                            onValueChange = { systemInstruction = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                        )
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeminiLiveScreen(
    initialModel: AiModelType,
    currentLanguage: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val scope = rememberCoroutineScope()
    
    // បញ្ជីត្រេ (Threads/Scenarios) សម្រាប់ហាត់និយាយ
    var scenarios by remember { mutableStateOf(listOf(
        SpeakingScenario(
            "general", 
            "💬 ជជែកទូទៅ", 
            "ជជែកលេងទូទៅជាមួយ Gemini (General Chat)", 
            "안녕하세요! ថ្ងៃនេះតើអ្នកចង់ហាត់និយាយអំពីអ្វីដែរ?",
            "You are a friendly AI assistant. Talk naturally like a human."
        ),
        SpeakingScenario(
            "kiip_thread_3_p1", 
            "🚗 ភាគ ១៖ ចរាចរណ៍", 
            "구술시험 AI part1: គ្រោះថ្នាក់ចរាចរណ៍ (Traffic Accident)", 
            "안녕하세요! ឥឡូវយើងចាប់ផ្តើមហាត់សម 구술시험 ភាគ១ អំពីគ្រោះថ្នាក់ចរាចរណ៍។ 무슨 사건에 대한 그림입니까?",
            """You are a professional KIIP Speaking Examiner. We are practicing "Thread 3: Traffic Accident (Part 1)". 
               IMPORTANT: Always speak in Korean first, then provide a natural Khmer translation immediately after.
               Example: "안녕하세요. សួស្តី។"
               Ask questions based on the reference image one by one.""".trimIndent(),
            null,
            null,
            listOf(
                "교통사고가 난 것에 대한 그림입니다. វាជារូបភាពអំពីការកើតមានគ្រោះថ្នាក់ចរាចរណ៍។",
                "119나 112에 신고해야 합니다. ត្រូវរាយការណ៍ទៅលេខ ១១៩ ឬ ១១២។",
                "구급대원들은 다친 사람을 옮기려고 하고 있습니다. ក្រុមសង្គ្រោះបន្ទាន់កំពុងព្យាយាមសែងអ្នករបួស។",
                "뒤េ 오던 차가 앞에 있는 차를 박았습니다. ឡានដែលមកពីក្រោយបានបុកឡានខាងមុខ។",
                "저는 사고가 난 것을 직접 본 적이 있어요. ខ្ញុំធ្លាប់ឃើញគ្រោះថ្នាក់ចរាចរណ៍ដោយផ្ទាល់។"
            )
        ),
        SpeakingScenario(
            "kiip_thread_3_p2", 
            "🤵 ភាគ ២៖ អាពាហ៍ពិពាហ៍", 
            "구술시험 AI part2: អាពាហ៍ពិពាហ៍ (Wedding Ceremony)", 
            "안녕하세요! ឥឡូវយើងបន្តទៅហាត់សម 구술시험 ភាគ២ អំពីអាពាហ៍ពិពាហ៍ (결혼식)។ 그림은 어떤 장면입니까? 순서대로 말해 보십시오.",
            """You are a professional KIIP Speaking Examiner. We are practicing "Thread 3: Wedding Ceremony (Part 2)". 
               IMPORTANT: Always speak in Korean first, then provide a natural Khmer translation immediately after.
               Ask questions based on the reference image one by one.""".trimIndent(),
            null,
            null,
            listOf(
                "결혼식을 하는 장면입니다. វាជាទិដ្ឋភាពនៃពិធីមង្គលការ។",
                "집도 구하고 가구도 사야 합니다. ត្រូវរកផ្ទះ និងទិញគ្រឿងសង្ហារឹម។",
                "신랑과 신부가 식장에 들어갑니다. កូនកំលោះនិងកូនក្រមុំដើរចូលក្នុងរោងពិធី។",
                "사진을 찍습니다. ថតរូបអនុស្សាវរីយ៍។",
                "한국은 결혼식을 하루만 합니다. នៅកូរ៉េ គេធ្វើពិធីមង្គលការតែមួយថ្ងៃប៉ុណ្ណោះ។"
            )
        ),
        SpeakingScenario(
            "kiip_thread_3_p3", 
            "💰 ភាគ ៣៖ តម្លៃទំនិញ", 
            "구술시험 AI part3: តម្លៃទំនិញ និងសេដ្ឋកិច្ច (Cost of Living)", 
            "안녕하세요! ឥឡូវយើងបន្តទៅហាត់សម 구술시험 ភាគ៣ អំពីតម្លៃទំនិញ (물가)។ 그림은 어떤 장면입니까?",
            """You are a professional KIIP Speaking Examiner. We are practicing "Thread 3: Cost of Living/Prices (Part 3)". 
               IMPORTANT: Always speak in Korean first, then provide a natural Khmer translation immediately after.
               Ask questions based on the reference image one by one.""".trimIndent(),
            null,
            null,
            listOf(
                "가격이 너무 비싸서 깜짝 놀랐습니다. តម្លៃថ្លៃពេកធ្វើឱ្យខ្ញុំភ្ញាក់ផ្អើលយ៉ាងខ្លាំង។",
                "물가가 많이 올랐습니다. តម្លៃទំនិញបានឡើងថ្លៃខ្ពស់។",
                "고기나 채소 가격이 올랐습니다. តម្លៃសាច់ និងបន្លែបានឡើងថ្លៃ។",
                "음식 가격이 내렸으면 좋겠습니다. ចង់ឱ្យតម្លៃអាហារចុះថោកជាងនេះ។",
                "기분이 좋을 것 같습니다. នឹងមានអារម្មណ៍ល្អប្រសើរ។"
            )
        ),
        SpeakingScenario(
            "kiip_thread_3_p4", 
            "🏠 ភាគ ៤៖ ការរកផ្ទះ", 
            "구술시험 AI part4: ការស្វែងរកផ្ទះ (Housing & Real Estate)", 
            "안녕하세요! ឥឡូវយើងបន្តទៅហាត់សម 구술시험 ភាគ៤ អំពីការស្វែងរកផ្ទះ (집 구하기)។ 그림은 어떤 장면입니까?",
            """You are a professional KIIP Speaking Examiner. We are practicing "Thread 3: Housing and Real Estate (Part 4)". 
               IMPORTANT: Always speak in Korean first, then provide a natural Khmer translation immediately after.
               Ask questions based on the reference image one by one.""".trimIndent(),
            null,
            null,
            listOf(
                "살 집을 구하는 장면입니다. ជាទិដ្ឋភាពនៃការស្វែងរកផ្ទះសម្រាប់រស់នៅ។",
                "부동산에 가서 물어봤습니다. បានទៅសួរនៅទីភ្នាក់ងារអចលនទ្រព្យ។",
                "조용하고 안전한 것이 중요합니다. ភាពស្ងប់ស្ងាត់និងសុវត្ថិភាពគឺជារឿងសំខាន់។",
                "관리비를 확인해야 합니다. ត្រូវពិនិត្យមើលថ្លៃសេវាគ្រប់គ្រង។",
                "마트가 많지 않아서 불편합니다. មិនសូវមានផ្សារទំនើបនៅក្បែរទេ នាំឱ្យពិបាកបន្តិច។"
            )
        ),
        SpeakingScenario(
            "kiip_thread_3_p5", 
            "💼 ភាគ ៥៖ ការរកការងារ", 
            "구술시험 AI part5: ការស្វែងរកការងារ (Employment & Jobs)", 
            "안녕하세요! ឥឡូវយើងបន្តទៅហាត់សម 구술시험 ភាគ៥ អំពីការស្វែងរកការងារ (취업)។ 그림은 어떤 장면입니까?",
            """You are a professional KIIP Speaking Examiner. We are practicing "Thread 3: Employment and Job Seeking (Part 5)". 
               IMPORTANT: Always speak in Korean first, then provide a natural Khmer translation immediately after.
               Ask questions based on the reference image one by one.""".trimIndent(),
            null,
            null,
            listOf(
                "취업을 위해 열심히 준비하고 있습니다. កំពុងរៀបចំខ្លួនយ៉ាងសកម្មដើម្បីរកការងារធ្វើ។",
                "외국어 실력을 키워야 합니다. ត្រូវតែពង្រឹងសមត្ថភាពភាសាបរទេស។",
                "번역이나 통역을 하고 싶습니다. ចង់ធ្វើការជាអ្នកបកប្រែអត្ថបទ ឬអ្នកបកប្រែផ្ទាល់មាត់।",
                "회사 분위기가 중요합니다. បរិយាកាសនៅក្នុងក្រុមហ៊ុនគឺជារឿងសំខាន់។",
                "면접 때는 긴장했습니다. នៅពេលសម្ភាសន៍ ខ្ញុំមានអារម្មណ៍ភ័យខ្លាំងណាស់។"
            )
        )
    )) }

    LaunchedEffect(Unit) {
        FirebaseHelper.fetchSpeakingScenarios { fbScenarios ->
            if (fbScenarios.isNotEmpty()) {
                scenarios = listOf(scenarios[0]) + fbScenarios
            }
        }
    }
    
    var selectedScenario by remember { mutableStateOf(scenarios[0]) }
    
    // Update selection if scenarios list changes
    LaunchedEffect(scenarios) {
        val existing = scenarios.find { it.id == selectedScenario.id }
        if (existing != null) {
            selectedScenario = existing
        }
    }

    var isSettingsOpen by remember { mutableStateOf(false) }
    var selectedModel by remember { mutableStateOf(initialModel) }
    var systemInstruction by remember { mutableStateOf(selectedScenario.systemPrompt) }
    var selectedLanguage by remember { mutableStateOf(SupportedLanguages.find { it.code.startsWith(currentLanguage) } ?: SupportedLanguages[0]) }
    var isEchoEnabled by remember { mutableStateOf(false) }
    
    var isTalking by remember { mutableStateOf(false) }
    
    // Image loading for cloud scenarios
    var scenarioBitmap by remember { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(selectedScenario) {
        scenarioBitmap = null
        if (selectedScenario.imageUrl != null) {
            scenarioBitmap = FirebaseHelper.downloadImageAsBitmap(selectedScenario.imageUrl!!)
        }
    }
    var isSharingScreen by remember { mutableStateOf(false) }
    var isMuted by remember { mutableStateOf(false) }
    var isModelSelectionOpen by remember { mutableStateOf(false) }
    var isContinuousMode by remember { mutableStateOf(true) }
    var speechRate by remember { mutableFloatStateOf(1.0f) }
    
    // Subtitle & Hint States
    var showAiSubtitles by rememberSaveable { mutableStateOf(true) }
    var showAnswerHints by rememberSaveable { mutableStateOf(false) }
    var currentHintIndex by remember { mutableIntStateOf(0) }
    
    if (isModelSelectionOpen) {
        ModelSelectionDialog(
            currentModel = selectedModel,
            onModelSelected = { selectedModel = it },
            onDismiss = { isModelSelectionOpen = false }
        )
    }

    // Conversation States
    var liveStatus by remember { mutableStateOf("Ready to talk") }
    var userTranscript by remember { mutableStateOf("") }
    var aiResponseText by remember { mutableStateOf("") }
    val conversationHistory = remember { mutableStateListOf<ChatMessage>() }
    var isHoldingMic by remember { mutableStateOf(false) }
    var pendingSpeechBuffer by remember { mutableStateOf("") }
    var isAiProcessing by remember { mutableStateOf(false) }

    // TTS & STT Setup
    val ttsBridge = remember { TtsBridge(context) }
    
    // Update TTS speed when slider changes
    LaunchedEffect(speechRate) {
        ttsBridge.setSpeechRate(speechRate)
    }
    
    val speechRecognizer = remember { SpeechRecognizer.createSpeechRecognizer(context) }
    val recognizerIntent = remember(selectedLanguage) {
        Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, selectedLanguage.code)
            // បង្ខំឱ្យប្រើតែភាសាដែលបានជ្រើសរើស (Force strict language usage)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, selectedLanguage.code)
            putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, true)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, context.packageName)
            
            // បង្កើនរយះពេលស្តាប់ឱ្យបានវែងជាងមុន (Increase listening duration for more natural flow)
            // កំណត់ឱ្យឈប់ស្តាប់លុះត្រាតែស្ងាត់លើសពី ១០ វិនាទី (Timeout after 10 seconds of silence)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS, 10000L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS, 10000L)
            putExtra(RecognizerIntent.EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS, 3000L)
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsBridge.destroy()
            speechRecognizer.destroy()
        }
    }

    fun processUserSpeech(finalText: String) {
        val trimmed = finalText.trim()
        if (trimmed.isEmpty() || isAiProcessing) return
        isAiProcessing = true
        userTranscript = trimmed
        conversationHistory.add(ChatMessage(trimmed, true))
        scope.launch {
            liveStatus = "Thinking..."
            val response = OpenAiHelper.sendMessage(
                model = selectedModel,
                sys = "$systemInstruction Target Language: ${selectedLanguage.name}",
                msgs = conversationHistory.toList(),
                keyType = AiKeyType.AUTO
            ) { chunk ->
                aiResponseText = chunk
                liveStatus = "Speaking..."
            }
            aiResponseText = response
            conversationHistory.add(ChatMessage(response, false))
            
            // ស្វែងរក Index នៃ Hint បន្ទាប់
            if (selectedScenario.hints.isNotEmpty()) {
                currentHintIndex = (currentHintIndex + 1) % selectedScenario.hints.size
            }
            
            if (AiQuizStore.isHtmlTtsEnabled) {
                ttsBridge.speak(response, selectedLanguage.code)
            }
            liveStatus = "Speaking..."
            isAiProcessing = false
            pendingSpeechBuffer = ""
        }
    }

    fun startListening() {
        ttsBridge.stop()
        pendingSpeechBuffer = ""
        userTranscript = ""
        try {
            speechRecognizer.startListening(recognizerIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        liveStatus = "Listening..."
        isTalking = true
    }

    fun stopListening() {
        try {
            speechRecognizer.stopListening()
        } catch (e: Exception) {
            e.printStackTrace()
        }
        isTalking = false
        if (!isHoldingMic && pendingSpeechBuffer.trim().isNotEmpty() && !isAiProcessing) {
            processUserSpeech(pendingSpeechBuffer)
        }
    }

    LaunchedEffect(Unit) {
        ttsBridge.onSpeechFinished = {
            if (isContinuousMode && isTalking) {
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                    if (isTalking && !isMuted) {
                        startListening()
                    }
                }, 500)
            }
        }
    }

    speechRecognizer.setRecognitionListener(object : RecognitionListener {
        override fun onReadyForSpeech(params: Bundle?) {}
        override fun onBeginningOfSpeech() {}
        override fun onRmsChanged(rmsdB: Float) {}
        override fun onBufferReceived(buffer: ByteArray?) {}
        override fun onEndOfSpeech() { 
            if (!isTalking && !isHoldingMic) liveStatus = "Thinking..." 
        }
        override fun onError(error: Int) { 
            // បើនៅតែសង្កត់ប៊ូតុងជាប់ តែមានបញ្ហា Timeout ឬ No Match ឱ្យវាចាប់ផ្តើមស្តាប់ឡើងវិញ
            if (isHoldingMic) {
                try {
                    speechRecognizer.startListening(recognizerIntent)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else {
                if (pendingSpeechBuffer.trim().isNotEmpty() && !isAiProcessing) {
                    processUserSpeech(pendingSpeechBuffer)
                } else {
                    liveStatus = "Ready"
                    isTalking = false 
                }
            }
        }
        override fun onResults(results: Bundle?) {
            val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            val text = matches?.firstOrNull() ?: ""
            if (text.isNotEmpty()) {
                if (pendingSpeechBuffer.isEmpty()) {
                    pendingSpeechBuffer = text
                } else if (!pendingSpeechBuffer.contains(text)) {
                    pendingSpeechBuffer = "$pendingSpeechBuffer $text"
                }
                userTranscript = pendingSpeechBuffer
            }
            
            if (isHoldingMic) {
                // បើអ្នកប្រើនៅតែសង្កត់ប៊ូតុងជាប់ -> មិនទាន់ផ្ញើទៅ AI ទេ (បន្តស្តាប់រហូតដល់លែងដៃ)
                try {
                    speechRecognizer.startListening(recognizerIntent)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            } else {
                // បើអ្នកប្រើបានលែងដៃពីប៊ូតុង -> ផ្ញើអត្ថបទដែលប្រមូលបានទាំងអស់ទៅ AI
                if (pendingSpeechBuffer.trim().isNotEmpty()) {
                    processUserSpeech(pendingSpeechBuffer)
                } else {
                    liveStatus = "Ready"
                    isTalking = false
                }
            }
        }
        override fun onPartialResults(partialResults: Bundle?) {
            val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
            if (!matches.isNullOrEmpty()) {
                val partial = matches[0]
                userTranscript = if (pendingSpeechBuffer.isEmpty()) partial else "$pendingSpeechBuffer $partial"
            }
        }
        override fun onEvent(eventType: Int, params: Bundle?) {}
    })

    Scaffold(
        containerColor = Color.White
    ) { padding ->
        Row(Modifier
            .padding(padding)
            .fillMaxSize()) {
            Box(Modifier
                .weight(1f)
                .fillMaxHeight()) {
                Column(Modifier.fillMaxSize()) {
                    // Scenario Selector (Threads)
                    LazyRow(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(scenarios) { scenario ->
                            FilterChip(
                                selected = selectedScenario.id == scenario.id,
                                onClick = { 
                                    selectedScenario = scenario
                                    systemInstruction = scenario.systemPrompt
                                    conversationHistory.clear()
                                    currentHintIndex = 0 // Reset hint index
                                    aiResponseText = scenario.initialMessage
                                    if (AiQuizStore.isHtmlTtsEnabled) {
                                        ttsBridge.speak(scenario.initialMessage, "ko-KR")
                                    }
                                },
                                label = { Text(scenario.title) },
                                leadingIcon = if (selectedScenario.id == scenario.id) {
                                    { Icon(Icons.Default.Check, null, modifier = Modifier.size(16.dp)) }
                                } else null
                            )
                        }
                    }

                    Column(Modifier.weight(1f).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        // បង្ហាញរូបភាពមេរៀន (Reference Image - Support Local and Cloud)
                        val painter = if (selectedScenario.imageRes != null) {
                            painterResource(selectedScenario.imageRes!!)
                        } else if (scenarioBitmap != null) {
                            androidx.compose.ui.graphics.painter.BitmapPainter(scenarioBitmap!!.asImageBitmap())
                        } else null

                        painter?.let {
                            Card(
                                modifier = Modifier
                                    .padding(horizontal = 24.dp)
                                    .fillMaxWidth(0.8f)
                                    .aspectRatio(1.5f),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, Color.LightGray.copy(0.3f))
                            ) {
                                Image(
                                    painter = it,
                                    contentDescription = "Scenario Image",
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Spacer(Modifier.height(24.dp))
                        }

                        // AI Subtitles (Placed below image)
                        if (showAiSubtitles && aiResponseText.isNotEmpty()) {
                            Surface(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .padding(horizontal = 32.dp, vertical = 8.dp)
                                    .heightIn(max = 120.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                            ) {
                                Box(Modifier.verticalScroll(rememberScrollState())) {
                                    Text(
                                        aiResponseText.cleanMarkdown(), 
                                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp), 
                                        color = MaterialTheme.colorScheme.primary, 
                                        modifier = Modifier.padding(16.dp), 
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        // Answer Hints Area (Help Subtitles)
                        if (showAnswerHints && selectedScenario.hints.isNotEmpty()) {
                            val hint = selectedScenario.hints.getOrNull(currentHintIndex)
                            hint?.let {
                                Card(
                                    modifier = Modifier
                                        .padding(horizontal = 32.dp, vertical = 8.dp)
                                        .heightIn(max = 120.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFC107).copy(0.1f)),
                                    border = BorderStroke(1.dp, Color(0xFFFFC107).copy(0.3f)),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .padding(12.dp)
                                            .verticalScroll(rememberScrollState())
                                    ) {
                                        Text("💡 គំរូចម្លើយ (Answer Hint):", style = MaterialTheme.typography.labelSmall, color = Color(0xFFFFC107))
                                        Text(it.cleanMarkdown(), style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                                    }
                                }
                            }
                        }

                        VoiceWaveform(isTalking || liveStatus == "Speaking...")
                        Spacer(Modifier.height(32.dp))
                        Text(liveStatus, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        
                        // Old locations removed


                        if (userTranscript.isNotEmpty()) Text(userTranscript, style = MaterialTheme.typography.bodyLarge, color = Color.Gray, modifier = Modifier.padding(16.dp), textAlign = TextAlign.Center)
                    }

                    // Bottom Controls with Subtitle/Hint Toggles
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 32.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { showAiSubtitles = !showAiSubtitles },
                            modifier = Modifier.background(if(showAiSubtitles) MaterialTheme.colorScheme.primary.copy(0.1f) else Color.Transparent, CircleShape)
                        ) {
                            Icon(
                                if(showAiSubtitles) Icons.Default.Subtitles else Icons.Default.SubtitlesOff, 
                                null, 
                                tint = if(showAiSubtitles) MaterialTheme.colorScheme.primary else Color.Gray
                            )
                        }
                        
                        Spacer(Modifier.width(16.dp))

                        // Microphone Group (Flag Swiper + Mic Button)
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            // Language Selector (Floating Flags above Mic)
                            Row(
                                modifier = Modifier
                                    .padding(bottom = 8.dp)
                                    .background(Color.Black.copy(0.05f), RoundedCornerShape(20.dp))
                                    .padding(4.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SupportedLanguages.forEach { lang ->
                                    val isSelected = selectedLanguage == lang
                                    Surface(
                                        onClick = { selectedLanguage = lang },
                                        shape = CircleShape,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary.copy(0.2f) else Color.Transparent,
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(lang.flag, fontSize = 16.sp, modifier = Modifier.alpha(if(isSelected) 1f else 0.5f))
                                        }
                                    }
                                }
                            }

                            // Microphone Button (Hold-to-Talk)
                            Surface(
                                modifier = Modifier
                                    .size(72.dp)
                                    .pointerInput(selectedLanguage) {
                                        awaitPointerEventScope {
                                            while (true) {
                                                awaitFirstDown(requireUnconsumed = false)
                                                isHoldingMic = true
                                                startListening()
                                                waitForUpOrCancellation()
                                                isHoldingMic = false
                                                stopListening()
                                            }
                                        }
                                    },
                                shape = CircleShape,
                                color = if (isTalking) Color.Red.copy(0.1f) else Color(0xFFF1F3F4),
                                border = BorderStroke(2.dp, if(isTalking) Color.Red.copy(0.5f) else Color.Transparent)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    // Main Icon
                                    Icon(
                                        if (isTalking) Icons.Default.Stop else Icons.Default.Mic, 
                                        null, 
                                        modifier = Modifier.size(36.dp), 
                                        tint = if(isTalking) Color.Red else Color.Black
                                    )
                                    
                                    // Current Flag indicator on the button itself
                                    Text(
                                        selectedLanguage.flag,
                                        modifier = Modifier
                                            .align(Alignment.BottomEnd)
                                            .padding(bottom = 8.dp, end = 8.dp),
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.width(16.dp))

                        IconButton(
                            onClick = { 
                                if (selectedScenario.hints.isEmpty()) {
                                    Toast.makeText(context, "មិនមានគំរូចម្លើយសម្រាប់ប្រធានបទនេះទេ", Toast.LENGTH_SHORT).show()
                                } else {
                                    showAnswerHints = !showAnswerHints 
                                }
                            },
                            modifier = Modifier.background(if(showAnswerHints) Color(0xFFFFC107).copy(0.1f) else Color.Transparent, CircleShape)
                        ) {
                            Icon(
                                Icons.Default.Lightbulb, 
                                null, 
                                tint = if(showAnswerHints) Color(0xFFFFC107) else Color.Gray
                            )
                        }
                    }
                }

                IconButton(onClick = onBack, modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopStart)) { Icon(Icons.Default.Close, null) }
                IconButton(onClick = { isSettingsOpen = !isSettingsOpen }, modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.TopEnd)) { Icon(if (isSettingsOpen) Icons.Default.ChevronRight else Icons.Default.Settings, null) }
            }

            AnimatedVisibility(visible = isSettingsOpen) {
                Surface(modifier = Modifier
                    .width(300.dp)
                    .fillMaxHeight(), color = Color(0xFFF8F9FA), border = BorderStroke(1.dp, Color.LightGray.copy(0.3f))) {
                    Column(Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())) {
                        Text("Run settings", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(24.dp))
                        
                        Card(onClick = { isModelSelectionOpen = true }, colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, Color.LightGray.copy(0.5f))) {
                            Column(Modifier.padding(12.dp)) { Text(selectedModel.displayName, fontWeight = FontWeight.Bold) }
                        }

                        Spacer(Modifier.height(24.dp))
                        Text("Target Language", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(SupportedLanguages) { lang ->
                                Box(modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (selectedLanguage == lang) MaterialTheme.colorScheme.primary.copy(
                                            0.2f
                                        ) else Color.Transparent
                                    )
                                    .border(
                                        2.dp,
                                        if (selectedLanguage == lang) MaterialTheme.colorScheme.primary else Color.Transparent,
                                        CircleShape
                                    )
                                    .clickable { selectedLanguage = lang }, contentAlignment = Alignment.Center) {
                                    Text(lang.flag, fontSize = 24.sp)
                                }
                            }
                        }

                        Spacer(Modifier.height(24.dp))
                        Text("ល្បឿននិយាយរបស់ AI (${"%.1f".format(speechRate)}x)", fontWeight = FontWeight.Bold)
                        Slider(
                            value = speechRate,
                            onValueChange = { speechRate = it },
                            valueRange = 0.5f..2.0f,
                            steps = 15,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(32.dp))
                        Text("AI Interaction Mode", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Card(
                                onClick = { 
                                    systemInstruction = "Explain everything in Khmer language clearly. Use easy to understand words."
                                    Toast.makeText(context, "AI នឹងពន្យល់ជាភាសាខ្មែរ", Toast.LENGTH_SHORT).show()
                                },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.4f)),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f))
                            ) {
                                Row(Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Translate, null, tint = MaterialTheme.colorScheme.secondary)
                                    Spacer(Modifier.width(12.dp))
                                    Text("ពន្យល់ជាភាសាខ្មែរ", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                }
                            }
                            
                            Card(
                                onClick = { 
                                    systemInstruction = "Act as a Korean teacher. Ask me questions only in Korean. Do not provide translations unless I ask."
                                    Toast.makeText(context, "AI នឹងសួរជាភាសាកូរ៉េ", Toast.LENGTH_SHORT).show()
                                },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f)),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f))
                            ) {
                                Row(Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.RecordVoiceOver, null, tint = MaterialTheme.colorScheme.tertiary)
                                    Spacer(Modifier.width(12.dp))
                                    Text("សួរជាភាសាកូរ៉េ", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(onBack: () -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser
    var stats by remember { mutableStateOf<Map<String, Any>>(emptyMap()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid ->
            FirebaseHelper.fetchUserStats(uid) {
                stats = it
                isLoading = false
            }
        } ?: run { isLoading = false }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.stats_title), fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "មេរៀនបូកសរុប",
                        value = stats["completedLessons"]?.toString() ?: "0",
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        color = Color(0xFF4CAF50)
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "ពិន្ទុខ្ពស់បំផុត",
                        value = stats["highScore"]?.toString() ?: "0",
                        icon = Icons.Default.EmojiEvents,
                        color = Color(0xFFFFC107)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "វិញ្ញាសាដែលបានធ្វើ",
                        value = stats["quizzesTaken"]?.toString() ?: "0",
                        icon = Icons.Default.Quiz,
                        color = Color(0xFF2196F3)
                    )
                    StatCard(
                        modifier = Modifier.weight(1f),
                        title = "ថ្ងៃសិក្សាបន្តបន្ទាប់",
                        value = stats["studyStreak"]?.toString() ?: "0",
                        icon = Icons.Default.LocalFireDepartment,
                        color = Color(0xFFF44336)
                    )
                }

                Spacer(Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("ព័ត៌មានបន្ថែម", fontWeight = FontWeight.Black, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(12.dp))
                        DetailRow("ពិន្ទុសរុប", stats["totalPoints"]?.toString() ?: "0")
                        DetailRow("មធ្យមភាគពិន្ទុ", stats["averageScore"]?.toString() ?: "0%")
                        DetailRow("ពេលវេលាសិក្សាសរុប", stats["totalStudyTime"]?.toString() ?: "0 ម៉ោង")
                    }
                }
            }
        }
    }
}




@Composable
fun DetailRow(label: String, value: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onBack: () -> Unit, onHistoryClick: () -> Unit, onSettingsClick: () -> Unit) {
    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser
    var stats by remember { mutableStateOf<Map<String, Any>>(emptyMap()) }
    var userData by remember { mutableStateOf<Map<String, Any>>(emptyMap()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid ->
            FirebaseHelper.fetchUserStats(uid) {
                stats = it
            }
            FirebaseHelper.fetchUserData(uid) {
                userData = it
                isLoading = false
            }
        } ?: run { isLoading = false }
    }

    val displayName = userData["studentId"]?.toString() ?: user?.displayName ?: "អ្នកប្រើប្រាស់ KIIP"
    val creationDate = user?.metadata?.creationTimestamp?.let { 
        DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(Date(it))
    } ?: "N/A"
    val context = LocalContext.current
    val density = LocalDensity.current.density


    // State សម្រាប់គ្រប់គ្រងការដូរ Password
    var showEditDialog by remember { mutableStateOf(false) }
    var currentPassInput by remember { mutableStateOf("") }
    var newPassInput by remember { mutableStateOf("") }
    var isPassVerified by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isUpdating by remember { mutableStateOf(false) }

    var showDeleteDialog by remember { mutableStateOf(false) }
    var deleteConfirmText by remember { mutableStateOf("") }
    var isDeleting by remember { mutableStateOf(false) }

    var showLogoutDialog by remember { mutableStateOf(false) }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text(stringResource(R.string.dialog_logout_title), fontWeight = FontWeight.Bold) },
            text = { Text(stringResource(R.string.dialog_logout_desc)) },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutDialog = false
                        auth.signOut()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) { Text(stringResource(R.string.action_ok)) }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) { Text(stringResource(R.string.action_cancel)) }
            }
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false; deleteConfirmText = "" },
            title = { Text(stringResource(R.string.dialog_delete_account_title), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.error) },
            text = {
                Column {
                    Text(stringResource(R.string.dialog_delete_account_desc))
                    Spacer(Modifier.height(16.dp))
                    Text("សូមវាយពាក្យ \"DELETE\" ដើម្បីបញ្ជាក់៖", style = MaterialTheme.typography.labelSmall)
                    OutlinedTextField(
                        value = deleteConfirmText,
                        onValueChange = { deleteConfirmText = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("DELETE") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = MaterialTheme.colorScheme.error)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        isDeleting = true
                        user?.delete()?.addOnSuccessListener {
                            isDeleting = false
                            showDeleteDialog = false
                        }?.addOnFailureListener {
                            isDeleting = false
                            Toast.makeText(context, "បរាជ័យក្នុងការលុប (ត្រូវការ Login ថ្មី)៖ ${it.localizedMessage}", Toast.LENGTH_LONG).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    enabled = !isDeleting && deleteConfirmText == "DELETE"
                ) {
                    if (isDeleting) CircularProgressIndicator(Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                    else Text(stringResource(R.string.action_delete))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false; deleteConfirmText = "" }) { Text(stringResource(R.string.action_cancel)) }
            }
        )
    }

    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { 
                showEditDialog = false
                currentPassInput = ""
                newPassInput = ""
                isPassVerified = false
                errorMessage = null
            },
            title = { Text(if (!isPassVerified) "ផ្ទៀងផ្ទាត់លេខសម្ងាត់ចាស់" else "កំណត់លេខសម្ងាត់ថ្មី") },
            text = {
                Column {
                    if (errorMessage != null) {
                        Text(errorMessage!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.labelSmall)
                        Spacer(Modifier.height(8.dp))
                    }
                    
                    if (!isPassVerified) {
                        Text("សូមបញ្ចូលលេខសម្ងាត់បច្ចុប្បន្នរបស់អ្នក (សម្រាប់គណនីចាស់គឺ 123456)")
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = currentPassInput,
                            onValueChange = { currentPassInput = it },
                            label = { Text("លេខសម្ងាត់ចាស់") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        Text("បញ្ចូលលេខសម្ងាត់ថ្មីដែលអ្នកចង់ប្តូរ")
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = newPassInput,
                            onValueChange = { newPassInput = it },
                            label = { Text("លេខសម្ងាត់ថ្មី") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        // ១. ទាញយក Student ID ឱ្យបានត្រឹមត្រូវ
                        val studentId = userData["studentId"]?.toString() ?: ""
                        
                        // ២. បង្កើត Email បន្លំឱ្យដូចទៅនឹងពេល Login (សំខាន់ខ្លាំង)
                        val safeId = studentId.hashCode().toString().replace("-", "n")
                        val fakeEmail = "$safeId@kiip.app"
                        val userEmail = user?.email?.ifEmpty { fakeEmail } ?: fakeEmail

                        if (!isPassVerified) {
                            if (currentPassInput.isEmpty()) {
                                errorMessage = "សូមបញ្ចូលលេខសម្ងាត់ ឬ UID"
                                return@Button
                            }
                            
                            isUpdating = true
                            
                            // ឆែកមើលថា តើគណនីបច្ចុប្បន្នជា Anonymous ឬជា Email
                            val isAnonymous = user?.isAnonymous ?: true

                            if (isAnonymous) {
                                // បើជា Anonymous យើងអនុញ្ញាតឱ្យឆ្លងផុត បើវាយ 123456 ឬ UID ត្រូវ
                                if (currentPassInput == "123456" || currentPassInput == user?.uid) {
                                    isPassVerified = true
                                    errorMessage = null
                                    isUpdating = false
                                } else {
                                    isUpdating = false
                                    errorMessage = "លេខសម្ងាត់មិនត្រឹមត្រូវ! (សម្រាប់ Anonymous ប្រើ 123456)"
                                }
                                return@Button
                            }

                            // មុខងារជំនួយសម្រាប់គណនី Email
                            fun tryAuth(email: String, passwords: List<String>) {
                                if (passwords.isEmpty()) {
                                    isUpdating = false
                                    errorMessage = "លេខសម្ងាត់មិនត្រឹមត្រូវ! (ឬប្រើ UID របស់អ្នក)"
                                    return
                                }
                                
                                val credential = com.google.firebase.auth.EmailAuthProvider.getCredential(email, passwords[0])
                                user?.reauthenticate(credential)?.addOnSuccessListener {
                                    isPassVerified = true
                                    errorMessage = null
                                    isUpdating = false
                                }?.addOnFailureListener {
                                    tryAuth(email, passwords.drop(1))
                                }
                            }

                            val passwordList = mutableListOf(currentPassInput)
                            if (currentPassInput == user?.uid) {
                                passwordList.add("123456")
                                passwordList.add("pwd_$safeId")
                            }

                            try {
                                tryAuth(userEmail, passwordList)
                            } catch (e: Exception) {
                                isUpdating = false
                                errorMessage = "កំហុស៖ ${e.localizedMessage}"
                            }
                        } else {
                            // ជំហានទី ២៖ ប្តូរ Password ថ្មី (Link ឬ Update)
                            if (newPassInput.length < 6) {
                                errorMessage = "លេខសម្ងាត់ត្រូវមានយ៉ាងតិច ៦ ខ្ទង់"
                                return@Button
                            }
                            isUpdating = true
                            
                            val credential = com.google.firebase.auth.EmailAuthProvider.getCredential(userEmail, newPassInput)
                            
                            if (user?.isAnonymous == true) {
                                // បើជា Anonymous ត្រូវប្រើ linkWithCredential ដើម្បីប្តូរមក Email
                                user.linkWithCredential(credential).addOnSuccessListener {
                                    isUpdating = false
                                    showEditDialog = false
                                    isPassVerified = false
                                    ActivityStore.addActivity("ប្តូរគណនីទៅជា Email", "ជោគជ័យ")
                                }.addOnFailureListener {
                                    isUpdating = false
                                    errorMessage = "បរាជ័យក្នុងការប្តូរប្រភេទគណនី៖ ${it.localizedMessage}"
                                }
                            } else {
                                // បើជា Email ស្រាប់ គ្រាន់តែ Update Password
                                user?.updatePassword(newPassInput)?.addOnSuccessListener {
                                    isUpdating = false
                                    showEditDialog = false
                                    currentPassInput = ""
                                    newPassInput = ""
                                    isPassVerified = false
                                    errorMessage = null
                                    ActivityStore.addActivity("ប្តូរលេខសម្ងាត់", "ជោគជ័យ")
                                }?.addOnFailureListener {
                                    isUpdating = false
                                    errorMessage = "បរាជ័យ៖ ${it.localizedMessage}"
                                }
                            }
                        }
                    },
                    enabled = !isUpdating && (if(!isPassVerified) currentPassInput.isNotEmpty() else newPassInput.isNotEmpty())
                ) {
                    if (isUpdating) CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp, color = Color.White)
                    else Text(if (!isPassVerified) "ផ្ទៀងផ្ទាត់" else "យល់ព្រម")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text("បោះបង់") }
            }
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("ព័ត៌មានផ្ទាល់ខ្លួន", fontWeight = FontWeight.Black, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { 
                        showLogoutDialog = true
                    }) {
                        Icon(Icons.AutoMirrored.Filled.Logout, "Logout", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Box(Modifier.fillMaxSize()) {
            // Header Gradient
            Box(Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.primary.copy(0.6f),
                            Color.Transparent
                        )
                    )
                ))

            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(10.dp))
                Surface(
                    modifier = Modifier
                        .size(110.dp)
                        .padding(4.dp),
                    shape = RoundedCornerShape(32.dp), // ៤ជ្រុងមមូល (Modern Rounded Square)
                    color = Color.White,
                    shadowElevation = 12.dp, // ស្រមោលស្រាល (Light Shadow)
                    border = BorderStroke(2.dp, Color.White.copy(alpha = 0.8f))
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.background(
                        Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary))
                    )) {
                        Text(
                            text = displayName.take(1).uppercase(),
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                
                Text(
                    text = displayName,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(0.1f),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = if (userData.containsKey("studentId")) "ID: ${userData["studentId"]}" else "UID: ${user?.uid?.take(8)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(Modifier.height(40.dp))

                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier
                        .size(4.dp, 18.dp)
                        .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(2.dp)))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.profile_account_info),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                Spacer(Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if(MaterialTheme.colorScheme.surface.luminance() < 0.5f) 0.2f else 0.5f)),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(0.3f))
                ) {
                    Column {
                        SettingClickItem(Icons.Default.AlternateEmail, stringResource(R.string.profile_identifier), user?.email ?: user?.phoneNumber ?: "Anonymous") { }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                        SettingClickItem(Icons.Default.CalendarToday, stringResource(R.string.profile_created), creationDate) { }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                        SettingClickItem(Icons.Default.Fingerprint, stringResource(R.string.profile_uid), user?.uid ?: "N/A") {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                            val clip = android.content.ClipData.newPlainText("User UID", user?.uid ?: "")
                            clipboard.setPrimaryClip(clip)
                            Toast.makeText(context, context.getString(R.string.profile_uid_copied), Toast.LENGTH_SHORT).show()
                        }
                    }
                }

                Spacer(Modifier.height(32.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = if(MaterialTheme.colorScheme.surface.luminance() < 0.5f) 0.2f else 0.5f)),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(0.3f))
                ) {
                    Column {
                        ProfileMenuItem(Icons.Default.Edit, stringResource(R.string.profile_edit_full)) { showEditDialog = true }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                        ProfileMenuItem(Icons.Default.History, stringResource(R.string.profile_study_history), onHistoryClick)
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
                        ProfileMenuItem(Icons.Default.Settings, stringResource(R.string.profile_system_settings), onSettingsClick)
                    }
                }

                Spacer(Modifier.height(32.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = if(MaterialTheme.colorScheme.surface.luminance() < 0.5f) 0.05f else 0.1f)),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.3f))
                ) {
                    ProfileMenuItem(Icons.Default.DeleteForever, stringResource(R.string.profile_delete_account_full)) {
                        showDeleteDialog = true
                    }
                }
                
                // បញ្ចូល Native Ad ក្នុង Profile
                val adConfig = HomeCacheStore.adConfig
                if (adConfig.isEnabled && adConfig.nativeProfileId.isNotEmpty()) {
                    NativeAdArea(adConfig.nativeProfileProvider, adConfig.nativeProfileId)
                }
                
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyHistoryScreen(onBack: () -> Unit, onActivityClick: (RecentActivity) -> Unit, onQuizClick: (GeneratedQuiz) -> Unit) {
    val quizzes = AiQuizStore.history
    val activities = ActivityStore.activities

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.history_title), fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (activities.isNotEmpty()) {
                item { Text("សកម្មភាពថ្មីៗ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
                items(activities) { act ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onActivityClick(act) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                    ) {
                        ListItem(
                            headlineContent = { Text(act.title, fontWeight = FontWeight.Bold) },
                            supportingContent = { Text(act.status) },
                            trailingContent = { Text(act.time, style = MaterialTheme.typography.labelSmall) },
                            leadingContent = { 
                                val icon = when {
                                    act.title.contains("មេរៀន") -> Icons.AutoMirrored.Filled.MenuBook
                                    act.title.contains("កម្រិត") || act.title.contains("Level") -> Icons.Default.School
                                    else -> Icons.Default.History
                                }
                                Icon(icon, null, tint = MaterialTheme.colorScheme.primary) 
                            }
                        )
                    }
                }
            }

            if (quizzes.isNotEmpty()) {
                item { Text("វិញ្ញាសាដែលបានបង្កើត (AI)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold) }
                items(quizzes) { quiz ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onQuizClick(quiz) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))
                    ) {
                        ListItem(
                            headlineContent = { Text(quiz.prompt.ifEmpty { "វិញ្ញាសា AI" }, maxLines = 1, fontWeight = FontWeight.Bold) },
                            supportingContent = { Text(quiz.modelName) },
                            trailingContent = { 
                                val date = java.text.DateFormat.getDateTimeInstance(java.text.DateFormat.SHORT, java.text.DateFormat.SHORT).format(java.util.Date(quiz.timestamp))
                                Text(date, style = MaterialTheme.typography.labelSmall) 
                            },
                            leadingContent = { Icon(Icons.Default.AutoAwesome, null, tint = MaterialTheme.colorScheme.primary) }
                        )
                    }
                }
            }
            
            if (activities.isEmpty() && quizzes.isEmpty()) {
                item {
                    Box(Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.History, null, modifier = Modifier.size(64.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.3f))
                            Spacer(Modifier.height(16.dp))
                            Text("មិនទាន់មានប្រវត្តិការសិក្សានៅឡើយទេ", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
    }
}




@Composable
fun StatCard(modifier: Modifier = Modifier, title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Card(
        modifier = modifier.height(110.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.2f))
    ) {
        Box(Modifier.fillMaxSize()) {
            // Precision corner mark
            Canvas(Modifier
                .size(15.dp)
                .align(Alignment.TopStart)) {
                drawLine(color.copy(0.4f), Offset(0f, 0f), Offset(size.width, 0f), 2.dp.toPx())
                drawLine(color.copy(0.4f), Offset(0f, 0f), Offset(0f, size.height), 2.dp.toPx())
            }

            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(icon, null, tint = color, modifier = Modifier.size(24.dp))
                Spacer(Modifier.height(4.dp))
                Text(
                    value, 
                    style = MaterialTheme.typography.headlineSmall, 
                    fontWeight = FontWeight.Black, 
                    color = color,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )
                Text(title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontWeight = FontWeight.Bold)
            }
        }
    }
}




@Composable
fun ProfileMenuItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(16.dp))
        Text(title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
        Spacer(Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    notifications: Boolean, onN: (Boolean) -> Unit, 
    dark: Boolean, onD: (Boolean) -> Unit, 
    ai: Boolean, onA: (Boolean) -> Unit, 
    lang: String, onL: (String) -> Unit, 
    theme: AppThemeType, onT: (AppThemeType) -> Unit, 
    bgAnim: BackgroundAnimType, onBgAnim: (BackgroundAnimType) -> Unit,
    anim: AnimationType, onAnim: (AnimationType) -> Unit, 
    easing: EasingType, onEasing: (EasingType) -> Unit,
    dur: Int, onDur: (Int) -> Unit, 
    scale: Float, onScale: (Float) -> Unit, 
    voice: Boolean, onV: (Boolean) -> Unit,
    googleTts: Boolean, onGoogleTts: (Boolean) -> Unit,
    nativeTts: Boolean, onNativeTts: (Boolean) -> Unit,
    cleanHtml: Boolean, onCleanHtml: (Boolean) -> Unit,
    htmlTts: Boolean, onHtmlTts: (Boolean) -> Unit,
    wvTextZoom: Int, onWvTextZoom: (Int) -> Unit,
    wvDesktop: Boolean, onWvDesktop: (Boolean) -> Unit,
    wvHW: Boolean, onWvHW: (Boolean) -> Unit,
    layout: HomeScrollLayout, onH: (HomeScrollLayout) -> Unit, 
    onBack: () -> Unit,
    onFeedback: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val user = FirebaseAuth.getInstance().currentUser
    val creationDate = user?.metadata?.creationTimestamp?.let { 
        DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(Date(it))
    } ?: "N/A"

    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text(stringResource(R.string.settings_title), fontWeight = FontWeight.Black) }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)) }, containerColor = Color.Transparent) { padding ->
        Column(Modifier
            .padding(padding)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())) {
            
            SettingsSection(stringResource(R.string.settings_general)) {
                SettingSwitchItem(Icons.Default.Notifications, stringResource(R.string.notifications), stringResource(R.string.notifications_desc), notifications, onN)
                SettingSwitchItem(Icons.Default.DarkMode, stringResource(R.string.dark_mode), stringResource(R.string.dark_mode_desc), dark, onD)
                SettingSwitchItem(Icons.Default.AutoAwesome, stringResource(R.string.nav_ai), stringResource(R.string.settings_personal_ai), ai, onA)
                SettingSwitchItem(Icons.Default.RecordVoiceOver, stringResource(R.string.settings_ai_voice), stringResource(R.string.settings_ai_voice_desc), voice, onV)
                SettingSwitchItem(Icons.Default.Translate, stringResource(R.string.settings_google_tts), stringResource(R.string.settings_cloud_voice), googleTts, onGoogleTts)
                SettingSwitchItem(Icons.Default.VolumeUp, stringResource(R.string.settings_native_tts), stringResource(R.string.settings_device_voice), nativeTts, onNativeTts)
                SettingDropdownItem(
                    Icons.Default.Language, 
                    stringResource(R.string.language), 
                    SupportedLanguages.find { it.code.startsWith(lang) }?.name ?: "ខ្មែរ", 
                    SupportedLanguages.map { it.name }
                ) { selectedName -> 
                    SupportedLanguages.find { it.name == selectedName }?.let { 
                        onL(it.code.split("-")[0])
                    }
                }
            }

            SettingsSection("WebView") {
                SettingSwitchItem(Icons.Default.CleaningServices, "CleanHtml", "គ្រប់គ្រងលើការសម្អាតកូដ Markdown (```html)", cleanHtml, onCleanHtml)
                SettingSwitchItem(Icons.Default.Javascript, "HTML speak JavaScript", "គ្រប់គ្រងលើការប្រើប្រាស់ AndroidTTS Bridge ក្នុង Web", htmlTts, onHtmlTts)
                
                SettingSliderItem("Text Zoom (${wvTextZoom}%)", wvTextZoom.toFloat(), 50f..200f) { onWvTextZoom(it.toInt()) }
                SettingSwitchItem(Icons.Default.Devices, "Desktop Mode", "ប្រើប្រាស់ User Agent ដូចកុំព្យូទ័រ", wvDesktop, onWvDesktop)
                SettingSwitchItem(Icons.Default.Bolt, "Hardware Acceleration", "បង្កើនល្បឿន Render (បិទបើមានបញ្ហាព្រិចៗ)", wvHW, onWvHW)
                
                SettingClickItem(Icons.Default.DeleteSweep, "Clear WebView Cache", "សម្អាតទិន្នន័យបណ្ដោះអាសន្នរបស់ Web") {
                    val cookieManager = android.webkit.CookieManager.getInstance()
                    cookieManager.removeAllCookies(null)
                    android.webkit.WebStorage.getInstance().deleteAllData()
                    Toast.makeText(context, "WebView Cache Cleared", Toast.LENGTH_SHORT).show()
                }
            }
            
            SettingsSection(stringResource(R.string.settings_ui_engine)) {
                SettingDropdownItem(Icons.Default.Palette, stringResource(R.string.settings_theme_color), theme.name, AppThemeType.entries.map { it.name }) { onT(AppThemeType.valueOf(it)) }
                SettingDropdownItem(Icons.Default.AutoAwesomeMotion, stringResource(R.string.settings_live_bg), bgAnim.displayName, BackgroundAnimType.entries.map { it.displayName }) { n: String -> BackgroundAnimType.entries.find { it.displayName == n }?.let { onBgAnim(it) } }
                SettingDropdownItem(Icons.Default.GridView, stringResource(R.string.settings_home_layout), layout.displayName, listOf(HomeScrollLayout.VERTICAL.displayName, HomeScrollLayout.HORIZONTAL.displayName)) { n: String -> onH(if (n == HomeScrollLayout.VERTICAL.displayName) HomeScrollLayout.VERTICAL else HomeScrollLayout.HORIZONTAL) }
            }
            
            SettingsSection(stringResource(R.string.settings_anim_engine)) {
                SettingDropdownItem(Icons.Default.Animation, stringResource(R.string.settings_transition_type), anim.displayName, AnimationType.entries.map { it.displayName }) { n: String -> AnimationType.entries.find { it.displayName == n }?.let { onAnim(it) } }
                SettingDropdownItem(Icons.Default.Speed, stringResource(R.string.settings_easing_curve), easing.displayName, EasingType.entries.map { it.displayName }) { n: String -> EasingType.entries.find { it.displayName == n }?.let { onEasing(it) } }
                SettingSliderItem(stringResource(R.string.settings_duration_speed, dur), dur.toFloat(), 100f..2000f) { onDur(it.toInt()) }
                SettingSliderItem(stringResource(R.string.settings_scale_power, scale), scale, 0.2f..2.5f, onScale)
            }

            SettingsSection(stringResource(R.string.settings_support)) {
                SettingClickItem(Icons.Default.Star, stringResource(R.string.settings_rating_title), stringResource(R.string.settings_rating_desc)) {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse("market://details?id=${context.packageName}")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) } catch (e: Exception) { }
                }
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color.Gray.copy(0.2f))
                SettingClickItem(Icons.Default.Lightbulb, stringResource(R.string.settings_feedback_title), stringResource(R.string.settings_feedback_desc), onClick = onFeedback)
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color.Gray.copy(0.2f))
                SettingClickItem(Icons.Default.Mail, stringResource(R.string.settings_contact_title), "bongsamlanh00@gmail.com") {
                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                        data = android.net.Uri.parse("mailto:bongsamlanh00@gmail.com")
                        putExtra(Intent.EXTRA_SUBJECT, "Feedback from KIIP App")
                    }.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    try { context.startActivity(intent) } catch (e: Exception) { }
                }
            }

            SettingsSection(stringResource(R.string.settings_about)) {
                var showAboutDialog by remember { mutableStateOf(false) }
                
                val aboutTitle = stringResource(R.string.about_app)

                val aboutDescription = when(lang) {
                    "km" -> """
                        KIIP Study Club គឺជាប្រព័ន្ធសិក្សាឆ្លាតវៃជំនាន់ទី ២ (Engine v2.0) ដែលត្រូវបានបង្កើតឡើងដើម្បីជួយសម្រួលដល់ការសិក្សាកម្មវិធី KIIP។
                        
                        លក្ខណៈពិសេស៖
                        • AI Generator: បង្កើតវិញ្ញាសាដោយស្វ័យប្រវត្តិពីសៀវភៅសិក្សា។
                        • AR Translator: បកប្រែទំព័រសៀវភៅភ្លាមៗតាមកាមេរ៉ា។
                        • Live Web Mode: សិក្សាជាមួយសៀវភៅអេឡិចត្រូនិចផ្លូវការ។
                        • Community Chat: ទំនាក់ទំនង និងពិភាក្សាជាមួយសិស្សដទៃ។
                        • Gemini Live: បកប្រែសំឡេងក្នុងពេលជាក់ស្តែងជាមួយ AI។
                        • Cloud Sync: រក្សាទុក និងទាញយកវិញ្ញាសាពី Cloud។
                        • Smart Scanner: បកប្រែសៀវភៅជាកញ្ចប់រូបភាពរហ័ស។
                        • Multi-Language: គាំទ្រការបកប្រែច្រើនជាង ១៥ ភាសា។
                        
                        អភិវឌ្ឍដោយក្ដីស្រឡាញ់ សម្រាប់សិស្ស KIIP ទាំងអស់។
                    """.trimIndent()
                    "ko" -> """
                        KIIP 스터디 클럽은 KIIP 교육 과정을 지원하기 위해 개발된 차세대 AI 학습 플랫폼(Engine v2.0)입니다.
                        
                        주요 기능:
                        • AI 생성기: 교과서를 기반으로 실시간 퀴즈 생성.
                        • AR 번역기: 카메라를 통한 즉각적인 교재 번역.
                        • 라이브 웹 모드: 공식 전자책과 연동된 스마트 학습.
                        • 커뮤니티: 실시간 채팅 및 정보 공유.
                        • 제미나이 라이브: AI를 통한 실시간 음성 번역.
                        • 클라우드 동기화: 학습 퀴즈 및 데이터를 클라우드에 저장.
                        • 스마트 스캐너: 교재를 이미지 패키지로 신속하게 번역.
                        • 다국어 지원: 15개 이상의 언어 번역 지원.
                        
                        모든 KIIP 학습자들의 성공을 응원합니다.
                    """.trimIndent()
                    "en" -> """
                        KIIP Study Club is an advanced AI-powered learning platform (Engine v2.0) designed specifically for the KIIP program.
                        
                        Key Features:
                        • AI Generator: Create custom quizzes directly from textbooks.
                        • AR Translator: Instant book translation via camera.
                        • Live Web Mode: Study with official e-books seamlessly.
                        • Community: Real-time chat and student collaboration.
                        • Gemini Live: Real-time speech translation with AI.
                        • Cloud Sync: Save and sync quizzes across devices.
                        • Smart Scanner: Fast batch book translation via camera.
                        • Multi-Language: Support for more than 15 languages.
                        
                        Developed with passion for all KIIP students.
                    """.trimIndent()
                    "zh" -> """
                        KIIP Study Club 是专为韩国社会综合课程 (KIIP) 设计的第二代智能学习平台 (Engine v2.0)。
                        
                        主要功能：
                        • AI 生成器：根据课本内容自动生成模拟试题。
                        • AR 翻译官：通过相机即时翻译课本页面。
                        • 实时网页模式：无缝衔接官方电子教材进行智能学习。
                        • 社区交流：与其他学员实时互动、分享学习经验。
                        • Gemini Live：通过 AI 进行实时语音翻译。
                        • 云端同步：在云端保存和同步练习题。
                        • 智能扫描：通过相机快速批量翻译课本。
                        • 多语言支持：支持 15 种以上的语言翻译。
                        
                        全心全意为每一位 KIIP 学员打造的智能学习伴侣。
                    """.trimIndent()
                    "th" -> "KIIP Study Club เป็นแพลตฟอร์มการเรียนรู้อัจฉริยะ (Engine v2.0) สำหรับโปรแกรม KIIP พร้อมระบบ AI และการแปลภาษาแบบ AR"
                    "vi" -> "KIIP Study Club là nền tảng học tập thông minh (Engine v2.0) dành cho chương trình KIIP, tích hợp AI và dịch thuật AR."
                    else -> "KIIP Study Club is your intelligent learning partner for the Korea Immigration and Integration Program. Powered by Engine v2.0."
                }

                SettingClickItem(Icons.Default.Info, aboutTitle, stringResource(R.string.settings_about_desc)) {
                    showAboutDialog = true
                }
                if (showAboutDialog) {
                    AlertDialog(
                        onDismissRequest = { showAboutDialog = false },
                        title = { Text(aboutTitle, fontWeight = FontWeight.Black) },
                        text = { 
                            Column(Modifier.verticalScroll(rememberScrollState())) {
                                Text(aboutDescription, style = MaterialTheme.typography.bodyMedium, lineHeight = 22.sp)
                                Spacer(Modifier.height(16.dp))
                                HorizontalDivider(color = Color.Gray.copy(alpha = 0.1f))
                                Spacer(Modifier.height(8.dp))
                                Text("Version 1.0.0 (KIIP Engine v2.0)", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                            }
                        },
                        confirmButton = { 
                            Button(onClick = { showAboutDialog = false }, shape = RoundedCornerShape(12.dp)) { 
                                Text(stringResource(R.string.action_close))
                            } 
                        },
                        shape = RoundedCornerShape(28.dp)
                    )
                }
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = Color.Gray.copy(0.2f))
                SettingClickItem(Icons.Default.Code, "Version", "1.0.0 (KIIP Engine v2.0)") { }
            }
            
            Spacer(Modifier.height(32.dp))
        }
    }
}





object WelcomeVideoManager {
    private const val PREFS_NAME = "welcome_video_prefs"
    private const val KEY_LAST_URL = "last_video_url"
    private const val VIDEO_FILE_NAME = "welcome_video_cached.mp4"

    fun getLocalVideoFile(context: Context): File {
        return File(context.filesDir, VIDEO_FILE_NAME)
    }

    fun getCachedUrl(context: Context): String {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LAST_URL, "") ?: ""
    }

    fun isVideoCached(context: Context, url: String): Boolean {
        val file = getLocalVideoFile(context)
        return file.exists() && file.length() > 0 && getCachedUrl(context) == url
    }

    fun downloadVideo(context: Context, url: String, onComplete: (Boolean) -> Unit = {}) {
        if (url.isBlank()) return
        
        val client = OkHttpClient()
        val request = Request.Builder().url(url).build()
        
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("WelcomeVideo", "Download failed: ${e.message}")
                onComplete(false)
            }

            override fun onResponse(call: Call, response: Response) {
                if (!response.isSuccessful) {
                    onComplete(false)
                    return
                }
                try {
                    val file = getLocalVideoFile(context)
                    // ទាញយកទៅ File បណ្ដោះអាសន្នសិន ដើម្បីកុំឱ្យប៉ះពាល់ File ចាស់ បើដោនឡូតមិនចប់
                    val tempFile = File(context.cacheDir, "temp_welcome.mp4")
                    response.body?.byteStream()?.use { input ->
                        tempFile.outputStream().use { output ->
                            input.copyTo(output)
                        }
                    }
                    
                    if (tempFile.exists() && tempFile.length() > 0) {
                        if (file.exists()) file.delete()
                        tempFile.renameTo(file)
                        
                        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                            .edit()
                            .putString(KEY_LAST_URL, url)
                            .apply()
                        
                        Log.d("WelcomeVideo", "Video cached successfully: $url")
                        onComplete(true)
                    } else {
                        onComplete(false)
                    }
                } catch (e: Exception) {
                    Log.e("WelcomeVideo", "Save failed: ${e.message}")
                    onComplete(false)
                }
            }
        })
    }
}

class MainActivity : AppCompatActivity() {
    private val auth by lazy { FirebaseAuth.getInstance() }
    private var currentUser by mutableStateOf<com.google.firebase.auth.FirebaseUser?>(null)
    private var isAuthReady by mutableStateOf(false)
    private var currentLanguage by mutableStateOf("km")
    private var currentTheme by mutableStateOf(AppThemeType.DEFAULT); private var currentBackgroundAnim by mutableStateOf(BackgroundAnimType.PREMIUM_FLUID); private var isDarkMode by mutableStateOf(false); private var isAiEnabled by mutableStateOf(true); private var isStatsEnabled by mutableStateOf(true); private var isProfileEnabled by mutableStateOf(true); private var isGoogleTtsEnabled by mutableStateOf(true); private var isNativeTtsEnabled by mutableStateOf(true); private var selectedAiModel by mutableStateOf(AiModelType.DEEPSEEK_V4_FLASH); private var selectedAiSystem by mutableStateOf(AiSystemType.LEGACY); private var selectedAiKey by mutableStateOf(AiKeyType.AUTO); private var homeScrollLayout by mutableStateOf(HomeScrollLayout.VERTICAL); private var currentAnimation by mutableStateOf(AnimationType.SLIDE_HORIZONTAL)
    private var animationDuration by mutableIntStateOf(250)
    private var animationScale by mutableFloatStateOf(1.0f)
    private var currentEasing by mutableStateOf(EasingType.EASE_OUT)
    
    // WebView Settings
    private var webViewTextZoom by mutableIntStateOf(100)
    private var webViewDesktopMode by mutableStateOf(false)
    private var webViewHardwareAccel by mutableStateOf(true)

    private fun saveConfig() {
        val prefs = getSharedPreferences("app_config_prefs", MODE_PRIVATE).edit()
        prefs.putString("lang", currentLanguage)
        prefs.putString("theme", currentTheme.name)
        prefs.putString("bg_anim", currentBackgroundAnim.name)
        prefs.putBoolean("dark_mode", isDarkMode)
        prefs.putBoolean("ai_enabled", isAiEnabled)
        prefs.putString("ai_model", selectedAiModel.name)
        prefs.putString("ai_system", selectedAiSystem.name)
        prefs.putString("ai_key", selectedAiKey.name)
        prefs.putString("home_layout", homeScrollLayout.name)
        prefs.putString("animation", currentAnimation.name)
        prefs.putInt("anim_duration", animationDuration)
        prefs.putFloat("anim_scale", animationScale)
        prefs.putString("easing", currentEasing.name)
        prefs.putBoolean("ai_voice", AiQuizStore.isVoiceEnabled)
        prefs.putBoolean("google_tts", isGoogleTtsEnabled)
        prefs.putBoolean("native_tts", isNativeTtsEnabled)
        prefs.putBoolean("wv_clean_html", AiQuizStore.isCleanHtmlEnabled)
        prefs.putBoolean("wv_html_tts", AiQuizStore.isHtmlTtsEnabled)
        prefs.putInt("wv_text_zoom", webViewTextZoom)
        prefs.putBoolean("wv_desktop_mode", webViewDesktopMode)
        prefs.putBoolean("wv_hw_accel", webViewHardwareAccel)
        prefs.apply()
    }

    private fun loadConfig() {
        val prefs = getSharedPreferences("app_config_prefs", MODE_PRIVATE)
        currentLanguage = prefs.getString("lang", "km") ?: "km"
        isDarkMode = prefs.getBoolean("dark_mode", false)
        isAiEnabled = prefs.getBoolean("ai_enabled", true)
        animationDuration = prefs.getInt("anim_duration", 450)
        animationScale = prefs.getFloat("anim_scale", 0.95f)
        AiQuizStore.isVoiceEnabled = prefs.getBoolean("ai_voice", true)
        isGoogleTtsEnabled = prefs.getBoolean("google_tts", true)
        isNativeTtsEnabled = prefs.getBoolean("native_tts", true)
        AiQuizStore.isCleanHtmlEnabled = prefs.getBoolean("wv_clean_html", true)
        AiQuizStore.isHtmlTtsEnabled = prefs.getBoolean("wv_html_tts", true)
        webViewTextZoom = prefs.getInt("wv_text_zoom", 100)
        webViewDesktopMode = prefs.getBoolean("wv_desktop_mode", false)
        webViewHardwareAccel = prefs.getBoolean("wv_hw_accel", true)
        
        try {
            currentTheme = AppThemeType.valueOf(prefs.getString("theme", AppThemeType.DEFAULT.name)!!)
            currentBackgroundAnim = BackgroundAnimType.valueOf(prefs.getString("bg_anim", BackgroundAnimType.PREMIUM_FLUID.name)!!)
            selectedAiModel = AiModelType.valueOf(prefs.getString("ai_model", AiModelType.DEEPSEEK_V4_FLASH.name)!!)
            selectedAiSystem = AiSystemType.valueOf(prefs.getString("ai_system", AiSystemType.LEGACY.name)!!)
            selectedAiKey = AiKeyType.valueOf(prefs.getString("ai_key", AiKeyType.AUTO.name)!!)
            homeScrollLayout = HomeScrollLayout.valueOf(prefs.getString("home_layout", HomeScrollLayout.VERTICAL.name)!!)
            currentAnimation = AnimationType.valueOf(prefs.getString("animation", AnimationType.SLIDE_HORIZONTAL.name)!!)
            currentEasing = EasingType.valueOf(prefs.getString("easing", EasingType.EASE_IN_OUT.name)!!)
        } catch (e: Exception) { /* បើមានការខុសឆ្គង ប្រើតម្លៃ Default */ }
    }

    private var showWelcomeVideo by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        loadConfig()
        AiQuizStore.loadHistory(this)
        AiChatStore.loadHistory(this)
        
        // ឆែកមើលថាតើត្រូវបង្ហាញវីដេអូស្វាគមន៍ដែរឬទេ
        val adsPrefs = getSharedPreferences("ads_prefs", MODE_PRIVATE)
        val launchCount = adsPrefs.getInt("launch_count", 0)
        
        // Update launch count សម្រាប់ប្រើក្នុងការឆ្លាស់វីដេអូលើកក្រោយ
        adsPrefs.edit().putInt("launch_count", launchCount + 1).apply()

        val remoteConfig = Firebase.remoteConfig
        remoteConfig.fetchAndActivate().addOnCompleteListener {
            if (it.isSuccessful) {
                // ១. ឆែកមើលថាតើមានវីដេអូថ្មីដែលត្រូវដោនឡូតទុកមុនដែរឬទេ
                val videoList = remoteConfig.getString("welcome_video_list")
                val targetUrl = if (videoList.isNotEmpty()) {
                    videoList.split(",").firstOrNull()?.trim() ?: remoteConfig.getString("welcome_video_url")
                } else {
                    remoteConfig.getString("welcome_video_url")
                }

                if (targetUrl.isNotEmpty() && android.webkit.URLUtil.isValidUrl(targetUrl)) {
                    if (!WelcomeVideoManager.isVideoCached(this, targetUrl)) {
                        Log.d("WelcomeVideo", "New video found, starting download: $targetUrl")
                        WelcomeVideoManager.downloadVideo(this, targetUrl)
                    }
                }

                // ២. ឆែកមើលថាតើត្រូវបង្ហាញវីដេអូស្វាគមន៍ដែរឬទេ
                val alwaysShow = remoteConfig.getBoolean("always_show_welcome_video")
                if (alwaysShow || launchCount == 0) {
                    showWelcomeVideo = true
                }
            } else if (launchCount == 0) {
                showWelcomeVideo = true
            }
        }

        currentUser = auth.currentUser
        auth.addAuthStateListener { 
            currentUser = it.currentUser
            isAuthReady = true 
        }
        
        // Example logic provided by user to test AI connection
        lifecycleScope.launch {
            val chatMessages = listOf(
                ChatMessage(text = "សួស្តី! តើអ្នកអាចជួយពន្យល់ពី AI ខ្លីៗបានទេ?", isUser = true)
            )
            val result = OpenAiHelper.sendMessage(
                model = AiModelType.DEEPSEEK_V4_FLASH, // Using DeepSeek V4 Flash as default for this test
                sys = "អ្នកគឺជាជំនួយការ AI ដ៏ឆ្លាតវៃ និងនិយាយភាសាខ្មែរ។",
                msgs = chatMessages,
                pdf = null,
                keyType = AiKeyType.AUTO
            ) { chunkText ->
                Log.d("GeminiStream", "ពាក្យដែលកំពុងរត់៖ $chunkText")
            }
            Log.d("GeminiResult", "លទ្ធផលពេញលេញ៖ $result")
        }

        setContent {
            val colors = ThemeManager.getThemeColors(currentTheme, isDarkMode)
            val context = LocalContext.current
    val density = LocalDensity.current.density

            
            // ប្រើ remember ដើម្បី Update Context ភ្លាមៗពេលដូរភាសា
            val localizedContext = remember(currentLanguage) {
                val locale = java.util.Locale(currentLanguage)
                java.util.Locale.setDefault(locale)
                val res = context.resources
                val conf = res.configuration
                conf.setLocale(locale)
                res.updateConfiguration(conf, res.displayMetrics)
                
                android.widget.Toast.makeText(context, "Language changed to: $currentLanguage", android.widget.Toast.LENGTH_SHORT).show()

                LocaleHelper.getLocalizedContext(context, currentLanguage)
            }
            
            CompositionLocalProvider(
                LocalContext provides localizedContext,
                LocalConfiguration provides localizedContext.resources.configuration,
                LocalActivityResultRegistryOwner provides (context as ActivityResultRegistryOwner),
                LocalLifecycleOwner provides (context as LifecycleOwner)
            ) {
                key(currentLanguage) {
                    MyApplicationQuiz2Theme(
                        darkTheme = isDarkMode, 
                        primaryColor = colors.primary,
                        secondaryColor = colors.secondary,
                        backgroundColor = colors.container,
                        surfaceColor = colors.surface,
                        onSurfaceColor = colors.onSurface,
                        onSurfaceVariantColor = colors.translation
                    ) {
                if (!isAuthReady) {
                    InitialSplashScreen(colors.primary)
                } else if (showWelcomeVideo) {
                    WelcomeVideoOverlay(onFinished = { showWelcomeVideo = false })
                } else if (currentUser == null) {
                    var showExistDialog by remember { mutableStateOf(false) }
                    var suggestedId by remember { mutableStateOf("") }
                    var pendingPass by remember { mutableStateOf("") }

                    if (showExistDialog) {
                        AlertDialog(
                            onDismissRequest = { showExistDialog = false },
                            title = { Text("ឈ្មោះនេះមានគេប្រើរួចហើយ", fontWeight = FontWeight.Bold) },
                            text = { Text("ឈ្មោះ \"${suggestedId.substringBefore("(")}\" ត្រូវបានចុះឈ្មោះរួចហើយ។ តើអ្នកចង់ប្រើឈ្មោះ \"$suggestedId\" ជំនួសវិញដែរឬទេ?") },
                            confirmButton = {
                                Button(
                                    onClick = { 
                                        showExistDialog = false
                                        val u = suggestedId
                                        val p = pendingPass
                                        val safeId = u.hashCode().toString().replace("-", "n")
                                        val fakeEmail = "$safeId@kiip.app"
                                        
                                        auth.createUserWithEmailAndPassword(fakeEmail, p).addOnSuccessListener { res ->
                                            Firebase.firestore.collection("users").document(res.user!!.uid).set(mapOf("studentId" to u))
                                            getSharedPreferences("app_config_prefs", MODE_PRIVATE).edit().putString("saved_student_id", u).apply()
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107), contentColor = Color.Black)
                                ) { Text("យល់ព្រមប្រើ $suggestedId", fontWeight = FontWeight.Bold) }
                            },
                            dismissButton = { 
                                TextButton(onClick = { showExistDialog = false }) { Text("បោះបង់") } 
                            },
                            shape = RoundedCornerShape(24.dp)
                        )
                    }

                    LoginScreen(colors.primary, currentLanguage, { currentLanguage = it }, { username, password, isRegister -> 
                        val u = username.trim()
                        val p = password.trim()
                        if (u.isEmpty() || p.isEmpty()) return@LoginScreen

                        val safeId = u.hashCode().toString().replace("-", "n")
                        val fakeEmail = "$safeId@kiip.app"

                        if (isRegister) {
                            // --- ផ្នែកបង្កើតគណនីថ្មី ---
                            Firebase.firestore.collection("users").whereEqualTo("studentId", u).get().addOnSuccessListener { docs ->
                                if (!docs.isEmpty) {
                                    suggestedId = "$u(${docs.size()})"
                                    pendingPass = p
                                    showExistDialog = true
                                } else {
                                    auth.createUserWithEmailAndPassword(fakeEmail, p).addOnSuccessListener { res ->
                                        Firebase.firestore.collection("users").document(res.user!!.uid).set(mapOf("studentId" to u))
                                        getSharedPreferences("app_config_prefs", MODE_PRIVATE).edit().putString("saved_student_id", u).apply()
                                    }.addOnFailureListener {
                                        android.widget.Toast.makeText(this, "បរាជ័យក្នុងការបង្កើត៖ ${it.localizedMessage}", android.widget.Toast.LENGTH_SHORT).show()
                                    }
                                }
                            }
                        } else {
                            // --- ផ្នែកចូលប្រើប្រាស់ (Login) ---
                            auth.signInWithEmailAndPassword(fakeEmail, p)
                                .addOnSuccessListener {
                                    getSharedPreferences("app_config_prefs", MODE_PRIVATE).edit().putString("saved_student_id", u).apply()
                                }
                                .addOnFailureListener {
                                    android.widget.Toast.makeText(this, "លេខសម្ងាត់មិនត្រឹមត្រូវ ឬគ្មានគណនីនេះទេ", android.widget.Toast.LENGTH_SHORT).show()
                                }
                        }
                    })
                } else {
                    val context = LocalContext.current
    val density = LocalDensity.current.density

                    var currentScreen by rememberSaveable { mutableStateOf("home") }
                    val homeLazyListState = rememberLazyListState()
                    val history = rememberSaveable(saver = listSaver<SnapshotStateList<String>, String>(
                        save = { it.toList() },
                        restore = { it.toMutableStateList() }
                    )) { mutableStateListOf("home") }
                    var pendingRewardRoute by rememberSaveable { mutableStateOf<String?>(null) }
                    var showRewardDialog by rememberSaveable { mutableStateOf(false) }

                    fun performNavigation(s: String) {
                        currentScreen = s
                        if (history.lastOrNull() != s) history.add(s)
                        HomeCacheStore.triggerInterstitialIfReady(context)
                    }

                    fun navigateTo(s: String) { 
                        val config = HomeCacheStore.adConfig
                        val isPremiumSection = s in listOf("workbook", "ai_tutor", "pdf_viewer")
                        
                        if (config.isEnabled && config.rewardedId.isNotEmpty() && isPremiumSection && HomeCacheStore.unlockedSections[s] != true) {
                            pendingRewardRoute = s
                            showRewardDialog = true
                        } else {
                            performNavigation(s)
                        }
                    }

                    fun navigateBack() { 
                        if (history.size > 1) { 
                            history.removeAt(history.lastIndex); 
                            currentScreen = history.last() 
                            // Trigger Interstitial on back
                            HomeCacheStore.triggerInterstitialIfReady(context)
                        } else currentScreen = "home" 
                    }
                    var lvl by rememberSaveable { mutableStateOf("") }; var url by rememberSaveable { mutableStateOf("") }; var htmlContent by rememberSaveable { mutableStateOf<String?>(null) }; var path by rememberSaveable { mutableStateOf("") }; var name by rememberSaveable { mutableStateOf("") }; var durl by rememberSaveable { mutableStateOf<String?>(null) }; var pid by rememberSaveable { mutableStateOf("") }; var pname by rememberSaveable { mutableStateOf("") }

                    val permissionLauncher = rememberLauncherForActivityResult(
                        ActivityResultContracts.RequestMultiplePermissions()
                    ) { permissions ->
                        val allGranted = permissions.entries.all { it.value }
                        if (!allGranted) {
                            Log.e("Permissions", "Some permissions denied")
                        }
                    }

                    var pickedPdfFile by remember { mutableStateOf<File?>(null) }
                    val pdfPickerLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
                        uri?.let {
                            val file = File(context.cacheDir, "picked_custom.pdf")
                            try {
                                context.contentResolver.openInputStream(it)?.use { input ->
                                    file.outputStream().use { output -> input.copyTo(output) }
                                }
                                pickedPdfFile = file
                                ActivityStore.addActivity("បញ្ចូលឯកសារ PDF ថ្មី", "កំពុងមើល")
                                currentScreen = "local_pdf_workbook"
                                history.add("local_pdf_workbook")
                            } catch (e: Exception) { }
                        }
                    }

                    // បន្ថែមការឆែក Overlay Permission (Display over other apps)
                    LaunchedEffect(Unit) {
                        HomeCacheStore.triggerInterstitialIfReady(context, isAppLaunch = true)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !android.provider.Settings.canDrawOverlays(context)) {
                            Toast.makeText(context, "សូមអនុញ្ញាតឱ្យកម្មវិធីបង្ហាញលើអេបផ្សេង ដើម្បីទទួលការខល (Display over other apps)", Toast.LENGTH_LONG).show()
                            delay(1000)
                            val intent = Intent(
                                android.provider.Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                android.net.Uri.parse("package:${context.packageName}")
                            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            context.startActivity(intent)
                        }
                    }

                    LaunchedEffect(Unit) {
                        val permissions = mutableListOf(
                            Manifest.permission.CAMERA,
                            Manifest.permission.RECORD_AUDIO,
                            Manifest.permission.READ_PHONE_STATE
                        )
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
                        }
                        // បន្ថែមសិទ្ធិសម្រាប់ Bluetooth លើ Android 12+
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                            permissions.add(Manifest.permission.BLUETOOTH_CONNECT)
                        }
                        permissionLauncher.launch(permissions.toTypedArray())
                    }

                    var hasUnreadMessages by remember { mutableStateOf(false) }

                    val scope = rememberCoroutineScope() // បន្ថែម Scope សម្រាប់ប្រើក្នុង LaunchedEffect
                    LaunchedEffect(currentUser) {
                        if (currentUser != null) {
                            // ១. ទាញយក Config ពី Firebase ជាមុនសិន
                            HomeCacheStore.refreshData()
                            
                            FirebaseHelper.fetchUserData(currentUser!!.uid) { userData ->
                                val name = userData["studentId"]?.toString() ?: currentUser!!.displayName ?: "User"
                                UserStore.studentId = name
                                UserStore.isAdmin = (userData["isAdmin"] as? Boolean == true) || (name == "ជ(2)")
                            }
                            FirebaseHelper.listenToUserPrivateChats(currentUser!!.uid) { chats, _ ->
                                val prefs = context.getSharedPreferences("chat_prefs", Context.MODE_PRIVATE)
                                hasUnreadMessages = chats?.any { chat ->
                                    val lastRead = prefs.getLong("last_read_${chat.chatId}", 0)
                                    chat.lastMessageTime > lastRead && chat.lastSenderId != currentUser!!.uid
                                } ?: false
                            }
                            FirebaseHelper.listenToFriendRequests(currentUser!!.uid) { requests ->
                                requests.forEach { req ->
                                    val exists = NotificationStore.notifications.any { it.id == req.id.hashCode() }
                                    if (!exists) {
                                        NotificationStore.addNotification(
                                            AppNotification(
                                                id = req.id.hashCode(),
                                                title = "សំណើសុំធ្វើជាមិត្ត (Friend Request)",
                                                message = "${req.fromName} បានផ្ញើសំណើសុំធ្វើជាមិត្តដល់អ្នក។",
                                                time = "ឥឡូវនេះ"
                                            )
                                        )
                                    }
                                }
                            }
                        } else {
                            UserStore.isAdmin = false
                            UserStore.studentId = ""
                        }
                    }

                    BackHandler(currentScreen != "home") { navigateBack() }
                    Box(Modifier.fillMaxSize()) {
                        LiveBackground(currentBackgroundAnim, isDarkMode)
                        
                        AnimatedContent(
                            targetState = currentScreen,
                            transitionSpec = {
                                val ease = when(currentEasing) {
                                    EasingType.LINEAR -> LinearEasing
                                    EasingType.EASE_IN -> FastOutLinearInEasing
                                    EasingType.EASE_OUT -> LinearOutSlowInEasing
                                    EasingType.EASE_IN_OUT -> FastOutSlowInEasing
                                    else -> FastOutSlowInEasing
                                }
                                
                                fun <T> getSpec(): FiniteAnimationSpec<T> = if (currentEasing == EasingType.ELASTIC) {
                                    spring<T>(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)
                                } else if (currentEasing == EasingType.BOUNCE) {
                                    spring<T>(dampingRatio = Spring.DampingRatioHighBouncy, stiffness = Spring.StiffnessMedium)
                                } else {
                                    tween<T>(durationMillis = animationDuration, easing = ease)
                                }

                                val enter = when (currentAnimation) {
                                    AnimationType.SLIDE_HORIZONTAL -> slideInHorizontally(animationSpec = getSpec()) { it } + fadeIn(getSpec())
                                    AnimationType.SLIDE_VERTICAL -> slideInVertically(animationSpec = getSpec()) { it } + fadeIn(getSpec())
                                    AnimationType.FADE -> fadeIn(getSpec())
                                    AnimationType.SCALE -> scaleIn(initialScale = animationScale, animationSpec = getSpec()) + fadeIn(getSpec())
                                    AnimationType.SLIDE_FADE -> slideInHorizontally(animationSpec = getSpec()) { it/2 } + fadeIn(getSpec())
                                    AnimationType.BOUNCE -> slideInVertically(animationSpec = spring(Spring.DampingRatioHighBouncy)) { it } + fadeIn()
                                    AnimationType.REVEAL -> expandIn(expandFrom = Alignment.Center, animationSpec = getSpec()) + fadeIn()
                                }
                                
                                val exit = when (currentAnimation) {
                                    AnimationType.SLIDE_HORIZONTAL -> slideOutHorizontally(animationSpec = getSpec()) { -it } + fadeOut(getSpec())
                                    AnimationType.SLIDE_VERTICAL -> slideOutVertically(animationSpec = getSpec()) { -it } + fadeOut(getSpec())
                                    AnimationType.FADE -> fadeOut(getSpec())
                                    AnimationType.SCALE -> scaleOut(targetScale = animationScale, animationSpec = getSpec()) + fadeOut(getSpec())
                                    AnimationType.SLIDE_FADE -> slideOutHorizontally(animationSpec = getSpec()) { -it/2 } + fadeOut(getSpec())
                                    AnimationType.BOUNCE -> slideOutVertically(animationSpec = spring(Spring.DampingRatioMediumBouncy)) { -it } + fadeOut()
                                    AnimationType.REVEAL -> shrinkOut(shrinkTowards = Alignment.Center, animationSpec = getSpec()) + fadeOut()
                                }
                                
                                enter togetherWith exit
                            },
                            label = "EngineTransition"
                        ) { screen ->
                            Scaffold(
                                bottomBar = { 
                                    Column {
                                        if (HomeCacheStore.adConfig.position == "Bottom" && screen != "private_chat") {
                                            BannerAdArea(HomeCacheStore.adConfig)
                                        }
                                        if (screen in listOf("home", "stats", "profile", "settings", "scan")) {
                                            BottomNavigationBar(screen, isAiEnabled, isStatsEnabled, isProfileEnabled, 
                                                onH = { navigateTo("home") }, 
                                                onA = { navigateTo("ai_tutor") }, 
                                                onScan = { navigateTo("scan") },
                                                onP = { navigateTo("profile") }, 
                                                onSet = { navigateTo("settings") }
                                            )
                                        }
                                    }
                                }, 
                                topBar = {
                                    if (HomeCacheStore.adConfig.position == "Top") {
                                        BannerAdArea(HomeCacheStore.adConfig)
                                    }
                                },
                                containerColor = Color.Transparent
                            ) { padding ->
                                Surface(Modifier.padding(padding), color = Color.Transparent) {
                                    if (showRewardDialog) {
                                        RewardedAdDialog(
                                            message = HomeCacheStore.adConfig.rewardedMessage,
                                            onConfirm = {
                                                showRewardDialog = false
                                                pendingRewardRoute?.let { 
                                                    HomeCacheStore.unlockedSections[it] = true
                                                    performNavigation(it)
                                                }
                                            },
                                            onDismiss = { showRewardDialog = false }
                                        )
                                    }
                                    when (screen) {
                                        "home" -> HomeScreen(homeScrollLayout, { 
                                            lvl = it
                                            if (it.contains("5")) {
                                                pname = it
                                                ActivityStore.addActivity("បើកកម្រិត ៥ (Live Web)", "កំពុងមើល")
                                                navigateTo("workbook")
                                            } else {
                                                ActivityStore.addActivity("ចូលសិក្សា $it", "កំពុងមើលមេរៀន")
                                                navigateTo("lessons")
                                            }
                                        }, { navigateTo("all_levels") }, { n, d, u -> name = n; durl = d; if (d == null && u != null) { url = u; navigateTo("quiz") } else navigateTo("pdf_viewer") }, { navigateTo("all_pdfs") }, { navigateTo("community_chat") }, { navigateTo("chat_list") }, hasUnreadMessages, { navigateTo("notifications") }, NotificationStore.notifications.size, { navigateTo("ai_tutor") }, { navigateTo("scan") }, { navigateTo("gemini_live") }, { navigateTo("youtube_live") }, { n -> pname = n; ActivityStore.addActivity("បើកសៀវភៅ: $n", "កំពុងមើល"); navigateTo("workbook") }, homeLazyListState)
                                        "lessons" -> LessonListScreen(lvl, emptyList(), rememberLazyListState(), currentLanguage, {}, { navigateBack() }, { u, r, i, p ->
                                            // Logic Switch Auto: បើគ្មាន URL ឱ្យប្រើ Response បើគ្មាន Response ឱ្យប្រើ URL
                                            if (u.isEmpty() && r.isNotEmpty()) {
                                                url = ""
                                                htmlContent = r
                                            } else {
                                                url = u
                                                htmlContent = if (r.isNotEmpty() && u.isEmpty()) r else null
                                            }
                                            path = p; ActivityStore.addActivity("បើកមេរៀនទី $i", "កំពុងធ្វើវិញ្ញាសា"); navigateTo("quiz") 
                                        }, { n, d, u -> name = n; durl = d; navigateTo("pdf_viewer") })
                                        "quiz" -> QuizScreen(url, htmlContent, lvl, path, selectedAiModel, { selectedAiModel = it; saveConfig() }, selectedAiSystem, true, { _ -> }, isDarkMode, { _ -> }, isGoogleTtsEnabled, isNativeTtsEnabled, webViewTextZoom, webViewDesktopMode, webViewHardwareAccel, { navigateBack() }, { currentScreen = "home" }, { _ -> }, { n, d, u -> name = n; durl = d; navigateTo("pdf_viewer") })
                                        "pdf_viewer" -> PdfViewerScreen(name, durl, isAiEnabled, emptyList(), selectedAiModel, selectedAiSystem, selectedAiKey, false, currentLanguage, { selectedAiModel = it; saveConfig() }, { navigateBack() })
                                        "workbook" -> {
                                            var webUrl: String? = null
                                            val urls = when {
                                                pname.contains("5") -> {
                                                    webUrl = "https://kiipclass.com/en/home/books/4c254d4c-c1f9-4b6c-8ff6-5b68dd9e3979"
                                                    emptyList()
                                                }
                                                pname.contains("Work Book Level 1") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step1/index.html"
                                                    (1..136).map { "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step1/assets/page-images/page-322001-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                pname.contains("Work Book Level 2") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step2/index.html"
                                                    (1..136).map { "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step2/assets/page-images/page-394091-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                pname.contains("Work Book Level 3") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step3/index.html"
                                                    (1..160).map { "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step3/assets/page-images/page-135063-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                pname.contains("Work Book Level 4") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step4/index.html"
                                                    (1..160).map { "https://kcenter.korean.go.kr/repository/ebook/culture/WB_step4/assets/page-images/page-650022-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                pname.contains("Level 4") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step4/index.html"
                                                    (1..248).map { "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step4/assets/page-images/page-532044-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                pname.contains("Level 3") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step3/index.html"
                                                    (1..244).map { "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step3/assets/page-images/page-113088-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                pname.contains("Level 2") -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step2/index.html"
                                                    (1..228).map { "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step2/assets/page-images/page-979030-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                                else -> {
                                                    webUrl = "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step1/index.html"
                                                    (1..228).map { "https://kcenter.korean.go.kr/repository/ebook/culture/SB_step1/assets/page-images/page-183031-${it.toString().padStart(4, '0')}.jpg" }
                                                }
                                            }
                                            WorkbookScreen(
                                                title = pname, 
                                                pageUrls = urls, 
                                                webUrl = webUrl,
                                                model = selectedAiModel,
                                                system = selectedAiSystem,
                                                keyType = selectedAiKey,
                                                smoothZoom = false,
                                                currentLanguage = currentLanguage,
                                                wvTextZoom = webViewTextZoom,
                                                wvDesktop = webViewDesktopMode,
                                                wvHW = webViewHardwareAccel,
                                                onBack = { navigateBack() }
                                            )
                                        }
                                        "community_chat" -> CommunityChatScreen({ navigateBack() }, { id, n -> pid = id; pname = n; navigateTo("private_chat") })
                                        "private_chat" -> PrivateChatScreen(pid, pname) { navigateBack() }
                                        "chat_list" -> PrivateChatListScreen({ id, n -> pid = id; pname = n; navigateTo("private_chat") }, { navigateBack() }, { navigateTo("friends") })
                                        "friends" -> FriendsScreen({ pid = it.uid; pname = it.studentId; navigateTo("private_chat") }, { navigateBack() })
                                        "ai_tutor" -> AiTutorScreen(lvl, emptyList(), selectedAiModel, selectedAiSystem, selectedAiKey, { selectedAiModel = it; saveConfig() }, { selectedAiSystem = it; saveConfig() }, { selectedAiKey = it; saveConfig() }, isGoogleTtsEnabled, isNativeTtsEnabled, currentLanguage, webViewTextZoom, webViewDesktopMode, webViewHardwareAccel, onB = { AiQuizStore.currentResponse = ""; navigateBack() }, onHistory = { navigateTo("study_history") }, onV = { l, p -> })
                                        "gemini_live" -> GeminiLiveScreen(selectedAiModel, currentLanguage) { navigateBack() }
                                        "youtube_live" -> YoutubeLiveTranslatorScreen(selectedAiModel, currentLanguage, webViewTextZoom, webViewDesktopMode, webViewHardwareAccel) { navigateBack() }
                                        "stats" -> StatsScreen(onBack = { navigateBack() })
                                        "profile" -> ProfileScreen(onBack = { navigateBack() }, onHistoryClick = { navigateTo("study_history") }, onSettingsClick = { navigateTo("settings") })
                                        "study_history" -> StudyHistoryScreen(
                                            onBack = { navigateBack() },
                                            onActivityClick = { act ->
                                                if (act.title.contains("សៀវភៅ") || act.title.contains("Book")) {
                                                    val bookName = act.title.substringAfter(": ").trim()
                                                    if (bookName.isNotEmpty()) {
                                                        pname = bookName
                                                        navigateTo("workbook")
                                                    }
                                                } else if (act.title.contains("កម្រិត") || act.title.contains("Level")) {
                                                    val levelStr = act.title.substringAfter("ចូលសិក្សា ").trim()
                                                    if (levelStr.isNotEmpty()) {
                                                        lvl = levelStr
                                                        navigateTo("lessons")
                                                    }
                                                }
                                            },
                                            onQuizClick = { quiz ->
                                                AiQuizStore.currentResponse = quiz.response
                                                AiQuizStore.currentPrompt = quiz.prompt
                                                AiQuizStore.currentModelName = quiz.modelName
                                                // យើងមិនទាន់មាន route ផ្ទាល់សម្រាប់ preview ទេ ដូច្នេះយើងប្រើ ai_tutor ឬ generator
                                                navigateTo("ai_tutor") 
                                            }
                                        )
                                        "scan" -> ScannerScreen(
                                            model = selectedAiModel,
                                            system = selectedAiSystem,
                                            keyType = selectedAiKey,
                                            currentLanguage = currentLanguage,
                                            onBack = { navigateBack() }
                                        )
                                        "settings" -> SettingsScreen(
                                            notifications = true, onN = {},
                                            dark = isDarkMode, onD = { isDarkMode = it; saveConfig() },
                                            ai = isAiEnabled, onA = { isAiEnabled = it; saveConfig() },
                                            lang = currentLanguage, onL = { currentLanguage = it; saveConfig() },
                                            theme = currentTheme, onT = { currentTheme = it; saveConfig() },
                                            bgAnim = currentBackgroundAnim, onBgAnim = { currentBackgroundAnim = it; saveConfig() },
                                            anim = currentAnimation, onAnim = { currentAnimation = it; saveConfig() },
                                            easing = currentEasing, onEasing = { currentEasing = it; saveConfig() },
                                            dur = animationDuration, onDur = { animationDuration = it; saveConfig() },
                                            scale = animationScale, onScale = { animationScale = it; saveConfig() },
                                            voice = AiQuizStore.isVoiceEnabled, onV = { AiQuizStore.isVoiceEnabled = it; saveConfig() },
                                            googleTts = isGoogleTtsEnabled, onGoogleTts = { isGoogleTtsEnabled = it; saveConfig() },
                                            nativeTts = isNativeTtsEnabled, onNativeTts = { isNativeTtsEnabled = it; saveConfig() },
                                            cleanHtml = AiQuizStore.isCleanHtmlEnabled, onCleanHtml = { AiQuizStore.isCleanHtmlEnabled = it; saveConfig() },
                                            htmlTts = AiQuizStore.isHtmlTtsEnabled, onHtmlTts = { AiQuizStore.isHtmlTtsEnabled = it; saveConfig() },
                                            wvTextZoom = webViewTextZoom, onWvTextZoom = { webViewTextZoom = it; saveConfig() },
                                            wvDesktop = webViewDesktopMode, onWvDesktop = { webViewDesktopMode = it; saveConfig() },
                                            wvHW = webViewHardwareAccel, onWvHW = { webViewHardwareAccel = it; saveConfig() },
                                            layout = homeScrollLayout, onH = { homeScrollLayout = it; saveConfig() },
                                            onBack = { navigateBack() },
                                            onFeedback = {
                                                FirebaseHelper.searchUserByStudentId("ជ(2)") { results ->
                                                    val admin = results.find { it["studentId"] == "ជ(2)" }
                                                    if (admin != null) {
                                                        val adminUid = admin["uid"]?.toString() ?: ""
                                                        pid = adminUid
                                                        pname = "Admin ជ(2)"
                                                        navigateTo("private_chat")
                                                    }
                                                }
                                            }
                                        )
                                        "all_levels" -> AllLevelsScreen(onLvl = { lvl = it; ActivityStore.addActivity("ចូលសិក្សា $it", "កំពុងមើលមេរៀន"); navigateTo("lessons") }, onBack = { navigateBack() })
                                        "all_pdfs" -> AllPdfsScreen(onPdf = { n, d, u -> name = n; durl = d; if (d == null && u != null) { url = u; navigateTo("quiz") } else navigateTo("pdf_viewer") }, onBack = { navigateBack() }, onUpload = { pdfPickerLauncher.launch("application/pdf") })
                                        "local_pdf_workbook" -> {
                                            pickedPdfFile?.let {
                                                LocalPdfWorkbookScreen(
                                                    file = it,
                                                    model = selectedAiModel,
                                                    system = selectedAiSystem,
                                                    keyType = selectedAiKey,
                                                    currentLanguage = currentLanguage,
                                                    onBack = { navigateBack() }
                                                )
                                            }
                                        }
                                        "notifications" -> NotificationsScreen({ navigateBack() })
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
}

    override fun onPause() {
        super.onPause()
        GlobalAudioManager.stopAllAudio()
    }

    override fun onStop() {
        super.onStop()
        GlobalAudioManager.stopAllAudio()
    }

    override fun onResume() {
        super.onResume()
        GlobalAudioManager.resumeWebViews()
    }

    override fun onDestroy() {
        GlobalAudioManager.stopAllAudio()
        super.onDestroy()
    }
}

@Composable
fun BannerAdArea(config: AdConfig) {
    if (!config.isEnabled || config.adUnitId.isEmpty()) return
    
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(if (config.size == "Normal") 60.dp else 90.dp)
            .background(Color.Black.copy(0.05f)),
        border = BorderStroke(0.5.dp, Color.Gray.copy(0.2f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            // កន្លែងសម្រាប់ដាក់ AdView ពិតប្រាកដ
            // ឧទាហរណ៍៖ AndroidView(factory = { ctx -> AdView(ctx).apply { ... } })
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.AdsClick, null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                Text(
                    "ADVERTISING: ${config.provider} (${config.adUnitId.take(10)}...)",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
        }
    }
}




@Composable
fun WelcomeVideoOverlay(onFinished: () -> Unit) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    
    // បង្ខំឱ្យ Orientation នៅបញ្ឈរ និងលាក់ Status Bar
    DisposableEffect(Unit) {
        val activity = context as? Activity
        activity?.let {
            it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            val window = it.window
            WindowCompat.setDecorFitsSystemWindows(window, false)
            val controller = WindowInsetsControllerCompat(window, window.decorView)
            controller.hide(WindowInsetsCompat.Type.systemBars())
            controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
        onDispose { 
            val activity = context as? Activity
            activity?.let {
                val window = it.window
                val controller = WindowInsetsControllerCompat(window, window.decorView)
                controller.show(WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    Box(Modifier
        .fillMaxSize()
        .background(Color.Black)) {
        AndroidView(
            factory = { ctx ->
                val videoView = VideoView(ctx)
                videoView.layoutParams = android.view.ViewGroup.LayoutParams(
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT
                )
                try {
                    val remoteConfig = Firebase.remoteConfig
                    val videoList = remoteConfig.getString("welcome_video_list")
                    val adsPrefs = ctx.getSharedPreferences("ads_prefs", Context.MODE_PRIVATE)
                    val launchCount = adsPrefs.getInt("launch_count", 1)
                    val cycleIndex = (launchCount - 1).coerceAtLeast(0)
                    
                    var targetUrl = ""
                    if (videoList.isNotEmpty()) {
                        val urls = videoList.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                        if (urls.isNotEmpty()) {
                            // ជ្រើសរើសវីដេអូឆ្លាស់គ្នា (Cycle through the list)
                            targetUrl = urls[cycleIndex % urls.size]
                        }
                    }
                    
                    if (targetUrl.isEmpty()) {
                        targetUrl = remoteConfig.getString("welcome_video_url")
                    }
                    
                    if (targetUrl.isNotEmpty() && android.webkit.URLUtil.isValidUrl(targetUrl)) {
                        if (WelcomeVideoManager.isVideoCached(ctx, targetUrl)) {
                            Log.d("WelcomeVideo", "Playing cached video: $targetUrl")
                            videoView.setVideoPath(WelcomeVideoManager.getLocalVideoFile(ctx).absolutePath)
                        } else {
                            Log.d("WelcomeVideo", "Playing remote video (streaming): $targetUrl")
                            videoView.setVideoPath(targetUrl)
                            // លួចដោនឡូតទុកសម្រាប់លើកក្រោយ ព្រោះលើកនេះវាអាចនឹងទាក់
                            WelcomeVideoManager.downloadVideo(ctx, targetUrl)
                        }
                    } else {
                        Log.d("WelcomeVideo", "Playing local video (fallback)")
                        val videoUri = android.net.Uri.parse("android.resource://${ctx.packageName}/raw/welcome_video")
                        videoView.setVideoURI(videoUri)
                    }
                    
                    // កំណត់ឱ្យលេងក្នុង App មិនឱ្យប្រើ Controller ខាងក្រៅ
                    videoView.setMediaController(null) 
                    
                    videoView.setOnPreparedListener { mp ->
                        mp.isLooping = true
                        mp.setVideoScalingMode(android.media.MediaPlayer.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING)
                        
                        // Fix Scale ដើម្បីឱ្យពេញអេក្រង់
                        val videoRatio = mp.videoWidth / mp.videoHeight.toFloat()
                        val screenRatio = videoView.width / videoView.height.toFloat()
                        if (videoRatio > screenRatio) {
                            videoView.scaleX = videoRatio / screenRatio
                        } else {
                            videoView.scaleY = screenRatio / videoRatio
                        }
                        
                        videoView.start()
                    }
                    
                    videoView.setOnErrorListener { _, what, extra ->
                        Log.e("WelcomeVideo", "VideoView Error: $what, $extra. Falling back to next step.")
                        onFinished()
                        true
                    }
                } catch (e: Exception) {
                    Log.e("WelcomeVideo", "Error initializing video: ${e.message}")
                    onFinished()
                }
                videoView
            },
            modifier = Modifier.fillMaxSize()
        )

        // Overlay & Buttons
        Box(Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color.Black.copy(0.4f),
                        Color.Transparent,
                        Color.Black.copy(0.7f)
                    )
                )
            ))
        
        Box(Modifier
            .fillMaxSize()
            .padding(24.dp)) {
            TextButton(onClick = onFinished, modifier = Modifier.align(Alignment.TopEnd)) {
                Text("Skip", color = Color.White.copy(0.6f))
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Welcome to KIIP Study Club", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black, color = Color.White)
                Spacer(Modifier.height(8.dp))
                Text("Your smart journey starts here", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(0.8f))
                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = onFinished,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107), contentColor = Color.Black)
                ) {
                    Text("GET STARTED", fontWeight = FontWeight.Black)
                }
            }
        }
    }
}




@Composable
fun InitialSplashScreen(primaryColor: Color) {
    val infiniteTransition = rememberInfiniteTransition(label = "splash")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        // Fallback image since img_launcher_premium is missing
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer(scaleX = scale, scaleY = scale)
                .alpha(0.6f),
            contentScale = ContentScale.Fit
        )

        // Overlay Gradient ដើម្បីឱ្យមើលទៅ Premium និងងាយស្រួលមើលអក្សរ
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.9f))
                    )
                )
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
        ) {
            Text(
                "KIIP Study Club",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Black,
                    letterSpacing = 4.sp,
                    shadow = Shadow(Color.Black, Offset(2f, 2f), 4f)
                ),
                color = Color(0xFFFFC107)
            )
            
            Text(
                "Intelligence Learning Platform",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.height(16.dp))

            Text(
                "AI LEARNING ENGINE",
                style = MaterialTheme.typography.labelSmall,
                color = primaryColor.copy(alpha = 0.6f),
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(40.dp))

            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    modifier = Modifier.size(50.dp),
                    color = Color(0xFFFFC107),
                    strokeWidth = 2.dp
                )
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(Color(0xFFFFC107), CircleShape)
                        .graphicsLayer(alpha = pulseAlpha)
                )
            }
        }
    }
}





@Composable
fun RewardedAdDialog(message: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("មាតិកាពិសេស (Premium)", fontWeight = FontWeight.Black) },
        text = { Text(message) },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107), contentColor = Color.Black)
            ) { Text("ទស្សនាវីដេអូ", fontWeight = FontWeight.Bold) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("បោះបង់") }
        },
        shape = RoundedCornerShape(24.dp)
    )
}

@Composable
fun NativeAdArea(provider: String, adId: String) {
    if (adId.isEmpty()) return
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color.Gray.copy(0.2f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AdsClick, null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                Spacer(Modifier.width(8.dp))
                Text("Sponsored", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
            
            Spacer(Modifier.height(12.dp))
            
            // Native Ad Layout Placeholder
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = Color.Gray.copy(0.3f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Image, null, tint = Color.Gray)
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Box(Modifier
                        .fillMaxWidth(0.7f)
                        .height(12.dp)
                        .background(Color.Gray.copy(0.3f), RoundedCornerShape(4.dp)))
                    Spacer(Modifier.height(6.dp))
                    Box(Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(Color.Gray.copy(0.2f), RoundedCornerShape(4.dp)))
                }
            }
            
            Spacer(Modifier.height(12.dp))
            
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Install / Learn More")
            }
            
            Text(
                "NATIVE AD: $provider",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray.copy(0.5f),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}




@Composable
fun InChatAdBubble(config: AdConfig) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(0.5f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color.Gray.copy(0.2f))
    ) {
        Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AdsClick, null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                Spacer(Modifier.width(8.dp))
                Text("Sponsored Message", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
            Spacer(Modifier.height(4.dp))
            Text(
                "AD: ${config.inChatProvider} Content Area",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Click to learn more about this offer.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllLevelsScreen(onLvl: (String) -> Unit, onBack: () -> Unit) {
    val levels = HomeCacheStore.levels
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("កម្រិតសិក្សាទាំងអស់", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        if (isLandscape) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentPadding = PaddingValues(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(levels.size) { index ->
                    val level = levels[index]
                    LevelCard(level, fullWidth = true) { onLvl(level.levelName) }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                levels.forEachIndexed { index, level ->
                    item {
                        LevelCard(level, fullWidth = true) { onLvl(level.levelName) }
                    }
                    
                    // បង្ហាញ Native Ad រៀងរាល់ ៤ កម្រិតសិក្សា
                    val adConfig = HomeCacheStore.adConfig
                    if (adConfig.isEnabled && adConfig.nativeMenuId.isNotEmpty() && (index + 1) % 4 == 0) {
                        item {
                            NativeAdArea(adConfig.nativeMenuProvider, adConfig.nativeMenuId)
                        }
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllPdfsScreen(onPdf: (String, String?, String?) -> Unit, onBack: () -> Unit, onUpload: () -> Unit) {
    val context = LocalContext.current
    val density = LocalDensity.current.density
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    val cloudPdfs = HomeCacheStore.pdfBooks
    var assetPdfs by remember { mutableStateOf(emptyList<PdfBook>()) }
    
    LaunchedEffect(Unit) {
        try {
            val files = context.assets.list("")?.filter { it.lowercase().endsWith(".pdf") } ?: emptyList()
            val colors = listOf(Color(0xFF673AB7), Color(0xFFE91E63), Color(0xFF4CAF50), Color(0xFFFF9800), Color(0xFF2196F3), Color(0xFF795548))
            assetPdfs = files.mapIndexed { index, name ->
                PdfBook(name.removeSuffix(".pdf"), name, colors[index % colors.size], null, null)
            }
        } catch (e: Exception) { }
    }

    val allPdfs = remember(cloudPdfs, assetPdfs) {
        val uniqueCloud = cloudPdfs.filter { cloud ->
            val downloadLink = cloud.downloadUrl?.trim() ?: ""
            val webUrl = cloud.url?.trim() ?: ""
            val hasRealLink = (downloadLink.startsWith("http", ignoreCase = true) || webUrl.startsWith("http", ignoreCase = true))
            
            val isAlreadyInAssets = assetPdfs.any { 
                val assetName = it.fileName.lowercase().removeSuffix(".pdf").trim()
                val cloudName = cloud.fileName.lowercase().removeSuffix(".pdf").trim()
                assetName == cloudName || it.title.lowercase().trim() == cloud.title.lowercase().trim()
            }
            
            // បង្ហាញតែ Card ណាដែលមាន Link ពិតប្រាកដ និងមិនទាន់មានក្នុង Assets
            hasRealLink && !isAlreadyInAssets
        }
        assetPdfs + uniqueCloud
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("សៀវភៅលំហាត់ទាំងអស់", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(if (isLandscape) 4 else 2),
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            allPdfs.forEachIndexed { index, book ->
                item {
                    BookCard(book) { 
                        if (book.downloadUrl == null && book.url == null) {
                            onPdf(book.fileName, null, null)
                        } else {
                            onPdf(book.fileName.ifEmpty { book.title }, book.downloadUrl, book.url)
                        }
                    }
                }
                
                // បញ្ចូល Native Ad ពេញទទឹង Grid រៀងរាល់ ៦ សៀវភៅ
                val adConfig = HomeCacheStore.adConfig
                if (adConfig.isEnabled && adConfig.nativeMenuId.isNotEmpty() && (index + 1) % 6 == 0) {
                    item(span = { GridItemSpan(2) }) {
                        NativeAdArea(adConfig.nativeMenuProvider, adConfig.nativeMenuId)
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(onBack: () -> Unit) {
    val notifications = NotificationStore.notifications

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ការជូនដំណឹង") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                },
                actions = {
                    TextButton(onClick = { NotificationStore.clearAll() }) {
                        Text("សម្អាតទាំងអស់")
                    }
                }
            )
        }
    ) { padding ->
        if (notifications.isEmpty()) {
            Box(Modifier
                .fillMaxSize()
                .padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.NotificationsNone, null, Modifier.size(64.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.5f))
                    Text("មិនមានការជូនដំណឹងទេ", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        } else {
            LazyColumn(Modifier
                .fillMaxSize()
                .padding(padding)) {
                items(notifications) { n ->
                    ListItem(
                        headlineContent = { Text(n.title, fontWeight = FontWeight.Bold) },
                        supportingContent = { Text(n.message) },
                        trailingContent = { Text(n.time, style = MaterialTheme.typography.labelSmall) },
                        leadingContent = {
                            Surface(Modifier.size(40.dp), CircleShape, MaterialTheme.colorScheme.primaryContainer) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.Notifications, null, tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    )
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp)
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class) @Composable fun PrivateChatListScreen(onChat: (String, String) -> Unit, onBack: () -> Unit, onFriends: () -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser
    var chats by remember { mutableStateOf(emptyList<PrivateChat>()) }
    var loading by remember { mutableStateOf(true) }
    var showSearch by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var searchResults by remember { mutableStateOf(emptyList<Map<String, Any>>()) }
    var senderName by remember { mutableStateOf("") }
    
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val callActivity = remember(context) { context.findActivity() }

    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid -> FirebaseHelper.fetchUserData(uid) { data -> senderName = data["studentId"]?.toString() ?: "User" } }
    }

    DisposableEffect(user) { 
        val reg = FirebaseHelper.listenToUserPrivateChats(user?.uid ?: "") { list, _ -> 
            chats = list ?: emptyList()
            loading = false 
        }
        onDispose { reg.remove() } 
    }

    Scaffold(
        topBar = { 
            TopAppBar(
                title = { Text("Private Chats") }, 
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                actions = {
                    // ប៊ូតុងឆាតទៅ Admin ជ(2)
                    IconButton(onClick = { 
                        FirebaseHelper.searchUserByStudentId("ជ(2)") { results ->
                            val admin = results.find { it["studentId"] == "ជ(2)" }
                            if (admin != null) {
                                val adminUid = admin["uid"]?.toString() ?: ""
                                onChat(adminUid, "ជ(2)")
                            }
                        }
                    }) {
                        Icon(Icons.Default.SupportAgent, "Chat with Admin", tint = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { /* Handle Group Creation Dialog */ }) {
                        Icon(Icons.Default.GroupAdd, "Create Group")
                    }
                    IconButton(onClick = onFriends) {
                        Icon(Icons.Default.People, "Friends")
                    }
                    IconButton(onClick = { showSearch = true }) {
                        Icon(Icons.Default.PersonAdd, "Add Friend")
                    }
                }
            ) 
        }
    ) { padding -> 
        Box(Modifier
            .padding(padding)
            .fillMaxSize()) { 
            if (loading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center)) 
            } else if (chats.isEmpty()) {
                Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.ChatBubbleOutline, null, Modifier.size(64.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.5f))
                    Text("No messages yet", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    TextButton(onClick = { showSearch = true }) { Text("Find someone to chat with") }
                }
            } else {
                LazyColumn(Modifier.fillMaxSize()) { 
                    items(chats) { chat -> 
                        val otherId = chat.participantIds.find { it != user?.uid } ?: ""
                        var otherName by remember { mutableStateOf("User") }
                        LaunchedEffect(otherId) {
                            FirebaseHelper.fetchUserData(otherId) { data ->
                                otherName = data["studentId"]?.toString() ?: "User"
                            }
                        }
                        Card(
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                                .clickable { onChat(otherId, otherName) },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                        ) { 
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(Modifier.size(40.dp), CircleShape, MaterialTheme.colorScheme.primaryContainer) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(otherName.take(1).uppercase(), color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Bold)
                                    }
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(otherName, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
                                    Text(chat.lastMessage, maxLines = 1, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                
                                Icon(Icons.Default.Call, null, tint = Color.Gray.copy(0.3f), modifier = Modifier.size(24.dp))
                            }
                        } 
                    } 
                } 
            }
        }

        if (showSearch) {
            AlertDialog(
                onDismissRequest = { showSearch = false; searchResults = emptyList(); searchQuery = "" },
                title = { Text("ស្វែងរកមិត្តភក្តិ") },
                text = {
                    Column {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("បញ្ចូលលេខសម្គាល់សិស្ស...") },
                            leadingIcon = { Icon(Icons.Default.Search, null) },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = {
                                        FirebaseHelper.searchUserByStudentId(searchQuery) { results ->
                                            searchResults = results.filter { it["uid"] != user?.uid }
                                        }
                                    }) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowForward, "ស្វែងរក", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            },
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        LazyColumn(Modifier.heightIn(max = 200.dp)) {
                            items(searchResults) { u ->
                                val sid = u["studentId"]?.toString() ?: "Unknown"
                                val uid = u["uid"]?.toString() ?: ""
                                Row(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.AccountCircle, null, Modifier.size(32.dp), tint = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.width(8.dp))
                                    Text(sid, Modifier.weight(1f))
                                    Button(onClick = { 
                                        FirebaseHelper.sendFriendRequest(user?.uid ?: "", senderName, uid)
                                        showSearch = false
                                    }) { Text("បន្ថែម") }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showSearch = false; searchResults = emptyList(); searchQuery = "" }) { Text("បិទ") }
                }
            )
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable fun FriendsScreen(onChat: (Friend) -> Unit, onBack: () -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser
    var friends by remember { mutableStateOf(emptyList<Friend>()) }
    var requests by remember { mutableStateOf(emptyList<FriendRequest>()) }
    var userName by remember { mutableStateOf("") }
    
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val callActivity = remember(context) { context.findActivity() }
    
    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid -> FirebaseHelper.fetchUserData(uid) { data -> userName = data["studentId"]?.toString() ?: "User" } }
    }
    
    DisposableEffect(user) {
        val regF = FirebaseHelper.listenToFriends(user?.uid ?: "") { friends = it }
        val regR = FirebaseHelper.listenToFriendRequests(user?.uid ?: "") { requests = it }
        onDispose { regF.remove(); regR.remove() }
    }
    
    Scaffold(
        topBar = { TopAppBar(title = { Text("Friends") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }
    ) { padding ->
        LazyColumn(Modifier
            .padding(padding)
            .fillMaxSize()) {
            if (requests.isNotEmpty()) {
                item { Text("Requests", Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium) }
                items(requests) { req ->
                    Card(Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp)) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(req.fromName, Modifier.weight(1f))
                            TextButton(onClick = { 
                                FirebaseHelper.respondToFriendRequest(req.id, false, req.fromId, user?.uid ?: "", req.fromName, userName)
                                NotificationStore.removeNotification(req.id.hashCode())
                            }) { Text("Cancel", color = MaterialTheme.colorScheme.error) }
                            Button(onClick = { 
                                FirebaseHelper.respondToFriendRequest(req.id, true, req.fromId, user?.uid ?: "", req.fromName, userName)
                                NotificationStore.removeNotification(req.id.hashCode())
                            }) { Text("Confirm") }
                        }
                    }
                }
            }
            
            item { Text("Your Friends", Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium) }
            if (friends.isEmpty()) {
                item { Text("No friends yet", Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant) }
            } else {
                items(friends) { friend ->
                    Card(Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        .clickable { onChat(friend) }) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccountCircle, null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(friend.studentId, fontWeight = FontWeight.Bold)
                                Text("UID: ${friend.uid.take(8)}", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                            }
                            
                            Icon(Icons.Default.Call, null, tint = Color.Gray.copy(0.3f), modifier = Modifier.size(24.dp))
                            Spacer(Modifier.width(12.dp))
                            Icon(Icons.Default.VideoCall, null, tint = Color.Gray.copy(0.3f), modifier = Modifier.size(24.dp))
                        }
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class) @Composable fun PrivateChatScreen(pid: String, pname: String, onBack: () -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser; var msgs by remember { mutableStateOf(emptyList<PrivateMessage>()) }; var input by remember { mutableStateOf("") }; val cid = FirebaseHelper.getPrivateChatId(user?.uid ?: "", pid)
    val context = LocalContext.current
    val density = LocalDensity.current.density

    
    // ស្វែងរក Activity ឱ្យបានច្បាស់លាស់បំផុត
    val activity = remember(context) { 
        var c = context
        while (c is ContextWrapper) {
            if (c is AppCompatActivity) break
            c = c.baseContext
        }
        c as? AppCompatActivity ?: (context as? AppCompatActivity)
    }
    
    val imageLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { FirebaseHelper.uploadMedia(context, it, "chat_images") { url ->
            if (url != null) FirebaseHelper.sendPrivateMessage(cid, PrivateMessage(text = "Sent an image", senderId = user?.uid ?: "", type = "IMAGE", mediaUrl = url), listOf(user?.uid ?: "", pid))
        } }
    }
    
    LaunchedEffect(msgs) {
        if (msgs.isNotEmpty()) {
            val prefs = context.getSharedPreferences("chat_prefs", Context.MODE_PRIVATE)
            prefs.edit().putLong("last_read_$cid", System.currentTimeMillis()).apply()
        }
    }

    DisposableEffect(cid) { val reg = FirebaseHelper.listenToPrivateMessages(cid) { msgs = it }; onDispose { reg.remove() } }
    Scaffold(topBar = { 
        TopAppBar(
            title = { Text(pname) }, 
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
            actions = {
                // Call buttons removed for cleanup
            }
        ) 
    }) { padding ->
        Column(Modifier
            .padding(padding)
            .fillMaxSize()) { 
            LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { 
                itemsIndexed(msgs) { index, msg ->
                    val isMe = msg.senderId == user?.uid
                    
                    // Logic បង្ហាញ In-Chat Ad
                    val config = HomeCacheStore.adConfig
                    if (config.isEnabled && config.inChatId.isNotEmpty()) {
                        val messagePos = index + 1
                        val showAd = if (messagePos == config.inChatFirstTime) true 
                                     else (messagePos > config.inChatFirstTime && (messagePos - config.inChatFirstTime) % config.inChatInterval == 0)
                        
                        if (showAd) {
                            InChatAdBubble(config)
                            Spacer(Modifier.height(8.dp))
                        }
                    }

                    Box(Modifier.fillMaxWidth(), contentAlignment = if (isMe) Alignment.CenterEnd else Alignment.CenterStart) {
                        Surface(
                            color = if (isMe) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Column(Modifier.padding(12.dp)) {
                                if (msg.type == "IMAGE" && msg.mediaUrl != null) {
                                    // Placeholder for image - In real app use Coil library
                                    Card(Modifier.size(200.dp), shape = RoundedCornerShape(8.dp)) {
                                        Box(Modifier
                                            .fillMaxSize()
                                            .background(Color.Gray), contentAlignment = Alignment.Center) {
                                            Icon(Icons.Default.Image, null, tint = Color.White)
                                            Text("Image Attached", Modifier
                                                .align(Alignment.BottomCenter)
                                                .padding(8.dp), color = Color.White, style = MaterialTheme.typography.labelSmall)
                                        }
                                    }
                                } else if (msg.type == "VOICE") {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(Icons.Default.PlayArrow, null)
                                        Spacer(Modifier.width(8.dp))
                                        Text("Voice Message")
                                    }
                                } else {
                                    Text(msg.text, color = if (isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer)
                                }
                            }
                        }
                    }
                } 
            }
            Row(Modifier
                .fillMaxWidth()
                .padding(8.dp), verticalAlignment = Alignment.CenterVertically) { 
                var showAttachments by remember { mutableStateOf(false) }
                IconButton(onClick = { showAttachments = true }) { Icon(Icons.Default.Add, null, tint = MaterialTheme.colorScheme.primary) }
                
                TextField(input, { input = it }, Modifier.weight(1f), placeholder = { Text("សារ...") }, shape = RoundedCornerShape(24.dp), colors = TextFieldDefaults.colors(focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent))
                
                Spacer(Modifier.width(8.dp))
                FloatingActionButton(onClick = { if (input.isNotBlank()) { FirebaseHelper.sendPrivateMessage(cid, PrivateMessage(text = input, senderId = user?.uid ?: "", type = "TEXT"), listOf(user?.uid ?: "", pid)); input = "" } }, shape = CircleShape, modifier = Modifier.size(48.dp)) { Icon(Icons.AutoMirrored.Filled.Send, null) }
                
                if (showAttachments) {
                    AlertDialog(
                        onDismissRequest = { showAttachments = false },
                        title = { Text("ផ្ញើឯកសារ") },
                        text = {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                AttachmentItem(Icons.Default.Image, "រូបភាព") { imageLauncher.launch("image/*"); showAttachments = false }
                                AttachmentItem(Icons.Default.Mic, "សំឡេង") { /* Logic for Voice record would go here */ showAttachments = false }
                                AttachmentItem(Icons.Default.Description, "ឯកសារ") { /* Logic for File picker */ showAttachments = false }
                            }
                        },
                        confirmButton = { TextButton(onClick = { showAttachments = false }) { Text("បោះបង់") } }
                    )
                }
            } 
        } 
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityChatScreen(onBack: () -> Unit, onPriv: (String, String) -> Unit) {
    val user = FirebaseAuth.getInstance().currentUser
    var msgs by remember { mutableStateOf(emptyList<CommunityMessage>()) }
    var input by remember { mutableStateOf("") }
    var senderName by remember { mutableStateOf("User") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(user?.uid) {
        user?.uid?.let { uid ->
            FirebaseHelper.fetchUserData(uid) { data ->
                senderName = data["studentId"]?.toString() ?: user.displayName ?: "User"
            }
        }
    }

    DisposableEffect(Unit) {
        val reg = FirebaseHelper.listenToCommunityMessages { fetchedMsgs ->
            msgs = fetchedMsgs.sortedBy { it.timestamp }
            if (msgs.isNotEmpty()) {
                scope.launch { listState.animateScrollToItem(msgs.size - 1) }
            }
        }
        onDispose { reg.remove() }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("សហគមន៍ KIIP", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("${msgs.size} សារក្នុងក្រុម", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                },
                actions = {
                    IconButton(onClick = { }) { Icon(Icons.Default.Search, null) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f))
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val groupedMessages = msgs.groupBy { 
                    val sdf = java.text.SimpleDateFormat("dd MMMM yyyy", java.util.Locale.getDefault())
                    sdf.format(java.util.Date(it.timestamp))
                }

                groupedMessages.forEach { (date, messagesForDate) ->
                    item {
                        Box(Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    date,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    
                    items(messagesForDate) { msg ->
                        val isMe = msg.senderId == user?.uid
                        CommunityMessageBubble(msg, isMe, onAvatarClick = { onPriv(msg.senderId, msg.senderName) })
                    }
                }
            }

            // Input Area
            Surface(
                tonalElevation = 8.dp,
                shadowElevation = 12.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .navigationBarsPadding(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.AddCircle, null, tint = MaterialTheme.colorScheme.primary)
                    }
                    
                    TextField(
                        value = input,
                        onValueChange = { input = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("សរសេរសាររបស់អ្នក...") },
                        shape = RoundedCornerShape(28.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        maxLines = 4
                    )
                    
                    Spacer(Modifier.width(12.dp))
                    
                    FloatingActionButton(
                        onClick = {
                            if (input.isNotBlank()) {
                                FirebaseHelper.sendCommunityMessage(
                                    CommunityMessage(
                                        text = input,
                                        senderId = user?.uid ?: "",
                                        senderName = senderName
                                    )
                                ) {}
                                input = ""
                            }
                        },
                        modifier = Modifier.size(48.dp),
                        shape = CircleShape,
                        containerColor = MaterialTheme.colorScheme.primary,
                        elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, null, tint = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }
        }
    }
}




@Composable
fun CommunityMessageBubble(msg: CommunityMessage, isMe: Boolean, onAvatarClick: () -> Unit) {
    val time = remember(msg.timestamp) {
        val sdf = java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())
        sdf.format(java.util.Date(msg.timestamp))
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Bottom
    ) {
        if (!isMe) {
            Surface(
                modifier = Modifier
                    .size(36.dp)
                    .clickable { onAvatarClick() },
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        msg.senderName.take(1).uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Spacer(Modifier.width(10.dp))
        }

        Column(
            horizontalAlignment = if (isMe) Alignment.End else Alignment.Start,
            modifier = Modifier.widthIn(max = 300.dp)
        ) {
            if (!isMe) {
                Text(
                    msg.senderName,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 6.dp, bottom = 4.dp),
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            Surface(
                color = if (isMe) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(
                    topStart = 18.dp,
                    topEnd = 18.dp,
                    bottomStart = if (isMe) 18.dp else 4.dp,
                    bottomEnd = if (isMe) 4.dp else 18.dp
                ),
                border = if (!isMe) BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)) else null,
                shadowElevation = 1.dp
            ) {
                Column(Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                    Text(
                        msg.text,
                        color = if (isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        time,
                        style = MaterialTheme.typography.labelSmall,
                        color = (if (isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant).copy(alpha = 0.7f),
                        modifier = Modifier
                            .align(Alignment.End)
                            .padding(top = 4.dp)
                    )
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    scroll: HomeScrollLayout,
    onLvl: (String) -> Unit,
    onAllL: () -> Unit,
    onPdf: (String, String?, String?) -> Unit,
    onAllP: () -> Unit,
    onChat: () -> Unit,
    onPriv: () -> Unit,
    unread: Boolean,
    onNot: () -> Unit,
    count: Int,
    onAi: () -> Unit,
    onScan: () -> Unit,
    onGeminiLive: () -> Unit,
    onYoutubeLive: () -> Unit,
    onWorkbook: (String) -> Unit,
    state: LazyListState = rememberLazyListState()
) {
    val user = FirebaseAuth.getInstance().currentUser
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val levels = HomeCacheStore.levels
    val pdfBooks = HomeCacheStore.pdfBooks
    val isLoading = !HomeCacheStore.isDataLoaded
    
    // ស្វែងរក PDF ទាំងអស់ពីក្នុង Assets ដោយស្វ័យប្រវត្តិ
    var assetPdfs by remember { mutableStateOf(emptyList<PdfBook>()) }
    LaunchedEffect(Unit) {
        HomeCacheStore.refreshData()
        try {
            val files = context.assets.list("")?.filter { it.lowercase().endsWith(".pdf") } ?: emptyList()
            val colors = listOf(Color(0xFF673AB7), Color(0xFFE91E63), Color(0xFF4CAF50), Color(0xFFFF9800), Color(0xFF2196F3), Color(0xFF795548))
            assetPdfs = files.mapIndexed { index, name ->
                PdfBook(name.removeSuffix(".pdf"), name, colors[index % colors.size], null, null)
            }
        } catch (e: Exception) { Log.e("Assets", "Error listing pdfs", e) }
    }

    val validCloudPdfs = pdfBooks.filter { book ->
        val downloadLink = book.downloadUrl?.trim() ?: ""
        val webUrl = book.url?.trim() ?: ""
        // ត្រងយកតែឯកសារណាដែលមាន Link ពិតប្រាកដ (ផ្ដើមដោយ http)
        val hasRealLink = (downloadLink.startsWith("http", ignoreCase = true) || webUrl.startsWith("http", ignoreCase = true))
        
        val isAlreadyInAssets = assetPdfs.any { 
            val assetName = it.fileName.lowercase().removeSuffix(".pdf").trim()
            val cloudName = book.fileName.lowercase().removeSuffix(".pdf").trim()
            assetName == cloudName || it.title.lowercase().trim() == book.title.lowercase().trim()
        }
        
        // បើគ្មាន Link ទេ គឺលុបចោល Card ហ្នឹងតែម្ដង
        hasRealLink && !isAlreadyInAssets
    }

    val remoteConfig = remember { Firebase.remoteConfig }
    var showCallFeatures by remember { mutableStateOf(true) } // បង្ខំឱ្យបង្ហាញជានិច្ច

    LaunchedEffect(Unit) {
        // កំណត់ឲ្យទាញយកភ្លាមៗ (Development Mode)
        val configSettings = com.google.firebase.remoteconfig.remoteConfigSettings {
            minimumFetchIntervalInSeconds = 0
        }
        remoteConfig.setConfigSettingsAsync(configSettings)
        
        remoteConfig.fetchAndActivate().addOnCompleteListener { 
            if (it.isSuccessful) {
                showCallFeatures = remoteConfig.getBoolean("show_call_features")
            }
        }
    }

    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            context.getString(R.string.welcome_user, user?.displayName ?: "S"),
                            style = (if (isLandscape) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium).copy(
                                shadow = androidx.compose.ui.graphics.Shadow(
                                    color = Color.Black.copy(alpha = 0.3f),
                                    offset = Offset(2f, 2f),
                                    blurRadius = 4f
                                )
                            ),
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            context.getString(R.string.ready_for_lesson),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    val initial = (user?.displayName?.trim()?.firstOrNull() ?: 'S').toString().uppercase()
                    val avatarSize = if (isLandscape) 36.dp else 44.dp
                    Box(
                        modifier = Modifier
                            .padding(start = 12.dp)
                            .size(avatarSize)
                            .graphicsLayer {
                                shadowElevation = 8.dp.toPx()
                                shape = CircleShape
                                clip = true
                            }
                            .border(
                                2.dp,
                                Brush.linearGradient(
                                    listOf(
                                        Color.White.copy(0.6f),
                                        Color.Transparent
                                    )
                                ),
                                CircleShape
                            )
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.tertiary
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(initial, color = Color.White, fontWeight = FontWeight.Black, style = if (isLandscape) MaterialTheme.typography.bodyMedium else MaterialTheme.typography.titleMedium)
                    }
                },
                actions = {
                    val actionSize = if (isLandscape) 32.dp else 40.dp
                    val iconSize = if (isLandscape) 18.dp else 20.dp
                    val actionModifier = Modifier
                        .padding(horizontal = 2.dp)
                        .size(actionSize)
                        .background(
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.05f),
                            CircleShape
                        )
                    
                    BadgedBox(badge = { if (count > 0) Badge { Text(count.toString()) } }) {
                        IconButton(onClick = onNot, modifier = actionModifier) { 
                            Icon(Icons.Default.Notifications, null, tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(iconSize)) 
                        }
                    }
                    IconButton(onClick = onPriv, modifier = actionModifier) {
                        BadgedBox(badge = { if (unread) Badge() }) {
                            Icon(Icons.Default.Mail, null, tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(iconSize))
                        }
                    }
                    IconButton(onClick = onChat, modifier = actionModifier) { 
                        Icon(Icons.AutoMirrored.Filled.Chat, null, tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(iconSize)) 
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else {
            val heroHeight = if (isLandscape) 130.dp else 180.dp
            val heroPadding = if (isLandscape) 12.dp else 24.dp
            val heroIconSize = if (isLandscape) 48.dp else 72.dp
            val titleStyle = if (isLandscape) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineMedium
            val bodyStyle = if (isLandscape) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium

            LazyColumn(
                state = state,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(if (isLandscape) 8.dp else 16.dp),
                verticalArrangement = Arrangement.spacedBy(if (isLandscape) 10.dp else 20.dp)
            ) {
                // Feature Cards Carousel (Engine Highlight Cards)
                item {
                    val visibleFeatures = remember(showCallFeatures) {
                        mutableListOf("AI_TUTOR").apply {
                            if (showCallFeatures) add("PREMIUM_CALL")
                            add("AR_SCANNER")
                            add("COMMUNITY")
                            add("GEMINI_LIVE")
                        }
                    }
                    val featureCount = visibleFeatures.size
                    val featurePagerState = rememberPagerState(initialPage = featureCount * 100) { featureCount * 200 }
                    
                    // Auto-slide logic
                    LaunchedEffect(visibleFeatures) {
                        while (true) {
                            delay(5000)
                            featurePagerState.animateScrollToPage(featurePagerState.currentPage + 1)
                        }
                    }

                    HorizontalPager(
                        state = featurePagerState,
                        modifier = Modifier.fillMaxWidth(),
                        pageSpacing = if (isLandscape) 10.dp else 16.dp
                    ) { index ->
                        val feature = visibleFeatures[index % featureCount]
                        
                        when (feature) {
                            "AI_TUTOR" -> {
                                // AI Tutor Card
                                val infinite = rememberInfiniteTransition(label = "aiHero")
                                val floatAnim by infinite.animateFloat(
                                    initialValue = 0f, targetValue = 1f,
                                    animationSpec = infiniteRepeatable(tween(2200, easing = FastOutSlowInEasing), RepeatMode.Reverse),
                                    label = "floatAnim"
                                )
                                val shineAnim by infinite.animateFloat(
                                    initialValue = -1.5f, targetValue = 2.5f,
                                    animationSpec = infiniteRepeatable(tween(2600, easing = LinearEasing), RepeatMode.Restart),
                                    label = "shineAnim"
                                )
                                val aiGradient = Brush.linearGradient(
                                    colors = listOf(Color(0xFF4F46E5), Color(0xFF9333EA)),
                                    start = Offset(0f, 0f),
                                    end = Offset(1000f, 1000f)
                                )
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(heroHeight)
                                        .graphicsLayer {
                                            shadowElevation = 12.dp.toPx()
                                            shape = RoundedCornerShape(24.dp)
                                            clip = true
                                        },
                                    shape = RoundedCornerShape(24.dp),
                                    onClick = onAi
                                ) {
                                    Box(modifier = Modifier
                                        .fillMaxSize()
                                        .background(aiGradient)) {
                                        // Abstract Background pattern
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            drawCircle(
                                                color = Color.White.copy(alpha = 0.06f),
                                                radius = size.minDimension * 0.85f,
                                                center = Offset(size.width * 0.9f, size.height * 0.2f)
                                            )
                                            drawCircle(
                                                color = Color.White.copy(alpha = 0.05f),
                                                radius = size.minDimension * 0.4f,
                                                center = Offset(size.width * 0.12f, size.height * 0.95f)
                                            )
                                        }

                                        // Moving shine sweep
                                        Box(
                                            Modifier
                                                .fillMaxSize()
                                                .graphicsLayer {
                                                    rotationZ = 18f
                                                    translationX = shineAnim * size.width
                                                }
                                                .background(
                                                    Brush.horizontalGradient(
                                                        listOf(
                                                            Color.Transparent,
                                                            Color.White.copy(alpha = 0.18f),
                                                            Color.Transparent
                                                        )
                                                    )
                                                )
                                        )

                                        Row(
                                            Modifier
                                                .padding(heroPadding)
                                                .fillMaxSize(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(Modifier.weight(1f)) {
                                                Surface(
                                                    color = Color.White.copy(alpha = 0.2f),
                                                    shape = RoundedCornerShape(50.dp)
                                                ) {
                                                    Row(
                                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Icon(Icons.Default.Bolt, null, tint = Color(0xFFFFD54F), modifier = Modifier.size(12.dp))
                                                        Spacer(Modifier.width(4.dp))
                                                        Text(
                                                            stringResource(R.string.feature_new),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = Color.White,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                }
                                                Spacer(Modifier.height(4.dp))
                                                Text(
                                                    stringResource(R.string.ai_tutor_title),
                                                    style = titleStyle,
                                                    fontWeight = FontWeight.Black,
                                                    color = Color.White
                                                )
                                                Text(
                                                    stringResource(R.string.ai_hero_desc),
                                                    style = bodyStyle,
                                                    color = Color.White.copy(0.8f),
                                                    maxLines = 1,
                                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                                                )
                                            }
                                            Icon(
                                                Icons.Default.AutoAwesome,
                                                null,
                                                modifier = Modifier
                                                    .size(heroIconSize)
                                                    .graphicsLayer {
                                                        translationY = (floatAnim - 0.5f) * 12f
                                                        rotationZ = (floatAnim - 0.5f) * 12f
                                                    },
                                                tint = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                            "PREMIUM_CALL" -> {
                                // Video Call Promo Card
                                val infinite = rememberInfiniteTransition(label = "callHero")
                                val pulse by infinite.animateFloat(
                                    initialValue = 1f, targetValue = 1.2f,
                                    animationSpec = infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse),
                                    label = "pulse"
                                )
                                
                                val callGradient = Brush.linearGradient(
                                    colors = listOf(Color(0xFF0EA5E9), Color(0xFF2563EB)),
                                    start = Offset(0f, 1000f),
                                    end = Offset(1000f, 0f)
                                )
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(heroHeight)
                                        .graphicsLayer {
                                            shadowElevation = 12.dp.toPx()
                                            shape = RoundedCornerShape(24.dp)
                                            clip = true
                                        },
                                    shape = RoundedCornerShape(24.dp),
                                    onClick = onPriv
                                ) {
                                    Box(modifier = Modifier
                                        .fillMaxSize()
                                        .background(callGradient)) {
                                        Canvas(Modifier.fillMaxSize()) {
                                            drawCircle(Color.White.copy(0.1f), radius = pulse * 80.dp.toPx(), center = Offset(size.width * 0.85f, size.height * 0.5f))
                                        }

                                        Row(
                                            Modifier
                                                .padding(heroPadding)
                                                .fillMaxSize(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(Modifier.weight(1f)) {
                                                Surface(
                                                    color = Color.White.copy(alpha = 0.2f),
                                                    shape = RoundedCornerShape(50.dp)
                                                ) {
                                                    Row(
                                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
                                                        verticalAlignment = Alignment.CenterVertically
                                                    ) {
                                                        Icon(Icons.Default.VideoCall, null, tint = Color.White, modifier = Modifier.size(12.dp))
                                                        Spacer(Modifier.width(4.dp))
                                                        Text(
                                                            stringResource(R.string.feature_premium_call),
                                                            style = MaterialTheme.typography.labelSmall,
                                                            color = Color.White,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    }
                                                }
                                                Spacer(Modifier.height(4.dp))
                                                Text(
                                                    stringResource(R.string.feature_call_title),
                                                    style = titleStyle,
                                                    fontWeight = FontWeight.Black,
                                                    color = Color.White
                                                )
                                                Text(
                                                    stringResource(R.string.feature_call_desc),
                                                    style = bodyStyle,
                                                    color = Color.White.copy(0.8f),
                                                    maxLines = 1,
                                                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                                                )
                                            }
                                            Icon(
                                                Icons.Default.Duo,
                                                null,
                                                modifier = Modifier.size(heroIconSize),
                                                tint = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                            "AR_SCANNER" -> {
                                // AR Translator Card
                                val orangeGradient = Brush.linearGradient(listOf(Color(0xFFFF9800), Color(0xFFFF5722)))
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(heroHeight)
                                        .graphicsLayer {
                                            shadowElevation = 12.dp.toPx(); shape =
                                            RoundedCornerShape(24.dp); clip = true
                                        },
                                    shape = RoundedCornerShape(24.dp),
                                    onClick = onScan
                                ) {
                                    Box(Modifier
                                        .fillMaxSize()
                                        .background(orangeGradient)) {
                                        Column(Modifier
                                            .padding(heroPadding)
                                            .fillMaxSize(), verticalArrangement = Arrangement.Center) {
                                            Surface(color = Color.White.copy(0.2f), shape = RoundedCornerShape(50.dp)) {
                                                Text(stringResource(R.string.feature_ar_scanner), Modifier.padding(horizontal = 10.dp, vertical = 2.dp), color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                            }
                                            Spacer(Modifier.height(4.dp))
                                            Text(stringResource(R.string.feature_ar_scanner), style = titleStyle, fontWeight = FontWeight.Black, color = Color.White)
                                            Text(stringResource(R.string.feature_ar_desc), style = bodyStyle, color = Color.White.copy(0.9f), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                        }
                                        Icon(Icons.Default.CameraAlt, null, modifier = Modifier
                                            .align(Alignment.CenterEnd)
                                            .padding(end = 16.dp)
                                            .size(heroIconSize), tint = Color.White.copy(0.2f))
                                    }
                                }
                            }
                            "COMMUNITY" -> {
                                // Community Card
                                val pinkGradient = Brush.linearGradient(listOf(Color(0xFFE91E63), Color(0xFF880E4F)))
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(heroHeight)
                                        .graphicsLayer {
                                            shadowElevation = 12.dp.toPx(); shape =
                                            RoundedCornerShape(24.dp); clip = true
                                        },
                                    shape = RoundedCornerShape(24.dp),
                                    onClick = onChat
                                ) {
                                    Box(Modifier
                                        .fillMaxSize()
                                        .background(pinkGradient)) {
                                        Column(Modifier
                                            .padding(heroPadding)
                                            .fillMaxSize(), verticalArrangement = Arrangement.Center) {
                                            Surface(color = Color.White.copy(0.2f), shape = RoundedCornerShape(50.dp)) {
                                                Text(stringResource(R.string.feature_community), Modifier.padding(horizontal = 10.dp, vertical = 2.dp), color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                            }
                                            Spacer(Modifier.height(4.dp))
                                            Text(stringResource(R.string.feature_community), style = titleStyle, fontWeight = FontWeight.Black, color = Color.White)
                                            Text(stringResource(R.string.feature_community_desc), style = bodyStyle, color = Color.White.copy(0.9f), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                        }
                                        Icon(Icons.AutoMirrored.Filled.Chat, null, modifier = Modifier
                                            .align(Alignment.CenterEnd)
                                            .padding(end = 16.dp)
                                            .size(heroIconSize), tint = Color.White.copy(0.2f))
                                    }
                                }
                            }
                            "GEMINI_LIVE" -> {
                                // Gemini Live Card
                                val goldGradient = Brush.linearGradient(listOf(Color(0xFF1967D2), Color(0xFF4285F4)))
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(heroHeight)
                                        .graphicsLayer {
                                            shadowElevation = 12.dp.toPx(); shape =
                                            RoundedCornerShape(24.dp); clip = true
                                        },
                                    shape = RoundedCornerShape(24.dp),
                                    onClick = onGeminiLive
                                ) {
                                    Box(Modifier
                                        .fillMaxSize()
                                        .background(goldGradient)) {
                                        Column(Modifier
                                            .padding(heroPadding)
                                            .fillMaxSize(), verticalArrangement = Arrangement.Center) {
                                            Surface(color = Color.White.copy(0.2f), shape = RoundedCornerShape(50.dp)) {
                                                Text(stringResource(R.string.feature_ai_live), Modifier.padding(horizontal = 10.dp, vertical = 2.dp), color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                            }
                                            Spacer(Modifier.height(4.dp))
                                            Text(stringResource(R.string.feature_ai_live), style = titleStyle, fontWeight = FontWeight.Black, color = Color.White)
                                            Text(stringResource(R.string.feature_ai_live_desc), style = bodyStyle, color = Color.White.copy(0.9f), maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                                        }
                                        Icon(Icons.Default.Mic, null, modifier = Modifier
                                            .align(Alignment.CenterEnd)
                                            .padding(end = 16.dp)
                                            .size(heroIconSize), tint = Color.White.copy(0.2f))
                                    }
                                }
                            }
                            else -> {}
                        }
                    }
                }



                // Study Levels Section
                item {
                    SectionHeader(stringResource(R.string.all_study_levels), MaterialTheme.colorScheme.primary, stringResource(R.string.view_all), onAllL)
                    
                    if (isLandscape || scroll == HomeScrollLayout.HORIZONTAL) {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 12.dp else 16.dp),
                            contentPadding = PaddingValues(horizontal = 4.dp, vertical = if (isLandscape) 4.dp else 8.dp)
                        ) {
                            items(levels) { level ->
                                LevelCard(level) { onLvl(level.levelName) }
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.padding(horizontal = 4.dp)) {
                            levels.forEach { level ->
                                LevelCard(level, fullWidth = true) { onLvl(level.levelName) }
                            }
                        }
                    }
                }

                // Study Books (E-Book) Section
                item {
                    SectionHeader(stringResource(R.string.study_books), Color(0xFFFFC107))
                    
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 12.dp else 16.dp),
                        contentPadding = PaddingValues(vertical = if (isLandscape) 4.dp else 8.dp)
                    ) {
                        val studyBooks = listOf(
                            "Study Book Level 1" to "Level 1",
                            "Study Book Level 2" to "Level 2",
                            "Study Book Level 3" to "Level 3",
                            "Study Book Level 4" to "Level 4"
                        )
                        items(studyBooks, key = { it.first }) { (fullTitle, label) ->
                            StudyBookCard(bookTitle = fullTitle, displayLabel = "Study Book $label") { 
                                onWorkbook(fullTitle) 
                            }
                        }
                    }
                }

                // Work Books (E-Book) Section
                item {
                    SectionHeader(stringResource(R.string.work_books), Color(0xFF4CAF50))
                    
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 12.dp else 16.dp),
                        contentPadding = PaddingValues(vertical = if (isLandscape) 4.dp else 8.dp)
                    ) {
                        val workBooks = listOf(
                            "Work Book Level 1" to "Level 1",
                            "Work Book Level 2" to "Level 2",
                            "Work Book Level 3" to "Level 3",
                            "Work Book Level 4" to "Level 4"
                        )
                        items(workBooks, key = { it.first }) { (fullTitle, label) ->
                            StudyBookCard(bookTitle = fullTitle, displayLabel = "WB $label") {
                                onWorkbook(fullTitle) 
                            }
                        }
                    }
                }

                // PDF Books Section (Work Books) - Hide if empty
                if (assetPdfs.isNotEmpty() || validCloudPdfs.isNotEmpty()) {
                    item {
                        SectionHeader(stringResource(R.string.all_pdf_lessons), Color(0xFF2196F3), stringResource(R.string.view_all), onAllP)
                        
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 12.dp else 16.dp),
                            contentPadding = PaddingValues(vertical = if (isLandscape) 4.dp else 8.dp)
                        ) {
                            // ១. បង្ហាញ PDF ទាំងអស់ដែលរកឃើញក្នុង Assets (ប្រើបាន Offline)
                            items(assetPdfs, key = { "asset_${it.fileName.ifEmpty { it.title }}" }) { book ->
                                BookCard(book) { 
                                    onPdf(book.fileName, null, null) 
                                }
                            }
                            
                            // ២. បង្ហាញ PDF បន្ថែមពី Cloud Firestore (Online)
                            items(validCloudPdfs, key = { "cloud_${it.fileName.ifEmpty { it.title }}" }) { book ->
                                BookCard(book) { onPdf(book.fileName.ifEmpty { book.title }, book.downloadUrl, book.url) }
                            }
                        }
                    }
                }
                
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    accent: Color,
    actionText: String? = null,
    onAction: (() -> Unit)? = null
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                Modifier
                    .width(5.dp)
                    .height(if (isLandscape) 20.dp else 26.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Brush.verticalGradient(listOf(accent, accent.copy(alpha = 0.5f))))
            )
            Spacer(Modifier.width(8.dp))
            Text(
                title,
                style = if (isLandscape) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (actionText != null && onAction != null) {
            TextButton(onClick = onAction) { Text(actionText, fontWeight = FontWeight.Bold) }
        }
    }
}




@Composable
fun LevelCard(level: QuizLevel, fullWidth: Boolean = false, onClick: () -> Unit) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val cardHeight = if (isLandscape) 95.dp else 135.dp
    val cardPadding = if (isLandscape) 10.dp else 20.dp
    val colors = MaterialTheme.colorScheme
    val isDark = colors.surface.luminance() < 0.5f
    
    // Clean level number (e.g., "LEVEL 1" -> "1")
    val cleanLevel = level.levelNumber.filter { it.isDigit() }.ifEmpty { level.levelNumber }
    
    // Get localized level name
    val levelResId = when(cleanLevel) {
        "1" -> R.string.level_1
        "2" -> R.string.level_2
        "3" -> R.string.level_3
        "4" -> R.string.level_4
        "5" -> R.string.level_5
        else -> null
    }
    val displayTitle = if (levelResId != null) stringResource(levelResId) else level.levelName
    
    // បន្ថែម Scale Animation ពេលចុច
    val interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed) 0.96f else 1f, label = "scale")

    Card(
        modifier = Modifier
            .then(if (fullWidth && !isLandscape) Modifier.fillMaxWidth() else Modifier.width(if (isLandscape) 170.dp else 200.dp))
            .height(cardHeight)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                shadowElevation = 8.dp.toPx()
                shape = RoundedCornerShape(20.dp)
                clip = true
            },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDark) Color(0xFF1E293B).copy(alpha = 0.85f) else Color.White.copy(alpha = 0.9f)
        ),
        border = BorderStroke(1.dp, level.color.copy(alpha = 0.4f)),
        onClick = onClick,
        interactionSource = interactionSource
    ) {
        Box(Modifier.fillMaxSize()) {
            // Glow Effect
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(level.color.copy(alpha = 0.15f), Color.Transparent),
                        center = Offset(size.width * 0.8f, 0f),
                        radius = size.width
                    )
                )
            }

            Column(Modifier.padding(cardPadding)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = level.color.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, level.color.copy(0.3f))
                    ) {
                        Icon(
                            imageVector = when(cleanLevel) {
                                "1" -> Icons.Default.Filter1
                                "2" -> Icons.Default.Filter2
                                "3" -> Icons.Default.Filter3
                                "4" -> Icons.Default.Filter4
                                else -> Icons.Default.School
                            },
                            contentDescription = null,
                            tint = level.color,
                            modifier = Modifier
                                .padding(if (isLandscape) 4.dp else 6.dp)
                                .size(if (isLandscape) 18.dp else 24.dp)
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        color = level.color.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            MaterialTheme.colorScheme.surface.let { LocalContext.current.getString(R.string.level_badge, cleanLevel) },
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = level.color,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
                
                Spacer(Modifier.height(if (isLandscape) 6.dp else 12.dp))
                Text(
                    displayTitle,
                    style = if (isLandscape) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = if (isLandscape) 18.sp else 24.sp,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
                
                Spacer(Modifier.weight(1f))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier
                        .size(5.dp)
                        .background(level.color, CircleShape))
                    Spacer(Modifier.width(4.dp))
                    Text(LocalContext.current.getString(R.string.active_engine), style = MaterialTheme.typography.labelSmall, color = level.color.copy(0.6f), fontWeight = FontWeight.Bold, fontSize = 9.sp)
                }
            }
            
            Icon(
                Icons.Default.ChevronRight,
                null,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(if (isLandscape) 10.dp else 16.dp)
                    .size(if (isLandscape) 16.dp else 20.dp),
                tint = level.color
            )
        }
    }
}




private val studyBookCoverCache = java.util.concurrent.ConcurrentHashMap<String, Bitmap>()

private fun scaleBitmapForThumbnail(source: Bitmap, targetWidth: Int = 300): Bitmap {
    if (source.width <= targetWidth) return source
    val aspectRatio = source.height.toFloat() / source.width.toFloat()
    val targetHeight = (targetWidth * aspectRatio).toInt().coerceAtLeast(1)
    val scaled = Bitmap.createScaledBitmap(source, targetWidth, targetHeight, true)
    if (scaled != source) {
        source.recycle()
    }
    return scaled
}

@Composable
fun StudyBookCard(bookTitle: String, displayLabel: String, onClick: () -> Unit) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val cardWidth = if (isLandscape) 110.dp else 140.dp
    val cardHeight = if (isLandscape) 140.dp else 190.dp
    val context = LocalContext.current
    val cached = studyBookCoverCache[bookTitle]
    var bitmap by remember(bookTitle) { mutableStateOf<Bitmap?>(cached) }
    var isLoading by remember(bookTitle) { mutableStateOf(cached == null) }

    LaunchedEffect(bookTitle) {
        if (studyBookCoverCache.containsKey(bookTitle)) {
            bitmap = studyBookCoverCache[bookTitle]
            isLoading = false
            return@LaunchedEffect
        }
        isLoading = true

        withContext(Dispatchers.IO) {
            var foundAssetBitmap: Bitmap? = null
            try {
                val levelNum = bookTitle.filter { it.isDigit() }.ifEmpty { "0" }
                val isWorkBook = bookTitle.contains("Work", ignoreCase = true) || bookTitle.contains("WB", ignoreCase = true)
                val isStudyBook = bookTitle.contains("Study", ignoreCase = true) || bookTitle.contains("SB", ignoreCase = true)

                val assetsList = context.assets.list("pre_translated") ?: emptyArray()
                val folder = assetsList.find { f ->
                    val fLower = f.lowercase()
                    val hasLevel = fLower.contains(levelNum) || fLower.contains("level_$levelNum") || fLower.contains("level$levelNum") || fLower.contains("step$levelNum")
                    val typeMatch = if (isWorkBook) fLower.contains("work") || fLower.contains("wb")
                                   else if (isStudyBook) fLower.contains("study") || fLower.contains("sb")
                                   else true
                    hasLevel && typeMatch
                }
                if (folder != null) {
                    val assetFiles = context.assets.list("pre_translated/$folder/ko-KR")
                        ?: context.assets.list("pre_translated/$folder/km-KH")
                    val coverName = assetFiles?.firstOrNull { Regex("\\d+").find(it)?.value == "1" || it.contains("page_1") || it.contains("page (1)") }
                    if (coverName != null) {
                        val langDir = if (context.assets.list("pre_translated/$folder/ko-KR") != null) "ko-KR" else "km-KH"
                        context.assets.open("pre_translated/$folder/$langDir/$coverName").use {
                            foundAssetBitmap = BitmapFactory.decodeStream(it)
                        }
                    }
                }
            } catch (e: Exception) { }

            val finalBitmap = foundAssetBitmap 
                ?: FirebaseHelper.downloadCloudPage(context, bookTitle, "ko-KR", 0)
                ?: FirebaseHelper.downloadCloudPage(context, bookTitle, "km-KH", 0)

            if (finalBitmap != null) {
                val thumb = scaleBitmapForThumbnail(finalBitmap, 300)
                studyBookCoverCache[bookTitle] = thumb
                withContext(Dispatchers.Main) {
                    bitmap = thumb
                }
            }
        }
        isLoading = false
    }

    Column(
        modifier = Modifier
            .width(cardWidth)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(cardHeight),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(3.dp),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
        ) {
            Box(Modifier.fillMaxSize()) {
                if (bitmap != null) {
                    Image(
                        bitmap = bitmap!!.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(listOf(Color(0xFF2D2D5E), Color(0xFF1E1E2E)))
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                        } else {
                            Icon(Icons.Default.MenuBook, null, tint = Color.White.copy(0.5f), modifier = Modifier.size(36.dp))
                        }
                    }
                }

                // Label Badge
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(6.dp),
                    color = Color(0xFFFFC107),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        "E-BOOK", 
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                        color = Color.Black,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            displayLabel,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
        )
    }
}




private val pdfThumbnailCache = java.util.concurrent.ConcurrentHashMap<String, Bitmap>()

@Composable
fun BookCard(book: PdfBook, onClick: () -> Unit) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val cardWidth = if (isLandscape) 105.dp else 130.dp
    val cardHeight = if (isLandscape) 135.dp else 180.dp
    val context = LocalContext.current
    val cacheKey = book.fileName.ifEmpty { book.title }
    val cachedBitmap = pdfThumbnailCache[cacheKey]

    val isLight = MaterialTheme.colorScheme.surface.luminance() > 0.5f
    var thumbnail by remember(cacheKey) { mutableStateOf<Bitmap?>(cachedBitmap) }
    
    // បន្ថែម Scale Animation
    val interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed) 0.92f else 1f, label = "scale")
    
    LaunchedEffect(cacheKey) {
        if (pdfThumbnailCache.containsKey(cacheKey)) {
            thumbnail = pdfThumbnailCache[cacheKey]
            return@LaunchedEffect
        }

        if (book.fileName.isNotEmpty()) {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                try {
                    val finalFileName = if (book.fileName.lowercase().endsWith(".pdf")) book.fileName else "${book.fileName}.pdf"
                    val file = File(context.cacheDir, finalFileName)
                    
                    if (!file.exists()) {
                        try {
                            context.assets.open(finalFileName).use { input ->
                                file.outputStream().use { output -> input.copyTo(output) }
                            }
                        } catch (e: Exception) { }
                    }

                    if (file.exists()) {
                        val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
                        val renderer = PdfRenderer(pfd)
                        if (renderer.pageCount > 0) {
                            val page = renderer.openPage(0)
                            val targetWidth = 300
                            val scaleFactor = targetWidth.toFloat() / page.width.toFloat()
                            val targetHeight = (page.height * scaleFactor).toInt().coerceAtLeast(1)
                            val b = Bitmap.createBitmap(targetWidth, targetHeight, Bitmap.Config.ARGB_8888)
                            page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                            
                            pdfThumbnailCache[cacheKey] = b
                            withContext(Dispatchers.Main) {
                                thumbnail = b
                            }
                            page.close()
                        }
                        renderer.close()
                        pfd.close()
                    }
                } catch (e: Exception) {
                    Log.e("BookCard", "Error rendering PDF thumbnail", e)
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .width(cardWidth)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.foundation.LocalIndication.current,
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(if (isLight) 4.dp else 0.dp),
            colors = CardDefaults.cardColors(containerColor = if (thumbnail != null) Color.White else book.color),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
        ) {
            val density = LocalDensity.current
            Box(Modifier.fillMaxSize()) {
                if (thumbnail != null) {
                    Image(
                        bitmap = thumbnail!!.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    // Engine Design Overlay Fallback
                    Canvas(Modifier.fillMaxSize()) {
                        drawLine(Color.White.copy(0.15f), Offset(size.width * 0.15f, 0f), Offset(size.width * 0.15f, size.height), strokeWidth = density.run { 2.dp.toPx() })
                        val s = density.run { 20.dp.toPx() }
                        val p = density.run { 10.dp.toPx() }
                        drawLine(Color.White.copy(0.4f), Offset(p, p), Offset(p + s, p), density.run { 1.dp.toPx() })
                        drawLine(Color.White.copy(0.4f), Offset(p, p), Offset(p, p + s), density.run { 1.dp.toPx() })
                    }

                    Column(Modifier
                        .padding(16.dp)
                        .align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.AutoMirrored.Filled.MenuBook, 
                            null, 
                            tint = Color.White, 
                            modifier = Modifier
                                .size(40.dp)
                                .graphicsLayer { shadowElevation = density.run { 8.dp.toPx() } }
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            book.title.take(1),
                            style = MaterialTheme.typography.displayMedium,
                            color = Color.White.copy(alpha = 0.2f),
                            fontWeight = FontWeight.Black
                        )
                    }
                }
                
                // Tech Label at bottom
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp),
                    color = Color.Black.copy(0.3f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        "CORE-DOC v2.0", 
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                        color = Color.White.copy(0.7f),
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            if (book.fileName.isNotEmpty()) book.fileName.removeSuffix(".pdf") else book.title,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}




@Composable fun BottomNavigationBar(curr: String, ai: Boolean, stats: Boolean, prof: Boolean, onH: () -> Unit, onA: () -> Unit, onScan: () -> Unit, onP: () -> Unit, onSet: () -> Unit) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    NavigationBar(
        modifier = Modifier.then(if (isLandscape) Modifier.height(52.dp) else Modifier)
    ) { 
        NavigationBarItem(
            selected = curr == "home", 
            onClick = onH, 
            icon = { Icon(Icons.Default.Home, null) }, 
            label = { Text(stringResource(R.string.nav_home)) },
            alwaysShowLabel = !isLandscape
        )
        
        if (ai) NavigationBarItem(
            selected = curr == "ai_tutor", 
            onClick = onA, 
            icon = { Icon(Icons.Default.AutoAwesome, null) }, 
            label = { Text(stringResource(R.string.nav_ai)) },
            alwaysShowLabel = !isLandscape
        )
        
        // ប៊ូតុង Camera (Scanner) ថ្មី
        NavigationBarItem(
            selected = curr == "scan",
            onClick = onScan,
            icon = { Icon(Icons.Default.CameraAlt, "Scan") },
            label = { Text("ស្កេន") },
            alwaysShowLabel = !isLandscape
        )

        if (prof) NavigationBarItem(
            selected = curr == "profile", 
            onClick = onP, 
            icon = { Icon(Icons.Default.Person, null) }, 
            label = { Text(stringResource(R.string.nav_profile)) },
            alwaysShowLabel = !isLandscape
        )
        NavigationBarItem(
            selected = curr == "settings", 
            onClick = onSet, 
            icon = { Icon(Icons.Default.Settings, null) }, 
            label = { Text(stringResource(R.string.nav_settings)) },
            alwaysShowLabel = !isLandscape
        )
    }
}




@Composable fun LoginScreen(color: Color, lang: String, onLang: (String) -> Unit, onLogin: (String, String, Boolean) -> Unit) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val savedId = remember { context.getSharedPreferences("app_config_prefs", Context.MODE_PRIVATE).getString("saved_student_id", "") ?: "" }
    var username by remember { mutableStateOf(savedId) }
    var password by remember { mutableStateOf("") }
    var passVisible by remember { mutableStateOf(false) }
    var isRegisterMode by remember { mutableStateOf(false) }

    // State សម្រាប់ Reset Password
    var showForgotDialog by remember { mutableStateOf(false) }
    var resetId by remember { mutableStateOf("") }
    var resetUid by remember { mutableStateOf("") }
    var resetNewPass by remember { mutableStateOf("") }
    var isResetting by remember { mutableStateOf(false) }
    var resetMsg by remember { mutableStateOf<String?>(null) }

    val goldColor = Color(0xFFFFC107)
    val darkSurface = Color(0xFF0A0E1A)

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            title = { Text(stringResource(R.string.reset_password_title), fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    if (resetMsg != null) {
                        Text(resetMsg!!, color = if(resetMsg!!.contains("ជោគជ័យ") || resetMsg!!.lowercase().contains("success")) Color(0xFF4CAF50) else MaterialTheme.colorScheme.error, style = MaterialTheme.typography.labelSmall)
                        Spacer(Modifier.height(8.dp))
                    }
                    Text(stringResource(R.string.reset_password_desc))
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(resetId, { resetId = it }, label = { Text(stringResource(R.string.label_username)) }, singleLine = true, shape = RoundedCornerShape(12.dp))
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(resetUid, { resetUid = it }, label = { Text(stringResource(R.string.profile_uid)) }, singleLine = true, shape = RoundedCornerShape(12.dp))
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(resetNewPass, { resetNewPass = it }, label = { Text(stringResource(R.string.label_new_password)) }, visualTransformation = PasswordVisualTransformation(), singleLine = true, shape = RoundedCornerShape(12.dp))
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (resetId.isEmpty() || resetUid.isEmpty() || resetNewPass.length < 6) {
                            resetMsg = context.getString(R.string.reset_password_error)
                            return@Button
                        }
                        isResetting = true
                        val u = resetId.trim()
                        val safeId = u.hashCode().toString().replace("-", "n")
                        val fakeEmail = "$safeId@kiip.app"
                        val auth = FirebaseAuth.getInstance()
                        val db = Firebase.firestore

                        fun completeMigration(newUserUid: String) {
                            db.collection("user_stats").document(resetUid).get().addOnSuccessListener { stats ->
                                if (stats.exists()) {
                                    db.collection("user_stats").document(newUserUid).set(stats.data ?: emptyMap<String, Any>())
                                        .addOnSuccessListener {
                                            resetMsg = context.getString(R.string.reset_password_success)
                                            isResetting = false
                                        }
                                } else {
                                    resetMsg = context.getString(R.string.reset_password_no_stats)
                                    isResetting = false
                                }
                            }
                        }

                        auth.createUserWithEmailAndPassword(fakeEmail, resetNewPass)
                            .addOnSuccessListener { res ->
                                res.user?.let { newUser ->
                                    db.collection("users").document(newUser.uid).set(mapOf("studentId" to u))
                                    completeMigration(newUser.uid)
                                }
                            }
                            .addOnFailureListener {
                                auth.signInWithEmailAndPassword(fakeEmail, "123456").addOnSuccessListener { res ->
                                    res.user?.updatePassword(resetNewPass)?.addOnSuccessListener {
                                        completeMigration(res.user!!.uid)
                                    }
                                }.addOnFailureListener {
                                    resetMsg = "បរាជ័យ៖ ព័ត៌មានមិនត្រឹមត្រូវ ឬ UID មិនត្រូវគ្នា។"
                                    isResetting = false
                                }
                            }
                    },
                    enabled = !isResetting,
                    colors = ButtonDefaults.buttonColors(containerColor = goldColor, contentColor = Color.Black),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    if (isResetting) CircularProgressIndicator(Modifier.size(20.dp), color = Color.Black)
                    else Text("កំណត់ឡើងវិញ", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = { TextButton(onClick = { showForgotDialog = false }) { Text("បោះបង់") } }
        )
    }

    Box(Modifier
        .fillMaxSize()
        .background(darkSurface)) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(brush = Brush.radialGradient(listOf(goldColor.copy(0.15f), Color.Transparent), radius = 400.dp.toPx()), center = Offset(size.width, 0f), radius = 400.dp.toPx())
        }

        Column(
            Modifier
                .fillMaxSize()
                .padding(32.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(modifier = Modifier.size(110.dp), shape = CircleShape, color = goldColor.copy(0.1f), border = BorderStroke(2.dp, goldColor.copy(0.5f))) {
                Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.School, null, Modifier.size(60.dp), tint = goldColor) }
            }
            
            Spacer(Modifier.height(24.dp))
            
            Text(
                if (isRegisterMode) stringResource(R.string.action_register) else stringResource(R.string.login_welcome), 
                style = MaterialTheme.typography.headlineMedium, 
                fontWeight = FontWeight.Black,
                color = Color.White
            )
            Text(
                if (isRegisterMode) stringResource(R.string.login_register_subtitle) else stringResource(R.string.login_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
            
            Spacer(Modifier.height(40.dp))
            
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text(stringResource(R.string.label_username)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                leadingIcon = { Icon(Icons.Default.Person, null, tint = goldColor) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = goldColor, unfocusedBorderColor = Color.Gray.copy(0.5f), focusedLabelColor = goldColor, unfocusedLabelColor = Color.Gray)
            )
            
            Spacer(Modifier.height(16.dp))
            
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(stringResource(R.string.label_password)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                leadingIcon = { Icon(Icons.Default.Lock, null, tint = goldColor) },
                visualTransformation = if (passVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = { IconButton(onClick = { passVisible = !passVisible }) { Icon(if (passVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, null, tint = Color.Gray) } },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White, focusedBorderColor = goldColor, unfocusedBorderColor = Color.Gray.copy(0.5f), focusedLabelColor = goldColor, unfocusedLabelColor = Color.Gray)
            )

            if (!isRegisterMode) {
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    TextButton(onClick = { showForgotDialog = true }) {
                        Text(stringResource(R.string.label_forgot_password), style = MaterialTheme.typography.labelMedium, color = goldColor, fontWeight = FontWeight.Bold)
                    }
                }
            }
            
            Spacer(Modifier.height(24.dp))
            
            Button(
                onClick = { if (username.isNotBlank() && password.isNotBlank()) onLogin(username, password, isRegisterMode) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = goldColor, contentColor = Color.Black),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
            ) {
                Text(if (isRegisterMode) stringResource(R.string.action_register) else stringResource(R.string.action_login), fontWeight = FontWeight.Black, fontSize = 18.sp)
            }
            
            Spacer(Modifier.height(24.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(if (isRegisterMode) stringResource(R.string.login_already_have_account) else stringResource(R.string.login_no_account), color = Color.Gray)
                TextButton(onClick = { isRegisterMode = !isRegisterMode }) {
                    Text(if (isRegisterMode) stringResource(R.string.login_sign_in_back) else stringResource(R.string.action_create_new), color = goldColor, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            TextButton(onClick = { 
                onLang(when(lang) { "km" -> "en"; "en" -> "ko"; else -> "km" }) 
            }) {
                Text(
                    stringResource(R.string.action_switch_lang_text),
                    color = Color.White.copy(0.7f), 
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonListScreen(
    levelName: String,
    cachedLessons: List<Lesson>,
    listState: LazyListState,
    lang: String,
    onUpdateLessons: (List<Lesson>) -> Unit,
    onBack: () -> Unit,
    onLessonClick: (String, String, Int, String) -> Unit,
    onPdfClick: (String, String?, String?) -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    var lessons by remember { mutableStateOf(cachedLessons) }
    var isLoading by remember { mutableStateOf(lessons.isEmpty()) }
    var searchQuery by remember { mutableStateOf("") }
    
    val filteredLessons = remember(lessons, searchQuery) {
        if (searchQuery.isBlank()) lessons
        else lessons.filter { it.title.contains(searchQuery, ignoreCase = true) }
    }

    val pullToRefreshState = rememberPullToRefreshState()
    var isRefreshing by remember { mutableStateOf(false) }

    // ត្រួតពិនិត្យមើលថាតើមាន PDF សម្រាប់ Level នេះក្នុង Assets ដែរឬទេ
    val levelNumber = levelName.filter { it.isDigit() }.ifEmpty { "1" }
    val studyBookFileName = "KIIP_level${levelNumber}_Study_book.pdf"
    var hasStudyBook by remember { mutableStateOf(false) }

    fun refresh() {
        isRefreshing = true
        FirebaseHelper.fetchLessons(context, levelName) { 
            lessons = it
            onUpdateLessons(it)
            isLoading = false
            isRefreshing = false
        }
    }

    LaunchedEffect(levelName) {
        try {
            val assetsList = context.assets.list("") ?: emptyArray()
            hasStudyBook = assetsList.contains(studyBookFileName)
        } catch (e: Exception) { hasStudyBook = false }
        
        if (lessons.isEmpty()) refresh()
    }

    Scaffold(
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = if (isLandscape) 4.dp else 8.dp
            ) {
                Column {
                    CenterAlignedTopAppBar(
                        title = { 
                            // Localized Level Name
                            val cleanLevel = levelName.filter { it.isDigit() }.ifEmpty { "1" }
                            val levelResId = when(cleanLevel) {
                                "1" -> R.string.level_1
                                "2" -> R.string.level_2
                                "3" -> R.string.level_3
                                "4" -> R.string.level_4
                                "5" -> R.string.level_5
                                else -> null
                            }
                            val displayLevelTitle = if (levelResId != null) stringResource(levelResId) else levelName

                            Text(
                                displayLevelTitle.ifEmpty { stringResource(R.string.stats_lessons) }, 
                                fontWeight = FontWeight.Black,
                                style = if (isLandscape) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge
                            ) 
                        },
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = if (isLandscape) 12.dp else 16.dp, vertical = if (isLandscape) 4.dp else 12.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text(stringResource(R.string.search_lessons_placeholder)) },
                            leadingIcon = { Icon(Icons.Default.Search, null, tint = MaterialTheme.colorScheme.primary) },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Default.Close, null)
                                    }
                                }
                            },
                            shape = RoundedCornerShape(if (isLandscape) 12.dp else 16.dp),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        },
        bottomBar = {
            // បង្ហាញកាតនៅខាងក្រោមតែពេលមាន PDF ក្នុង Assets ប៉ុណ្ណោះ
            AnimatedVisibility(
                visible = hasStudyBook,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(if (isLandscape) 8.dp else 16.dp)
                        .clickable { onPdfClick("សៀវភៅសិក្សា $levelName", studyBookFileName, null) }
                        .graphicsLayer {
                            shadowElevation = 8.dp.toPx()
                            shape = RoundedCornerShape(20.dp)
                            clip = true
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
                ) {
                    Box(Modifier.fillMaxWidth()) {
                        // Background pattern for the premium card
                        Canvas(Modifier
                            .fillMaxWidth()
                            .height(if (isLandscape) 50.dp else 80.dp)) {
                            drawCircle(
                                color = Color.White.copy(alpha = 0.1f),
                                radius = 100.dp.toPx(),
                                center = Offset(size.width * 0.9f, size.height * 0.5f)
                            )
                        }
                        
                        Row(
                            modifier = Modifier.padding(if (isLandscape) 10.dp else 20.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = Color.White.copy(alpha = 0.2f),
                                shape = CircleShape,
                                modifier = Modifier.size(if (isLandscape) 36.dp else 50.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        Icons.Default.PictureAsPdf, 
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.size(if (isLandscape) 20.dp else 28.dp)
                                    )
                                }
                            }
                            
                            Spacer(Modifier.width(if (isLandscape) 12.dp else 20.dp))
                            
                            Column(Modifier.weight(1f)) {
                                Text(
                                    stringResource(R.string.premium_study_book),
                                    style = if (isLandscape) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    stringResource(R.string.read_lesson_in_book, levelName),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            }
                            
                            Icon(
                                Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
            }
        }
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = { refresh() },
            state = pullToRefreshState,
            modifier = Modifier.padding(padding)
        ) {
            if (isLoading && !isRefreshing) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(strokeWidth = 3.dp)
                }
            } else if (filteredLessons.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.SearchOff, null, modifier = Modifier.size(64.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(0.3f))
                        Spacer(Modifier.height(16.dp))
                        Text(stringResource(R.string.no_lessons_found), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            } else {
                if (isLandscape) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(filteredLessons.size) { index ->
                            val lesson = filteredLessons[index]
                            LessonCard(lesson, lang) { onLessonClick(lesson.url, lesson.response, lesson.id, lesson.docPath) }
                        }
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        filteredLessons.forEachIndexed { index, lesson ->
                            item {
                                LessonCard(lesson, lang) { onLessonClick(lesson.url, lesson.response, lesson.id, lesson.docPath) }
                            }
                            
                            // បញ្ចូល Native Ad ក្នុងបញ្ជីមេរៀន រៀងរាល់ ៥ មេរៀន
                            val adConfig = HomeCacheStore.adConfig
                            if (adConfig.isEnabled && adConfig.nativeMenuId.isNotEmpty() && (index + 1) % 5 == 0) {
                                item {
                                    NativeAdArea(adConfig.nativeMenuProvider, adConfig.nativeMenuId)
                                }
                            }
                        }
                        item { Spacer(Modifier.height(80.dp)) }
                    }
                }
            }
        }
    }
}





@Composable
fun LessonCard(lesson: Lesson, lang: String, onClick: () -> Unit) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val colors = MaterialTheme.colorScheme
    val isDark = colors.surface.luminance() < 0.5f
    
    // Dynamic Title Translation
    val displayTitle = remember(lesson.title, lang) {
        var t = lesson.title
        if (lang != "km") {
            if (lang == "ko") {
                t = t.replace("ប្រលង", "시험")
                     .replace("កម្រិត", "단계")
                     .replace("មេរៀនទី", "제")
                     .replace("មេរៀន", "레슨")
            } else {
                t = t.replace("ប្រលង", "Exam")
                     .replace("កម្រិត", "Level")
                     .replace("មេរៀនទី", "Lesson")
                     .replace("មេរៀន", "Lesson")
            }
        }
        t
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .graphicsLayer {
                shadowElevation = if (isLandscape) 6.dp.toPx() else 15.dp.toPx()
                shape = RoundedCornerShape(if (isLandscape) 16.dp else 24.dp)
                clip = true
            },
        shape = RoundedCornerShape(if (isLandscape) 16.dp else 24.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDark) Color(0xFF1E293B).copy(alpha = 0.8f) else Color.White
        ),
        border = BorderStroke(1.dp, colors.primary.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier
                .padding(if (isLandscape) 12.dp else 20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Stylized Circle ID Badge with Glow
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(if (isLandscape) 42.dp else 54.dp)
                    .background(colors.primary.copy(alpha = 0.12f), CircleShape)
                    .border(2.dp, colors.primary.copy(alpha = 0.4f), CircleShape)
            ) {
                Text(
                    lesson.id.toString(),
                    style = if (isLandscape) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Black,
                    color = colors.primary,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )
            }
            
            Spacer(Modifier.width(if (isLandscape) 12.dp else 24.dp))
            
            Column(Modifier.weight(1f)) {
                Text(
                    displayTitle,
                    style = if (isLandscape) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Black,
                    color = colors.onSurface,
                    lineHeight = if (isLandscape) 18.sp else 24.sp,
                    maxLines = 2,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                // Minimalist Status Badge
                Surface(
                    color = if (lesson.isDownloaded) Color(0xFF4CAF50).copy(0.12f) else colors.primary.copy(0.1f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = if (isLandscape) 8.dp else 10.dp, vertical = if (isLandscape) 2.dp else 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier
                            .size(6.dp)
                            .background(
                                if (lesson.isDownloaded) Color(0xFF4CAF50) else colors.primary.copy(
                                    0.6f
                                ), CircleShape
                            ))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (lesson.isDownloaded) stringResource(R.string.status_offline) else stringResource(R.string.status_online),
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = if (lesson.isDownloaded) Color(0xFF4CAF50) else colors.onSurfaceVariant.copy(0.8f),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            
            Icon(
                Icons.Default.ChevronRight,
                null,
                tint = colors.primary.copy(alpha = 0.5f),
                modifier = Modifier.size(if (isLandscape) 18.dp else 24.dp)
            )
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun QuizScreen(
    initialUrl: String, 
    initialHtml: String? = null,
    levelName: String, 
    docPath: String, 
    aiModel: AiModelType,
    onModelChange: (AiModelType) -> Unit,
    aiSystem: AiSystemType,
    isStatsEnabled: Boolean, 
    onStatsToggle: (Boolean) -> Unit, 
    isDarkMode: Boolean, 
    onDarkModeToggle: (Boolean) -> Unit, 
    isGoogleTtsEnabled: Boolean,
    isNativeTtsEnabled: Boolean,
    wvTextZoom: Int = 100,
    wvDesktop: Boolean = false,
    wvHW: Boolean = true,
    onBack: () -> Unit, 
    onHome: () -> Unit, 
    onOptionClick: (String) -> Unit,
    onPdfClick: (String, String?, String?) -> Unit
) {
    var currentUrl by rememberSaveable { mutableStateOf(initialUrl) }
    var currentHtml by rememberSaveable { mutableStateOf(initialHtml) }
    var isFullScreen by remember { mutableStateOf(false) }

    BackHandler(enabled = isFullScreen) { isFullScreen = false }

    // បន្ថែមការ Update State នៅពេលប្តូរមេរៀន (Fix: WebView not updating on lesson change)
    LaunchedEffect(initialUrl, initialHtml) {
        currentUrl = initialUrl
        currentHtml = initialHtml
    }

    var userSavedQuizzes by remember { mutableStateOf(emptyList<RelatedQuiz>()) }
    var relatedQuizzes by remember { mutableStateOf(emptyList<RelatedQuiz>()) }
    var showMenu by remember { mutableStateOf(false) }
    var aiPromptToGenerate by remember { mutableStateOf<String?>(null) }
    var quizToDelete by remember { mutableStateOf<RelatedQuiz?>(null) }
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val user = FirebaseAuth.getInstance().currentUser

    // ត្រួតពិនិត្យមើលថាតើមាន PDF សម្រាប់ Level នេះក្នុង Assets ដែរឬទេ
    val levelNumber = levelName.filter { it.isDigit() }.ifEmpty { "1" }
    val studyBookFileName = "KIIP_level${levelNumber}_Study_book.pdf"
    var hasStudyBook by remember { mutableStateOf(false) }

    fun refreshQuizzes() {
        FirebaseHelper.fetchRelatedQuizzes(docPath) { relatedQuizzes = it }
        user?.uid?.let { uid ->
            FirebaseHelper.fetchUserLessonQuizzes(uid, docPath) { userSavedQuizzes = it }
        }
    }

    Log.e("QuizScreen", "Google TTS: $isGoogleTtsEnabled, Native TTS: $isNativeTtsEnabled, URL: $initialUrl")
    
    LaunchedEffect(levelName) {
        try {
            val assetsList = context.assets.list("") ?: emptyArray()
            hasStudyBook = assetsList.contains(studyBookFileName)
        } catch (e: Exception) { hasStudyBook = false }
    }
    // បង្កើត TTS Bridge តែម្ដងគត់ និងប្រើ SideEffect ដើម្បីអាប់ដេត Settings
    val ttsBridge = remember { TtsBridge(context) }
    LaunchedEffect(isGoogleTtsEnabled, isNativeTtsEnabled) {
        ttsBridge.isGoogleEnabled = isGoogleTtsEnabled
        ttsBridge.isNativeEnabled = isNativeTtsEnabled
    }
    val quizBridge = remember {
        QuizResultBridge(context) { score, total, lesson ->
            Toast.makeText(context, "មេរៀន: $lesson\nទទួលបានពិន្ទុ: $score/$total", Toast.LENGTH_LONG).show()
        }
    }
    DisposableEffect(ttsBridge) { onDispose { ttsBridge.destroy() } }

    LaunchedEffect(docPath, aiPromptToGenerate) {
        if (aiPromptToGenerate == null) refreshQuizzes()
    }

    if (aiPromptToGenerate != null) {
        val currentPromptText = aiPromptToGenerate ?: ""
        AiGeneratorUI(
            prompt = currentPromptText,
            model = aiModel,
            level = levelName,
            docPath = docPath,
            isGoogleTtsEnabled = isGoogleTtsEnabled,
            isNativeTtsEnabled = isNativeTtsEnabled,
            currentLanguage = context.getSharedPreferences("app_config_prefs", Context.MODE_PRIVATE).getString("lang", "km") ?: "km",
            wvTextZoom = wvTextZoom,
            wvDesktop = wvDesktop,
            wvHW = wvHW,
            onModelChange = onModelChange,
            onBack = { aiPromptToGenerate = null }
        )
    } else {
        Scaffold(
            topBar = {
                if (!isFullScreen) {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                Text("វិញ្ញាសា", fontWeight = FontWeight.Black, style = MaterialTheme.typography.titleMedium)
                                Spacer(Modifier.width(12.dp))
                                // បញ្ជីវិញ្ញាសាដែល Save (អូសបន្តិចឃើញ)
                                LazyRow(
                                    modifier = Modifier.weight(1f),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    contentPadding = PaddingValues(end = 12.dp)
                                ) {
                                    // ប៊ូតុងវិញ្ញាសាដើម (Original)
                                    item {
                                        val isSelected = currentHtml == null && currentUrl == initialUrl
                                        Surface(
                                            modifier = Modifier.clickable { currentUrl = initialUrl; currentHtml = null },
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) MaterialTheme.colorScheme.primary.copy(0.15f) else MaterialTheme.colorScheme.surfaceVariant.copy(0.3f),
                                            border = BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent)
                                        ) {
                                            Row(Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.AutoMirrored.Filled.MenuBook, null, modifier = Modifier.size(14.dp), tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
                                                Spacer(Modifier.width(6.dp))
                                                Text("មេរៀន", fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium)
                                            }
                                        }
                                    }
                                    // បញ្ជីវិញ្ញាសាដែលបាន Pin (Admin Pin)
                                    items(relatedQuizzes.filter { it.response != null || it.url.isNotBlank() }) { quiz ->
                                        val isSelected = if (quiz.response != null) currentHtml == quiz.response else currentUrl == quiz.url
                                        Surface(
                                            modifier = Modifier
                                                .combinedClickable(
                                                    onClick = { 
                                                        if (quiz.response != null) {
                                                            currentHtml = quiz.response
                                                            currentUrl = ""
                                                        } else {
                                                            currentUrl = quiz.url
                                                            currentHtml = null
                                                        }
                                                    },
                                                    onLongClick = { 
                                                        if (UserStore.isAdmin && quiz.id != null) {
                                                            quizToDelete = quiz
                                                        }
                                                    }
                                                ),
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) MaterialTheme.colorScheme.primary.copy(0.15f) else MaterialTheme.colorScheme.surfaceVariant.copy(0.3f),
                                            border = BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent)
                                        ) {
                                            Row(Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.Default.PushPin, null, modifier = Modifier.size(14.dp), tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
                                                Spacer(Modifier.width(6.dp))
                                                Text(quiz.title, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium)
                                            }
                                        }
                                    }
                                    // បញ្ជីវិញ្ញាសាដែលបាន Save ពី AI
                                    items(userSavedQuizzes) { quiz ->
                                        val isSelected = currentHtml == quiz.response
                                        Surface(
                                            modifier = Modifier
                                                .combinedClickable(
                                                    onClick = { 
                                                        currentHtml = quiz.response
                                                        currentUrl = "" 
                                                    },
                                                    onLongClick = { quizToDelete = quiz }
                                                ),
                                            shape = RoundedCornerShape(12.dp),
                                            color = if (isSelected) MaterialTheme.colorScheme.primary.copy(0.15f) else MaterialTheme.colorScheme.surfaceVariant.copy(0.3f),
                                            border = BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent)
                                        ) {
                                            Row(Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.Default.AutoAwesome, null, modifier = Modifier.size(14.dp), tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
                                                Spacer(Modifier.width(6.dp))
                                                Text(quiz.title, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium)
                                            }
                                        }
                                    }
                                }
                            }
                        },
                        navigationIcon = {
                            IconButton(onClick = onBack) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                            }
                        },
                        actions = {
                            IconButton(onClick = { isFullScreen = true }) {
                                Icon(Icons.Default.OpenInFull, "Full Screen Mode", tint = MaterialTheme.colorScheme.primary)
                            }
                            Box {
                                IconButton(onClick = { showMenu = true }) {
                                    BadgedBox(badge = { if (relatedQuizzes.isNotEmpty()) Badge { Text(relatedQuizzes.size.toString()) } }) {
                                        Icon(Icons.Default.MoreVert, "More Options", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                                DropdownMenu(
                                    expanded = showMenu,
                                    onDismissRequest = { showMenu = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("ពេញអេក្រង់ (Full Screen)", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold) },
                                        onClick = {
                                            isFullScreen = true
                                            showMenu = false
                                        },
                                        leadingIcon = { Icon(Icons.Default.OpenInFull, null, tint = MaterialTheme.colorScheme.primary) }
                                    )
                                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                                    DropdownMenuItem(
                                        text = { Text("AI Generator Pro", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Black) },
                                        onClick = {
                                            aiPromptToGenerate = "បង្កើតវិញ្ញាសាសម្រាប់ $levelName មេរៀននេះ"
                                            showMenu = false
                                        },
                                        leadingIcon = { Icon(Icons.Default.AutoAwesome, null, tint = MaterialTheme.colorScheme.primary) }
                                    )
                                    
                                    if (relatedQuizzes.isNotEmpty()) {
                                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                                        Text(
                                            "វិញ្ញាសាបន្ថែម (ENGINE)",
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        relatedQuizzes.forEach { quiz ->
                                            if (quiz.response == null) {
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = quiz.title,
                                                            color = if (quiz.aiPrompt != null) MaterialTheme.colorScheme.primary else Color.Unspecified,
                                                            fontWeight = if (quiz.aiPrompt != null) FontWeight.Bold else FontWeight.Normal
                                                        )
                                                    },
                                                    onClick = {
                                                        if (quiz.aiPrompt != null) {
                                                            aiPromptToGenerate = quiz.aiPrompt
                                                        } else {
                                                            currentUrl = quiz.url
                                                            currentHtml = null
                                                        }
                                                        showMenu = false
                                                    },
                                                    leadingIcon = {
                                                        Icon(
                                                            if (quiz.aiPrompt != null) Icons.Default.AutoAwesome else Icons.Default.Quiz,
                                                            null,
                                                            tint = if (quiz.aiPrompt != null) MaterialTheme.colorScheme.primary else Color.Unspecified
                                                        )
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Transparent
                        )
                    )
                }
            }
        ) { padding ->
            // Dialog បញ្ជាក់ការលុប (Unsave)
            quizToDelete?.let { quiz ->
                AlertDialog(
                    onDismissRequest = { quizToDelete = null },
                    title = { Text("ដកវិញ្ញាសាចេញ?") },
                    text = { Text("តើអ្នកពិតជាចង់លុបវិញ្ញាសា \"${quiz.title}\" នេះចេញពីមេរៀនមែនទេ?") },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                val isPinned = relatedQuizzes.any { it.id == quiz.id }
                                if (isPinned && UserStore.isAdmin) {
                                    FirebaseHelper.deletePinnedQuiz(docPath, quiz.id!!) { success ->
                                        if (success) {
                                            if (currentHtml == quiz.response) {
                                                currentHtml = null
                                                currentUrl = initialUrl
                                            }
                                            refreshQuizzes()
                                        }
                                        quizToDelete = null
                                    }
                                } else {
                                    user?.uid?.let { uid ->
                                        quiz.id?.let { quizId ->
                                            FirebaseHelper.deleteUserLessonQuiz(uid, quizId) { success ->
                                                if (success) {
                                                    if (currentHtml == quiz.response) {
                                                        currentHtml = null
                                                        currentUrl = initialUrl
                                                    }
                                                    refreshQuizzes()
                                                }
                                                quizToDelete = null
                                            }
                                        }
                                    }
                                }
                            }
                        ) { Text("លុបចេញ", color = MaterialTheme.colorScheme.error) }
                    },
                    dismissButton = {
                        TextButton(onClick = { quizToDelete = null }) { Text("បោះបង់") }
                    }
                )
            }
            Box(Modifier
                .then(if (!isFullScreen) Modifier.padding(padding) else Modifier)
                .fillMaxSize()
                .background(if (isFullScreen) Color(0xFF0F172A) else Color.Transparent)) {
                AndroidView(
                    factory = { ctx ->
                        WebView(ctx).apply {
                            configureAppWebView(ttsBridge, quizBridge, wvTextZoom, wvDesktop, wvHW, AiQuizStore.isHtmlTtsEnabled, ttsBridge.speechRate)
                            loadUrl(currentUrl)
                        }
                    },
                    update = { webView ->
                        webView.evaluateJavascript("window.isAndroidTtsEnabled = ${AiQuizStore.isHtmlTtsEnabled};", null)
                        webView.evaluateJavascript("window.speechRate = ${ttsBridge.speechRate};", null)
                        webView.settings.mediaPlaybackRequiresUserGesture = false
                        val contentToLoad = currentHtml ?: currentUrl
                        if (webView.tag != contentToLoad) {
                            if (currentHtml != null) {
                                val cleanedHtml = currentHtml!!.cleanHtml()
                                // ប្រើ Base URL ពិតប្រាកដដើម្បីឱ្យ Origin-based security ដើរបានត្រឹមត្រូវដូច Chrome
                                webView.loadDataWithBaseURL("https://app.kiip.premium/", cleanedHtml, "text/html", "UTF-8", null)
                            } else {
                                webView.loadUrl(currentUrl)
                            }
                            webView.tag = contentToLoad
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )

                if (!isFullScreen) {
                    // Floating Full Screen Button
                    FloatingActionButton(
                        onClick = { isFullScreen = true },
                        containerColor = Color.Black.copy(0.6f),
                        contentColor = Color.White,
                        shape = CircleShape,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(16.dp)
                    ) {
                        Icon(Icons.Default.OpenInFull, contentDescription = "Full Screen Mode")
                    }
                } else {
                    // Floating Exit Full Screen Button
                    IconButton(
                        onClick = { isFullScreen = false },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                            .background(Color.Black.copy(0.6f), CircleShape)
                    ) {
                        Icon(Icons.Default.Close, "Exit Full Screen", tint = Color.White)
                    }
                }
            }
        }
    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiGeneratorUI(
    prompt: String, 
    model: AiModelType, 
    level: String, 
    docPath: String = "", 
    isGoogleTtsEnabled: Boolean, 
    isNativeTtsEnabled: Boolean, 
    currentLanguage: String = "km", 
    wvTextZoom: Int = 100,
    wvDesktop: Boolean = false,
    wvHW: Boolean = true,
    onModelChange: (AiModelType) -> Unit, 
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    var currentPrompt by remember { mutableStateOf(prompt) }
    var selectedTab by remember { mutableIntStateOf(1) }
    var isFullScreen by remember { mutableStateOf(false) }
    
    // បង្កើត TTS Bridge តែម្ដងគត់
    val ttsBridge = remember { TtsBridge(context) }
    LaunchedEffect(isGoogleTtsEnabled, isNativeTtsEnabled) {
        ttsBridge.isGoogleEnabled = isGoogleTtsEnabled
        ttsBridge.isNativeEnabled = isNativeTtsEnabled
    }
    val quizBridge = remember {
        QuizResultBridge(context) { score, total, lesson ->
            Toast.makeText(context, "AI Generator - $lesson\nពិន្ទុ: $score/$total", Toast.LENGTH_LONG).show()
        }
    }
    DisposableEffect(ttsBridge) { onDispose { ttsBridge.destroy() } }
    
    // ប្រើ State ដើម្បីទប់ស្កាត់ការ Reload WebView នាំឱ្យបាត់សំឡេង
    var lastHtmlContent by remember { mutableStateOf("") }
    LaunchedEffect(AiQuizStore.isGenerating, AiQuizStore.currentResponse) {
        if (AiQuizStore.isAutoContinueEnabled && 
            !AiQuizStore.isGenerating && 
            AiQuizStore.currentResponse.isNotEmpty() && 
            !AiQuizStore.currentResponse.contains("</html>", ignoreCase = true)) {
            delay(1000) // សម្រាកបន្តិចមុននឹងបន្តស្វ័យប្រវត្តិ
            AiQuizStore.continueGeneration(context, model, AiQuizStore.selectedSystem)
        }
    }
    
    val mainGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF1E1E2E), Color(0xFF2D2D5E), Color(0xFF0F172A))
    )

    BackHandler(enabled = isFullScreen) { isFullScreen = false }

    Box(Modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { 
                        Column {
                            Text("Engine Generator Pro", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = Color.White)
                            Text("Model: ${model.displayName} • Level $level", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(0.6f))
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White) }
                    },
                    actions = {
                        var isSaving by remember { mutableStateOf(false) }
                        var menu by remember { mutableStateOf(false) }
                        val clipboardManager = LocalClipboardManager.current
                        
                        IconButton(onClick = { menu = true }) {
                            Icon(Icons.Default.Tune, "Settings", tint = Color.White)
                        }
                        DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                            Text("AI Engine Settings", Modifier.padding(12.dp), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            AiModelType.entries.filter { 
                                HomeCacheStore.allowedModels.isEmpty() || HomeCacheStore.allowedModels.contains(it.name) 
                            }.forEach {
                                DropdownMenuItem(
                                    text = { Text(it.displayName) },
                                    onClick = { onModelChange(it); menu = false },
                                    leadingIcon = { Icon(Icons.Default.AutoAwesome, null, modifier = Modifier.size(18.dp)) }
                                )
                            }
                            HorizontalDivider()
                            AiSystemType.entries.filter {
                                HomeCacheStore.allowedSystems.isEmpty() || HomeCacheStore.allowedSystems.contains(it.name)
                            }.forEach {
                                DropdownMenuItem(
                                    text = { Text(it.displayName) },
                                    onClick = { AiQuizStore.selectedSystem = it; menu = false },
                                    leadingIcon = { Icon(Icons.Default.Hub, null, modifier = Modifier.size(18.dp)) }
                                )
                            }
                            HorizontalDivider()
                            DropdownMenuItem(
                                text = { Text("Auto-Continue Code") },
                                onClick = { AiQuizStore.isAutoContinueEnabled = !AiQuizStore.isAutoContinueEnabled },
                                leadingIcon = { 
                                    Icon(
                                        if (AiQuizStore.isAutoContinueEnabled) Icons.Default.AutoFixHigh else Icons.Default.AutoFixOff, 
                                        null, 
                                        tint = if (AiQuizStore.isAutoContinueEnabled) Color(0xFFFFC107) else Color.Gray
                                    ) 
                                },
                                trailingIcon = {
                                    Checkbox(
                                        checked = AiQuizStore.isAutoContinueEnabled,
                                        onCheckedChange = { AiQuizStore.isAutoContinueEnabled = it }
                                    )
                                }
                            )
                        }
                        
                        if (docPath.isNotEmpty()) {
                            // Admin Pin Button
                            if (UserStore.isAdmin) {
                                IconButton(
                                    onClick = { 
                                        if (AiQuizStore.currentResponse.isNotEmpty() && !isSaving) {
                                            isSaving = true
                                            val quiz = GeneratedQuiz(AiQuizStore.currentPrompt, AiQuizStore.currentResponse, AiQuizStore.currentModelName)
                                            FirebaseHelper.pinQuizToLesson(docPath, quiz) { success, _ ->
                                                isSaving = false
                                                if (success) {
                                                    Toast.makeText(context, "បានបញ្ជូនទៅកាន់មេរៀនជាសាធារណៈរួចរាល់!", Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }
                                    },
                                    enabled = !AiQuizStore.isGenerating
                                ) {
                                    if (isSaving) CircularProgressIndicator(Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                                    else Icon(Icons.Default.PushPin, "Pin to Lesson", tint = Color(0xFFFFC107))
                                }
                            }

                            IconButton(
                                onClick = { 
                                    if (AiQuizStore.currentResponse.isNotEmpty() && !isSaving) {
                                        isSaving = true
                                        val quiz = GeneratedQuiz(AiQuizStore.currentPrompt, AiQuizStore.currentResponse, AiQuizStore.currentModelName)
                                        FirebaseHelper.saveQuizToLesson(docPath, quiz) { _, _ ->
                                            isSaving = false
                                        }
                                    }
                                },
                                enabled = !AiQuizStore.isGenerating
                            ) {
                                if (isSaving) CircularProgressIndicator(Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                                else Icon(Icons.Default.LibraryAdd, "Save to Lesson", tint = Color.White)
                            }
                        }
                        
                        IconButton(
                            onClick = { 
                                if (AiQuizStore.currentResponse.isNotEmpty() && !isSaving) {
                                    isSaving = true
                                    val existingQuiz = AiQuizStore.history.find { it.response == AiQuizStore.currentResponse }
                                    val quiz = existingQuiz ?: GeneratedQuiz(AiQuizStore.currentPrompt, AiQuizStore.currentResponse, AiQuizStore.currentModelName)
                                    FirebaseHelper.uploadQuizToCloud(quiz) { success, err ->
                                        isSaving = false
                                        if (success) {
                                            android.widget.Toast.makeText(context, "រក្សាទុកបានជោគជ័យ!", android.widget.Toast.LENGTH_SHORT).show()
                                        } else {
                                            android.widget.Toast.makeText(context, "បរាជ័យ៖ $err", android.widget.Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                }
                            },
                            enabled = !AiQuizStore.isGenerating // បិទមិនឱ្យចុច Save ពេលកំពុងបង្កើត
                        ) { 
                            if (isSaving) CircularProgressIndicator(Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp)
                            else Icon(
                                Icons.Default.CloudUpload, 
                                "Save to Cloud", 
                                tint = if (AiQuizStore.isGenerating) Color.White.copy(0.3f) else Color.White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            },
            containerColor = Color.Transparent
        ) { padding ->
            Box(Modifier
                .fillMaxSize()
                .background(mainGradient)
                .padding(padding)) {
                Column(Modifier.fillMaxSize()) {
                    // Prompt Input Area with Glassmorphism
                    Card(
                        Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                            .height(200.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(0.08f)),
                        border = BorderStroke(1.dp, Color.White.copy(0.1f))
                    ) {
                        Box(Modifier.fillMaxSize()) {
                            TextField(
                                value = currentPrompt,
                                onValueChange = { currentPrompt = it },
                                modifier = Modifier.fillMaxSize(),
                                placeholder = { Text("រៀបរាប់ពីវិញ្ញាសាដែលអ្នកចង់បង្កើត...", color = Color.White.copy(0.4f)) },
                                textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.White),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    cursorColor = Color(0xFFFFC107),
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent
                                )
                            )
                            
                            // Bottom Actions for Input
                            Row(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (currentPrompt.isNotEmpty()) {
                                    IconButton(
                                        onClick = { currentPrompt = "" },
                                        modifier = Modifier
                                            .size(32.dp)
                                            .background(Color.White.copy(0.1f), CircleShape)
                                    ) { Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.size(16.dp)) }
                                }
                                IconButton(
                                    onClick = { currentPrompt = "បង្កើតវិញ្ញាសាពហុជ្រើសរើស ចំនួន ១០ សំណួរ អំពីមេរៀនទី១ ជាមួយសំឡេងអាន" },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(Color(0xFFFFC107).copy(0.2f), CircleShape)
                                ) { Icon(Icons.Default.AutoFixHigh, null, tint = Color(0xFFFFC107), modifier = Modifier.size(16.dp)) }
                            }
                        }
                    }

                    // Quick Template Chips
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item { 
                            val text = when(currentLanguage) { "ko" -> "10문제 퀴즈"; "en" -> "10-Question Quiz"; else -> "វិញ្ញាសា ១០ សំណួរ" }
                            QuickPromptChip(text) { currentPrompt = when(currentLanguage) { "ko" -> "이 레슨을 바탕으로 10개의 다중 선택 퀴즈를 만드세요."; "en" -> "Create 10 multiple-choice questions based on this lesson."; else -> "បង្កើតវិញ្ញាសាពហុជ្រើសរើស ចំនួន ១០ សំណួរ ចេញពីមេរៀននេះ" } } 
                        }
                        item { 
                            val text = when(currentLanguage) { "ko" -> "레슨 요약"; "en" -> "Lesson Summary"; else -> "សង្ខេបមេរៀន" }
                            QuickPromptChip(text) { currentPrompt = when(currentLanguage) { "ko" -> "이 레슨의 핵심 내용을 그림과 함께 요약하세요."; "en" -> "Summarize the key points of this lesson with visuals."; else -> "សង្ខេបខ្លឹមសារសំខាន់ៗនៃមេរៀននេះជាចំណុចៗ និងមានរូបភាព" } } 
                        }
                        item { 
                            val text = when(currentLanguage) { "ko" -> "핵심 어휘"; "en" -> "Key Vocabulary"; else -> "វាក្យសព្ទសំខាន់ៗ" }
                            QuickPromptChip(text) { currentPrompt = when(currentLanguage) { "ko" -> "이 레슨의 중요한 한국어-크메르어 어휘와 사용법을 나열하세요."; "en" -> "List important Korean-English vocabulary and usage from this lesson."; else -> "ស្រង់វាក្យសព្ទកូរ៉េ-ខ្មែរ សំខាន់ៗក្នុងមេរៀននេះ និងរបៀបប្រើ" } } 
                        }
                    }
                    
                    Spacer(Modifier.height(16.dp))

                    Button(
                        onClick = { AiQuizStore.generateQuiz(context, currentPrompt, model, level, AiQuizStore.selectedSystem) },
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .fillMaxWidth()
                            .height(60.dp),
                        shape = RoundedCornerShape(30.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                        enabled = !AiQuizStore.isGenerating && currentPrompt.isNotEmpty()
                    ) {
                        Icon(Icons.Default.Bolt, null, tint = Color.Black)
                        Spacer(Modifier.width(8.dp))
                        Text("ដំណើរការបង្កើតវិញ្ញាសា", color = Color.Black, fontWeight = FontWeight.Black, fontSize = 18.sp)
                    }
                    
                    Spacer(Modifier.height(24.dp))
                    
                    // Results Navigation
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = Color.Transparent,
                        contentColor = Color.White,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                                color = Color(0xFFFFC107),
                                height = 3.dp
                            )
                        },
                        divider = {}
                    ) {
                        Tab(selectedTab == 0, { selectedTab = 0 }, text = { Text("Code", fontWeight = FontWeight.Bold) })
                        Tab(selectedTab == 1, { selectedTab = 1 }, text = { Text("Preview", fontWeight = FontWeight.Bold) })
                        Tab(selectedTab == 2, { selectedTab = 2 }, text = { Text("Library", fontWeight = FontWeight.Bold) })
                    }
                    
                    Box(Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(Color(0xFF0F172A))) {
                        when (selectedTab) {
                            0 -> SelectionContainer {
                                Column(Modifier.fillMaxSize()) {
                                    Text(
                                        AiQuizStore.currentResponse.cleanMarkdown(),
                                        modifier = Modifier
                                            .weight(1f)
                                            .verticalScroll(rememberScrollState())
                                            .padding(16.dp),
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace),
                                        color = Color.LightGray.copy(0.8f)
                                    )
                                    if (AiQuizStore.currentResponse.isNotEmpty() && !AiQuizStore.currentResponse.contains("</html>") && !AiQuizStore.isGenerating) {
                                        Button(
                                            onClick = { AiQuizStore.continueGeneration(context, model, AiQuizStore.selectedSystem) },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(8.dp),
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                                        ) {
                                            Icon(Icons.Default.PlayArrow, null)
                                            Spacer(Modifier.width(8.dp))
                                            Text("Continue Code (បន្តកូដដែលដាច់)")
                                        }
                                    }
                                }
                            }
                            1 -> {
                                if (AiQuizStore.currentResponse.isNotEmpty()) {
                                    Box(
                                        modifier = if (isFullScreen) {
                                            Modifier
                                                .fillMaxSize()
                                                .background(Color(0xFF0F172A))
                                                .zIndex(100f)
                                        } else {
                                            Modifier.fillMaxSize()
                                        }
                                    ) {
                                        AndroidView(
                                            factory = { ctx -> 
                                                WebView(ctx).apply { 
                                                    configureAppWebView(ttsBridge, quizBridge, wvTextZoom, wvDesktop, wvHW, AiQuizStore.isHtmlTtsEnabled, ttsBridge.speechRate)
                                                    setBackgroundColor(0)
                                                }
                                            },
                                            update = { webView -> 
                                                webView.evaluateJavascript("window.isAndroidTtsEnabled = ${AiQuizStore.isHtmlTtsEnabled};", null)
                                                webView.evaluateJavascript("window.speechRate = ${ttsBridge.speechRate};", null)
                                                
                                                val fileName = "quiz_${AiQuizStore.history.find { it.response == AiQuizStore.currentResponse }?.timestamp}.html"
                                                val file = File(context.filesDir, fileName)
                                                
                                                val rawHtml = if (file.exists()) file.readText() else AiQuizStore.currentResponse
                                                val cleanedHtml = rawHtml.cleanHtml()
                                                
                                                // ទប់ស្កាត់ការ Reload ឥតប្រយោជន៍ និងប្រើ Base URL ដើម្បីភាពរលូនបំផុត
                                                if (cleanedHtml.isNotEmpty() && cleanedHtml != lastHtmlContent) {
                                                    webView.loadDataWithBaseURL("https://app.kiip.premium/", cleanedHtml, "text/html", "UTF-8", null)
                                                    lastHtmlContent = cleanedHtml
                                                }
                                            },
                                            modifier = Modifier.fillMaxSize()
                                        )
                                        
                                        if (isFullScreen) {
                                            IconButton(
                                                onClick = { isFullScreen = false },
                                                modifier = Modifier
                                                    .align(Alignment.TopEnd)
                                                    .padding(16.dp)
                                                    .background(Color.Black.copy(0.6f), CircleShape)
                                            ) {
                                                Icon(Icons.Default.Close, "Exit Full Screen", tint = Color.White)
                                            }
                                        } else {
                                            Column(
                                                Modifier
                                                    .align(Alignment.BottomEnd)
                                                    .padding(16.dp),
                                                horizontalAlignment = Alignment.End
                                            ) {
                                                if (!AiQuizStore.currentResponse.contains("</html>") && !AiQuizStore.isGenerating) {
                                                    ExtendedFloatingActionButton(
                                                        onClick = { AiQuizStore.continueGeneration(context, model, AiQuizStore.selectedSystem) },
                                                        containerColor = Color(0xFF4CAF50),
                                                        contentColor = Color.White,
                                                        modifier = Modifier.padding(bottom = 8.dp),
                                                        icon = { Icon(Icons.Default.AutoFixHigh, null) },
                                                        text = { Text("Continue Generation") }
                                                    )
                                                }
                                                FloatingActionButton(
                                                    onClick = { isFullScreen = true },
                                                    containerColor = Color(0xFFFFC107),
                                                    contentColor = Color.Black
                                                ) { Icon(Icons.Default.OpenInFull, null) }
                                            }
                                        }
                                    }
                                } else {
                                    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                        Icon(Icons.Default.Quiz, null, Modifier.size(64.dp), tint = Color.White.copy(0.1f))
                                        Spacer(Modifier.height(16.dp))
                                        Text("មិនទាន់មានវិញ្ញាសាត្រូវបានបង្កើតនៅឡើយទេ", color = Color.White.copy(0.3f))
                                    }
                                }
                            }
                            2 -> {
                                var savedQuizzes by remember { mutableStateOf(emptyList<GeneratedQuiz>()) }
                                val user = FirebaseAuth.getInstance().currentUser
                                
                                LaunchedEffect(Unit) {
                                    user?.uid?.let { uid ->
                                        FirebaseHelper.fetchSavedQuizzes(uid) { savedQuizzes = it }
                                    }
                                }

                                LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    item { Text("វិញ្ញាសាក្នុងម៉ាស៊ីន (History)", color = Color.Gray, style = MaterialTheme.typography.labelMedium) }
                                    items(AiQuizStore.history) { item ->
                                        QuizLibraryCard(item, onSelect = { 
                                            AiQuizStore.currentResponse = item.response
                                            AiQuizStore.currentPrompt = item.prompt
                                            AiQuizStore.currentModelName = item.modelName
                                            selectedTab = 1
                                        }, onSave = {
                                            FirebaseHelper.uploadQuizToCloud(item) { success, _ ->
                                                if (success) {
                                                    user?.uid?.let { uid -> FirebaseHelper.fetchSavedQuizzes(uid) { savedQuizzes = it } }
                                                }
                                            }
                                        })
                                    }
                                    
                                    if (savedQuizzes.isNotEmpty()) {
                                        item { Spacer(Modifier.height(16.dp)) }
                                        item { Text("វិញ្ញាសាដែលបាន Save (Cloud)", color = Color(0xFFFFC107), style = MaterialTheme.typography.labelMedium) }
                                        items(savedQuizzes) { item ->
                                            QuizLibraryCard(item, isCloud = true, onSelect = { 
                                                AiQuizStore.currentResponse = item.response
                                                AiQuizStore.currentPrompt = item.prompt
                                                AiQuizStore.currentModelName = item.modelName
                                                selectedTab = 1
                                            })
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Pro Loading Overlay
        AnimatedVisibility(visible = AiQuizStore.isGenerating, enter = fadeIn(), exit = fadeOut()) {
            Box(Modifier
                .fillMaxSize()
                .background(Color.Black.copy(0.85f))
                .pointerInput(Unit) {}, contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
                    // Custom Animation (Hypothetical professional spinner)
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(modifier = Modifier.size(100.dp), color = Color(0xFFFFC107), strokeWidth = 8.dp)
                        Icon(Icons.Default.AutoAwesome, null, tint = Color(0xFFFFC107), modifier = Modifier.size(40.dp))
                    }
                    Spacer(Modifier.height(32.dp))
                    Text("AI Engine Content Generation", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black, color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text(AiQuizStore.currentStep, style = MaterialTheme.typography.bodyMedium, color = Color(0xFFFFC107), textAlign = TextAlign.Center)
                    Spacer(Modifier.height(24.dp))
                    LinearProgressIndicator(modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .clip(CircleShape), color = Color(0xFFFFC107), trackColor = Color.White.copy(0.1f))
                }
            }
        }
    }
}




@Composable
fun QuickPromptChip(text: String, onClick: () -> Unit) {
    SuggestionChip(
        onClick = onClick,
        label = { Text(text, color = Color.White, fontSize = 12.sp) },
        colors = SuggestionChipDefaults.suggestionChipColors(containerColor = Color.White.copy(0.1f)),
        border = BorderStroke(1.dp, Color.White.copy(0.2f)),
        shape = RoundedCornerShape(16.dp)
    )
}

@Composable
fun QuizLibraryCard(item: GeneratedQuiz, isCloud: Boolean = false, onSelect: () -> Unit, onSave: (() -> Unit)? = null) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(0.05f)),
        shape = RoundedCornerShape(16.dp),
        border = if (isCloud) BorderStroke(0.5.dp, Color(0xFFFFC107).copy(0.3f)) else null
    ) {
        ListItem(
            headlineContent = { Text(item.prompt.ifEmpty { "វិញ្ញាសាដែលបានរក្សាទុក" }, maxLines = 1, color = Color.White, fontWeight = FontWeight.Bold) },
            supportingContent = { 
                Text(
                    "${item.modelName} • ${DateFormat.getDateTimeInstance().format(Date(item.timestamp))}", 
                    color = Color.Gray,
                    style = MaterialTheme.typography.labelSmall
                ) 
            },
            trailingContent = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (!isCloud && onSave != null) {
                        IconButton(onClick = onSave) {
                            Icon(Icons.Default.CloudUpload, "Save to Cloud", tint = Color.White.copy(0.5f), modifier = Modifier.size(20.dp))
                        }
                    } else if (isCloud) {
                        Icon(Icons.Default.CloudDone, "Saved", tint = Color(0xFFFFC107), modifier = Modifier.size(20.dp))
                    }
                    Icon(Icons.Default.ChevronRight, null, tint = Color.Gray)
                }
            },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent)
        )
    }
}






@Composable
fun LessonHeaderArea(level: String) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("KIIP កម្រិត ${level.filter { it.isDigit() }} - មេរៀនទី", style = MaterialTheme.typography.titleMedium, color = Color(0xFFFFC107), fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(Modifier.size(32.dp, 20.dp), shape = RoundedCornerShape(2.dp), color = Color.White) {
                    Text("🇰🇭", textAlign = TextAlign.Center, fontSize = 14.sp)
                }
                Spacer(Modifier.width(8.dp))
                Text("1", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        
        Column(horizontalAlignment = Alignment.End) {
            Text("ពិន្ទុបច្ចុប្បន្ន", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Text("0 / 30", style = MaterialTheme.typography.titleLarge, color = Color(0xFFFFC107), fontWeight = FontWeight.Bold)
        }
        
        Spacer(Modifier.width(16.dp))
        
        // វង់រង្វង់នាឡិកា (Timer)
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFF1E293B), CircleShape)
                .border(2.dp, Color(0xFFFFC107), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("45m", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PdfViewerScreen(
    fileName: String,
    downloadUrl: String?,
    isAiEnabled: Boolean,
    assets: List<String>,
    model: AiModelType,
    system: AiSystemType,
    keyType: AiKeyType,
    smoothZoom: Boolean,
    currentLanguage: String,
    onM: (AiModelType) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    var pdfFile by remember { mutableStateOf<File?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var downloadProgress by remember { mutableStateOf(0f) }
    
    val prefs = remember { context.getSharedPreferences("pdf_viewer_prefs", Context.MODE_PRIVATE) }
    var isAutoTranslateEnabled by remember { mutableStateOf(prefs.getBoolean("auto_translate", false)) }
    var isAutoSaveEnabled by remember { mutableStateOf(prefs.getBoolean("auto_save", false)) }
    var isAutoPageEnabled by remember { mutableStateOf(prefs.getBoolean("auto_page", false)) }
    var showMenu by remember { mutableStateOf(false) }
    var isSearchMode by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    
    // មុខងារថ្មីៗសម្រាប់ Awesome Viewer
    var isVerticalMode by remember { mutableStateOf(prefs.getBoolean("vertical_mode", false)) }
    var isNightModePdf by remember { mutableStateOf(prefs.getBoolean("night_mode_pdf", false)) }

    LaunchedEffect(fileName) {
        try {
            val finalFileName = if (fileName.lowercase().endsWith(".pdf")) fileName else "$fileName.pdf"
            val cacheFile = File(context.cacheDir, finalFileName)
            
            if (cacheFile.exists() && cacheFile.length() > 0) {
                pdfFile = cacheFile
                isLoading = false
                return@LaunchedEffect
            }

            try {
                context.assets.open(finalFileName).use { input ->
                    cacheFile.outputStream().use { output -> input.copyTo(output) }
                }
                pdfFile = cacheFile
                isLoading = false
            } catch (e: Exception) {
                if (!downloadUrl.isNullOrBlank()) {
                    FirebaseHelper.downloadPdf(context, finalFileName, downloadUrl, { downloadProgress = it }) { file, err ->
                        pdfFile = file
                        isLoading = false
                    }
                } else {
                    isLoading = false
                }
            }
        } catch (e: Exception) {
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            if (isSearchMode) {
                TopAppBar(
                    title = {
                        TextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("ស្វែងរក...") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent
                            ),
                            singleLine = true
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { isSearchMode = false; searchQuery = "" }) {
                            Icon(Icons.Default.Close, null)
                        }
                    }
                )
            } else {
                CenterAlignedTopAppBar(
                    title = { Text(fileName, fontWeight = FontWeight.Bold, maxLines = 1) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                        }
                    },
                    actions = {
                                IconButton(onClick = { 
                                    isNightModePdf = !isNightModePdf
                                    prefs.edit().putBoolean("night_mode_pdf", isNightModePdf).apply()
                                }) {
                                    Icon(
                                        if (isNightModePdf) Icons.Default.LightMode else Icons.Default.Nightlight,
                                        contentDescription = "Night Mode",
                                        tint = if (isNightModePdf) Color(0xFFFFC107) else Color.Unspecified
                                    )
                                }
                                IconButton(onClick = { 
                                    isVerticalMode = !isVerticalMode
                                    prefs.edit().putBoolean("vertical_mode", isVerticalMode).apply()
                                }) {
                                    Icon(
                                        if (isVerticalMode) Icons.Default.ViewStream else Icons.Default.MenuBook,
                                        contentDescription = "View Mode"
                                    )
                                }
                                IconButton(onClick = { isSearchMode = true }) {
                                    Icon(Icons.Default.Search, "Search")
                                }
                        Box {
                            IconButton(onClick = { showMenu = true }) {
                                Icon(Icons.Default.Settings, "Settings")
                            }
                            DropdownMenu(
                                expanded = showMenu,
                                onDismissRequest = { showMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { 
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text("Auto Translate", Modifier.weight(1f))
                                            Switch(isAutoTranslateEnabled, { 
                                                isAutoTranslateEnabled = it
                                                prefs.edit().putBoolean("auto_translate", it).apply()
                                            })
                                        }
                                    },
                                    onClick = { }
                                )
                                DropdownMenuItem(
                                    text = { 
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text("Auto Save", Modifier.weight(1f))
                                            Switch(isAutoSaveEnabled, { 
                                                isAutoSaveEnabled = it
                                                prefs.edit().putBoolean("auto_save", it).apply()
                                            })
                                        }
                                    },
                                    onClick = { }
                                )
                                DropdownMenuItem(
                                    text = { 
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text("Auto Scroll", Modifier.weight(1f))
                                            Switch(isAutoPageEnabled, { 
                                                isAutoPageEnabled = it
                                                prefs.edit().putBoolean("auto_page", it).apply()
                                            })
                                        }
                                    },
                                    onClick = { }
                                )
                            }
                        }
                    }
                )
            }
        }
    ) { padding ->
        Box(Modifier
            .padding(padding)
            .fillMaxSize()) {
            if (isLoading) {
                Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    if (downloadProgress > 0) {
                        Spacer(Modifier.height(8.dp))
                        Text("${downloadProgress.toInt()}%")
                    }
                }
            } else if (pdfFile != null) {
                PdfRenderComponent(
                    pdfFile!!, 
                    model, 
                    system, 
                    keyType,
                    isAutoTranslateEnabled,
                    isAutoSaveEnabled,
                    isAutoPageEnabled,
                    pdfName = fileName,
                    isVerticalMode = isVerticalMode,
                    isNightModePdf = isNightModePdf,
                    smoothZoom = smoothZoom,
                    currentLanguage = currentLanguage
                )
            } else {
                Text("រកមិនឃើញឯកសារទេ", Modifier.align(Alignment.Center))
            }
        }
    }
}




@Composable
fun PdfRenderComponent(
    file: File, 
    model: AiModelType, 
    system: AiSystemType, 
    keyType: AiKeyType,
    autoTranslate: Boolean,
    autoSave: Boolean,
    autoPage: Boolean,
    pdfName: String,
    isVerticalMode: Boolean,
    isNightModePdf: Boolean,
    smoothZoom: Boolean,
    currentLanguage: String
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    val scope = rememberCoroutineScope()
    var currentPage by remember { mutableIntStateOf(0) }
    var pageCount by remember { mutableIntStateOf(0) }
    var pdfViewRef by remember { mutableStateOf<PDFView?>(null) }
    
    // Translation states
    var isTranslating by remember { mutableStateOf(false) }
    var translationProgress by remember { mutableFloatStateOf(0f) }
    var translatedBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var showTranslationOverlay by remember { mutableStateOf(false) }

    // Renderer for background translation
    val renderer = remember(file) {
        try {
            val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            PdfRenderer(pfd)
        } catch (e: Exception) {
            null
        }
    }
    
    DisposableEffect(renderer) {
        onDispose { renderer?.close() }
    }

    Box(Modifier
        .fillMaxSize()
        .background(if (isNightModePdf) Color.Black else Color(0xFFE0E0E0))) {
        key(isNightModePdf, isVerticalMode) {
            AndroidView(
                factory = { ctx ->
                    PDFView(ctx, null).apply {
                        fromFile(file)
                            .enableSwipe(true)
                            .swipeHorizontal(!isVerticalMode)
                            .enableDoubletap(false)
                            .defaultPage(currentPage)
                            .onPageChange { page, count ->
                                currentPage = page
                                pageCount = count
                            }
                            .enableAnnotationRendering(false)
                            .password(null)
                            .scrollHandle(DefaultScrollHandle(ctx))
                            .enableAntialiasing(true)
                            .spacing(12) 
                            .autoSpacing(true)
                            .pageSnap(true)
                            .pageFling(true)
                            .nightMode(isNightModePdf)
                            .pageFitPolicy(FitPolicy.WIDTH)
                            .load()
                        pdfViewRef = this
                    }
                },
                update = { },
                modifier = Modifier.fillMaxSize()
            )
        }

        // Floating Control for Translation
        FloatingActionButton(
            onClick = {
                if (!isTranslating) {
                    isTranslating = true
                    scope.launch(kotlinx.coroutines.Dispatchers.IO) {
                        try {
                            val page = renderer?.openPage(currentPage)
                            if (page != null) {
                                val b = Bitmap.createBitmap((page.width * 1.5f).toInt(), (page.height * 1.5f).toInt(), Bitmap.Config.ARGB_8888)
                                page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                page.close()
                                
                                // ប្រើភាសាដែលបានកំណត់ក្នុង App (currentLanguage) ឬភាសាលំនាំដើម
                                val target = SupportedLanguages.find { it.code.startsWith(currentLanguage) }?.name ?: "Khmer"
                                
                                processArPhotoshopTranslation(context, "", b, model, system, keyType, target) { transBitmap, _, _ ->
                                    translatedBitmap = transBitmap
                                    showTranslationOverlay = true
                                    isTranslating = false
                                }
                            } else {
                                isTranslating = false
                            }
                        } catch (e: Exception) {
                            isTranslating = false
                        }
                    }
                }
            },
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .padding(bottom = 70.dp)
        ) {
            if (isTranslating) CircularProgressIndicator(Modifier.size(24.dp), strokeWidth = 2.dp)
            else Icon(Icons.Default.AutoAwesome, "Translate")
        }

        // Full Screen Overlay for translated page
        if (showTranslationOverlay && translatedBitmap != null) {
            Dialog(
                onDismissRequest = { showTranslationOverlay = false },
                properties = DialogProperties(usePlatformDefaultWidth = false)
            ) {
                Box(Modifier
                    .fillMaxSize()
                    .background(Color.Black)) {
                    var scale by remember { mutableFloatStateOf(1f) }
                    var offset by remember { mutableStateOf(Offset.Zero) }
                    
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectTapGestures(onDoubleTap = {
                                    if (scale > 1f) {
                                        scale = 1f; offset = Offset.Zero
                                    } else {
                                        scale = 2.5f
                                    }
                                })
                            }
                            .pointerInput(Unit) {
                                detectTransformGestures { _, pan, zoom, _ ->
                                    scale = (scale * zoom).coerceIn(1f, 5f)
                                    offset += pan
                                }
                            }
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offset.x,
                                translationY = offset.y
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            bitmap = translatedBitmap!!.asImageBitmap(),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    }
                    
                    IconButton(
                        onClick = { showTranslationOverlay = false },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                            .background(Color.Black.copy(0.5f), CircleShape)
                    ) {
                        Icon(Icons.Default.Close, null, tint = Color.White)
                    }
                }
            }
        }

        // Page Slider
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            color = Color.Black.copy(alpha = 0.7f),
            shape = RoundedCornerShape(20.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "${currentPage + 1} / $pageCount",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Black
                )
                Spacer(Modifier.width(16.dp))
                Slider(
                    value = currentPage.toFloat(),
                    onValueChange = { pdfViewRef?.jumpTo(it.toInt()) },
                    valueRange = 0f..(pageCount - 1).coerceAtLeast(1).toFloat(),
                    modifier = Modifier.width(180.dp),
                    colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color(0xFFFFC107))
                )
            }
        }
    }
}




enum class WorkbookViewMode { WEB, IMAGE }

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun WorkbookScreen(
    title: String, 
    pageUrls: List<String>, 
    webUrl: String? = null,
    model: AiModelType,
    system: AiSystemType,
    keyType: AiKeyType,
    smoothZoom: Boolean,
    currentLanguage: String,
    wvTextZoom: Int = 100,
    wvDesktop: Boolean = false,
    wvHW: Boolean = true,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density
    val prefs = remember { context.getSharedPreferences("workbook_prefs", Context.MODE_PRIVATE) }
    
    val defaultKorean = remember { AllAppLanguages.find { isSameLangCode(it.code, "ko-KR") } ?: SupportedLanguages.find { isSameLangCode(it.code, "ko-KR") } ?: SupportedLanguages[0] }
    var cloudLanguage by remember { mutableStateOf(defaultKorean) }
    var aiLanguage by remember { mutableStateOf(SupportedLanguages.find { it.code.startsWith(currentLanguage) } ?: SupportedLanguages[0]) }

    // Mode State (Default to IMAGE mode, unless no pages available)
    var currentViewMode by rememberSaveable { 
        mutableStateOf(if (pageUrls.isEmpty() && webUrl != null) WorkbookViewMode.WEB else WorkbookViewMode.IMAGE) 
    }

    val initialSavedPage = remember(title) { 
        prefs.getInt("last_page_$title", 0).coerceIn(0, (pageUrls.size - 1).coerceAtLeast(0)) 
    }
    val pagerState = rememberPagerState(initialPage = initialSavedPage) { pageUrls.size.coerceAtLeast(1) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(pagerState.currentPage) {
        prefs.edit().putInt("last_page_$title", pagerState.currentPage).apply()
    }
    
    var isTranslating by remember { mutableStateOf(false) }
    var translationProgress by remember { mutableFloatStateOf(0f) }
    val translatedImages = remember { mutableStateMapOf<Int, Bitmap>() } // Ready-made (Cloud/File)
    val koreanOriginalImages = remember { mutableStateMapOf<Int, Bitmap>() } // Korean Original Cloud Pages
    val aiTranslatedImages = remember { mutableStateMapOf<Int, Bitmap>() } // AI Live Generated
    val translationLists = remember { mutableStateMapOf<Int, List<String>>() }
    var isPlayingAudio by remember { mutableStateOf(false) }
    var showResultSheet by remember { mutableStateOf(false) }
    val translatedResultTexts = remember { mutableStateMapOf<Int, String>() }

    // Shared Zoom State for current page
    var currentScale by remember { mutableFloatStateOf(1f) }
    var currentOffset by remember { mutableStateOf(Offset.Zero) }

    
    val ttsBridge = remember { TtsBridge(context) }
    DisposableEffect(Unit) {
        ttsBridge.onSpeechFinished = { isPlayingAudio = false }
        onDispose { ttsBridge.destroy() }
    }
    
    val savedPages = remember { 
        mutableStateListOf<String>().apply {
            addAll(prefs.getStringSet("saved_translated_pages", emptySet()) ?: emptySet())
        }
    }
    
    var isAutoTranslateEnabled by remember { mutableStateOf(prefs.getBoolean("auto_translate", false)) }
    var isAutoSaveEnabled by remember { mutableStateOf(prefs.getBoolean("auto_save", false)) }
    var isAutoScrollEnabled by remember { mutableStateOf(prefs.getBoolean("auto_scroll", false)) }
    var showMenu by remember { mutableStateOf(false) }
    var showJumpDialog by remember { mutableStateOf(false) }
    var jumpInput by remember { mutableStateOf("") }
    
    var isSavingAll by remember { mutableStateOf(false) }
    var saveProgress by remember { mutableStateOf(0 to 0) }
    
    // Position offset for the zoom control panel
    var zoomPanelOffset by remember { mutableStateOf(Offset.Zero) }
    
    var showTopLanguagePopup by remember { mutableStateOf(false) }
    var showBottomLanguagePopup by remember { mutableStateOf(false) }
    var availableCloudLangs by remember { mutableStateOf(emptyList<String>()) }

    // Fetch available cloud translations
    LaunchedEffect(title) {
        FirebaseHelper.fetchAvailableCloudLangs(title) { availableCloudLangs = it }
    }

    // ១. ស្វែងរក Folder សៀវភៅក្នុង Assets
    val foundBookFolder = remember(title) {
        try {
            val levelNum = title.filter { it.isDigit() }.ifEmpty { "0" }
            val isWorkBook = title.contains("Work", ignoreCase = true) || title.contains("WB", ignoreCase = true)
            val isStudyBook = title.contains("Study", ignoreCase = true) || title.contains("SB", ignoreCase = true)
            
            val assetsList = context.assets.list("pre_translated") ?: emptyArray()
            
            assetsList.find { folder ->
                val fLower = folder.lowercase()
                val hasLevel = fLower.contains(levelNum) || fLower.contains("level_$levelNum") || fLower.contains("level$levelNum") || fLower.contains("step$levelNum")
                val typeMatch = if (isWorkBook) {
                    fLower.contains("work") || fLower.contains("wb")
                } else if (isStudyBook) {
                    fLower.contains("study") || fLower.contains("sb")
                } else true
                
                hasLevel && typeMatch
            }
        } catch (e: Exception) { null }
    }

    val offlineImages = remember(foundBookFolder, cloudLanguage, isSavingAll) {
        val result = mutableMapOf<Int, String>()
        val possibleCodes = when (cloudLanguage.code.lowercase()) {
            "ko-kr", "kr-kr", "ko", "kr" -> listOf(cloudLanguage.code, "ko-KR", "kr-KR", "ko", "kr")
            "km-kh", "km", "kh" -> listOf(cloudLanguage.code, "km-KH", "km", "kh")
            else -> listOf(cloudLanguage.code, cloudLanguage.code.split("-")[0])
        }.distinct()
        
        // ១. ស្វែងរកក្នុង Internal Storage
        val sanitizedTitle = title.replace(" ", "_").replace(".", "_")
        for (c in possibleCodes) {
            val internalPath = "pre_translated/$sanitizedTitle/$c"
            val internalFolder = File(context.filesDir, internalPath)
            
            if (internalFolder.exists()) {
                internalFolder.listFiles()?.forEach { file ->
                    if (file.isFile && file.name.lowercase().endsWith(".jpg")) {
                        val index = Regex("\\d+").find(file.name)?.value?.toIntOrNull()
                        if (index != null && !result.containsKey(index)) {
                            result[index] = file.absolutePath
                        }
                    }
                }
            }
        }

        // ២. បើគ្មានក្នុង Storage ទេ ទើបឆែកក្នុង Assets
        if (result.isEmpty() && foundBookFolder != null) {
            try {
                for (c in possibleCodes) {
                    val assetPath = "pre_translated/$foundBookFolder/$c"
                    context.assets.list(assetPath)?.forEach { name ->
                        if (name.lowercase().endsWith(".jpg") || name.lowercase().endsWith(".jpeg") || name.lowercase().endsWith(".png")) {
                            val index = Regex("\\d+").find(name)?.value?.toIntOrNull()
                            if (index != null && !result.containsKey(index)) {
                                result[index] = "ASSET:$assetPath/$name"
                            }
                        }
                    }
                }
            } catch (e: Exception) { }
        }
        result
    }
    
    var isShowingOriginal by remember(offlineImages) { mutableStateOf(false) }
    var isShowingAi by remember { mutableStateOf(false) }

    val replaceImageLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            try {
                val inputBmp = if (Build.VERSION.SDK_INT < 28) {
                    MediaStore.Images.Media.getBitmap(context.contentResolver, it)
                } else {
                    ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.contentResolver, it))
                }
                if (inputBmp != null) {
                    val pageIdx = pagerState.currentPage
                    val targetPageNum = pageIdx + 1
                    
                    translatedImages[pageIdx] = inputBmp
                    isShowingOriginal = false
                    
                    FirebaseHelper.publishPageTranslation(title, cloudLanguage.code, targetPageNum, inputBmp)
                    
                    val sanitizedTitle = title.replace(" ", "_").replace(".", "_")
                    val localCache = File(context.filesDir, "cloud_cache/$sanitizedTitle/${cloudLanguage.code}/page_$pageIdx.jpg")
                    if (localCache.exists()) localCache.delete()
                    
                    Toast.makeText(context, "ជំនួសរូបភាពទំព័រទី $targetPageNum រួចរាល់!", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("WorkbookScreen", "Error replacing image: ${e.message}")
            }
        }
    }




    

    
    // ឆែកមើលថាតើទំព័របច្ចុប្បន្នមានរូបភាព Offline ដែរឬទេ
    val isCurrentPageOffline = remember(pagerState.currentPage, offlineImages) {
        offlineImages.containsKey(pagerState.currentPage)
    }

    // Logic for stable page key - Focused only on Image Mode
    val currentPageKey = "${title}_${pagerState.currentPage}"
    val isPageSaved = savedPages.contains(currentPageKey)
    
    suspend fun translatePage(forceShow: Boolean = false) {
        val targetPageIndex = pagerState.currentPage // Capture page index at start
        if (isTranslating || targetPageIndex >= pageUrls.size) return
        isTranslating = true
        translationProgress = 0f

        // Progress simulation job to make it look smooth and "accurate"
        val progressJob = scope.launch {
            var currentP = 0f
            while (isActive && currentP < 98f) {
                delay(100)
                // Increments slower as it gets closer to 100
                currentP += (100f - currentP) * 0.04f
                translationProgress = currentP
            }
        }
        
        try {
            val sourceKoreanBitmap: Bitmap? = translatedImages[targetPageIndex]
                ?: offlineImages[targetPageIndex]?.let { path ->
                    if (path.startsWith("ASSET:")) {
                        try { context.assets.open(path.removePrefix("ASSET:")).use { BitmapFactory.decodeStream(it) } } catch (e: Exception) { null }
                    } else {
                        BitmapFactory.decodeFile(path)
                    }
                }
                ?: FirebaseHelper.downloadCloudPage(context, title, "ko-KR", targetPageIndex)
                ?: FirebaseHelper.downloadCloudPage(context, title, cloudLanguage.code, targetPageIndex)
                ?: downloadImageAsBitmap(context, pageUrls.getOrNull(targetPageIndex) ?: "")

            processArPhotoshopTranslation(context, "", sourceKoreanBitmap, model, system, keyType, aiLanguage.name) { bitmap, resultText, list ->
                progressJob.cancel()
                translationProgress = 100f
                if (bitmap != null) {
                    aiTranslatedImages[targetPageIndex] = bitmap
                    translatedResultTexts[targetPageIndex] = resultText
                    translationLists[targetPageIndex] = list
                    if (forceShow && pagerState.currentPage == targetPageIndex) {
                        isShowingAi = true
                        isShowingOriginal = false 
                    }
                    
                    if (isAutoSaveEnabled) {
                        val file = File(context.filesDir, "translated_${title}_$targetPageIndex.jpg")
                        FileOutputStream(file).use { out -> bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out) }
                        val savedKey = "${title}_$targetPageIndex"
                        if (!savedPages.contains(savedKey)) {
                            savedPages.add(savedKey)
                            prefs.edit().putStringSet("saved_translated_pages", savedPages.toSet()).apply()
                        }
                    }
                }
                isTranslating = false
            }
        } catch (e: Exception) {
            progressJob.cancel()
            isTranslating = false
        }
    }
    
    // Reset Zoom State ONLY when swiping to a new page or switching view mode (Preserve zoom when toggling Eye button)
    LaunchedEffect(pagerState.settledPage, currentViewMode) {
        currentScale = 1f
        currentOffset = Offset.Zero
    }

    // ប្រើ settledPage ដើម្បីឱ្យ Logic ដំណើរការរលូន មិនទាក់ពេលកំពុងអូស (Fix Jumping)
    LaunchedEffect(pagerState.settledPage, currentViewMode, cloudLanguage, isShowingOriginal) {
        val pageToLoad = pagerState.settledPage
        // ១. បញ្ឈប់សំឡេង និងសម្អាត State ចាស់
        isPlayingAudio = false
        ttsBridge.stop()
        
        // ២. ដំណើរការ AI តែក្នុង Image Mode ប៉ុណ្ណោះ
        if (currentViewMode == WorkbookViewMode.IMAGE) {
            isShowingAi = false

            // 1. Download/Load Korean Original image for pageToLoad into koreanOriginalImages
            if (!koreanOriginalImages.containsKey(pageToLoad)) {
                scope.launch {
                    val kBitmap = FirebaseHelper.downloadCloudPage(context, title, "ko-KR", pageToLoad)
                    if (kBitmap != null) {
                        koreanOriginalImages[pageToLoad] = kBitmap
                    }
                }
            }

            // 2. Download/Load selected language image if not Korean
            if (!isSameLangCode(cloudLanguage.code, "ko-KR") && !translatedImages.containsKey(pageToLoad)) {
                val file = File(context.filesDir, "translated_${title}_$pageToLoad.jpg")
                if (file.exists()) {
                    translatedImages[pageToLoad] = android.graphics.BitmapFactory.decodeFile(file.absolutePath)
                } else {
                    scope.launch {
                        val cloudBitmap = FirebaseHelper.downloadCloudPage(context, title, cloudLanguage.code, pageToLoad)
                        if (cloudBitmap != null) {
                            translatedImages[pageToLoad] = cloudBitmap
                        }
                    }
                }
            }
        }
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text(
                            title, 
                            fontWeight = FontWeight.Black, 
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                        if (currentViewMode == WorkbookViewMode.IMAGE) {
                            Text(
                                "${pagerState.currentPage + 1} / ${pageUrls.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable { showJumpDialog = true }
                            )
                        }
                    }
                },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                actions = {
                    if (currentViewMode == WorkbookViewMode.IMAGE) {
                        // ១. ប៊ូតុងទង់ជាតិ (Toggle/Cloud Select) - សម្រាប់ Assets/Cloud
                        Box {
                            IconButton(onClick = { showTopLanguagePopup = true }, modifier = Modifier.width(56.dp)) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(contentAlignment = Alignment.BottomEnd) {
                                        val currentFlag = if (isShowingOriginal) "🇰🇷" else cloudLanguage.flag
                                        Text(currentFlag, fontSize = 18.sp)
                                        Icon(Icons.Default.Cloud, null, tint = Color.Cyan, modifier = Modifier
                                            .size(10.dp)
                                            .offset(x = 2.dp, y = 2.dp))
                                    }
                                    Text("Cloud", fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurface.copy(0.6f), fontWeight = FontWeight.Bold)
                                }
                            }
                            DropdownMenu(
                                expanded = showTopLanguagePopup, 
                                onDismissRequest = { showTopLanguagePopup = false },
                                modifier = Modifier
                                    .background(Color(0xFF1E293B))
                                    .width(240.dp)
                            ) {
                                Column(Modifier.padding(12.dp)) {
                                    Text("រូបភាពបកប្រែស្រាប់ (Cloud)", color = Color.White, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Black)
                                    Text("ប្រើរូបភាពដែលបានបកប្រែ និងរក្សាទុកក្នុង Cloud", color = Color.Gray, style = MaterialTheme.typography.labelSmall)
                                }
                                
                                HorizontalDivider(color = Color.White.copy(0.1f))

                                val sortedAppLanguages = remember {
                                    val korean = AllAppLanguages.find { isSameLangCode(it.code, "ko-KR") }
                                    val others = AllAppLanguages.filter { !isSameLangCode(it.code, "ko-KR") }
                                    if (korean != null) listOf(korean) + others else AllAppLanguages
                                }

                                sortedAppLanguages.forEach { lang ->
                                    val isKorean = isSameLangCode(lang.code, "ko-KR")
                                    val hasCloud = availableCloudLangs.any { isSameLangCode(it, lang.code) }
                                    val hasLocalFolder = foundBookFolder != null && try {
                                        val possibleCodes = when (lang.code.lowercase()) {
                                            "ko-kr", "kr-kr", "ko", "kr" -> listOf("ko-KR", "kr-KR", "ko", "kr")
                                            "km-kh", "km", "kh" -> listOf("km-KH", "km", "kh")
                                            else -> listOf(lang.code, lang.code.split("-")[0])
                                        }
                                        possibleCodes.any { c ->
                                            !(context.assets.list("pre_translated/$foundBookFolder/$c").isNullOrEmpty())
                                        }
                                    } catch (e: Exception) { false }
                                    
                                    // បង្ហាញភាសា បើវាមានលើ Cloud, មានក្នុង Local Asset Folder, ឬជាភាសាកូរ៉េដើម
                                    if (hasCloud || hasLocalFolder || isKorean) {
                                        val displayName = if (isKorean) "${lang.name} (សៀវភៅដើម)" else lang.name
                                        DropdownMenuItem(
                                            text = { 
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Text(lang.flag)
                                                    Spacer(Modifier.width(12.dp))
                                                    Text(displayName, color = Color.White, modifier = Modifier.weight(1f))
                                                    Icon(Icons.Default.CloudDownload, null, tint = Color(0xFF00E5FF), modifier = Modifier.size(14.dp))
                                                }
                                            },
                                            onClick = { 
                                                cloudLanguage = lang
                                                isShowingOriginal = false
                                                showTopLanguagePopup = false
                                                translatedImages.clear()
                                                translationLists.clear()
                                                translatedResultTexts.clear()
                                                
                                                if (UserStore.isAdmin) {
                                                    FirebaseHelper.markLangAsAvailable(title, lang.code)
                                                }

                                                scope.launch {
                                                    val cloudBitmap = FirebaseHelper.downloadCloudPage(context, title, lang.code, pagerState.currentPage)
                                                    if (cloudBitmap != null) {
                                                        translatedImages[pagerState.currentPage] = cloudBitmap
                                                    } else {
                                                        // បើគ្មានលើ Cloud ទេ ឱ្យវាមមកបង្ហាញ Original វិញ
                                                        isShowingOriginal = true
                                                        Toast.makeText(context, "មិនទាន់មានការបកប្រែភាសា ${lang.name} លើ Cloud ទេ", Toast.LENGTH_SHORT).show()
                                                    }
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }




                    }
                    
                    val isDownloadingThis = GlobalDownloadManager.isDownloading && GlobalDownloadManager.currentBookTitle == title
                    val (currentDl, totalDl) = if (isDownloadingThis) GlobalDownloadManager.downloadProgress else (saveProgress.first to saveProgress.second)
                    val isBusy = isDownloadingThis || isSavingAll

                    if (currentViewMode == WorkbookViewMode.IMAGE || webUrl != null) {
                        IconButton(onClick = { showMenu = true }) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Menu, null)
                                if (isBusy) {
                                    CircularProgressIndicator(
                                        progress = { currentDl.toFloat() / totalDl.coerceAtLeast(1).toFloat() },
                                        modifier = Modifier.size(24.dp),
                                        color = Color(0xFFFFC107),
                                        strokeWidth = 2.dp
                                    )
                                }
                            }
                        }
                    }
                    DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                        if (isBusy) {
                            DropdownMenuItem(
                                text = { 
                                    Column(Modifier.fillMaxWidth()) {
                                        val labelStr = if (isDownloadingThis) "កំពុងទាញយក... $currentDl / $totalDl" else "កំពុងរក្សាទុក... $currentDl / $totalDl"
                                        Text(labelStr, style = MaterialTheme.typography.labelSmall)
                                        LinearProgressIndicator(
                                            progress = { currentDl.toFloat() / totalDl.coerceAtLeast(1).toFloat() },
                                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                            color = Color(0xFFFFC107)
                                        )
                                    }
                                },
                                onClick = { }
                            )
                            HorizontalDivider(color = Color.White.copy(0.1f))
                        }
                        if (webUrl != null) {
                            DropdownMenuItem(
                                text = { 
                                    Text(if (currentViewMode == WorkbookViewMode.WEB) "ប្តូរទៅរបៀបរូបភាព (Image Mode)" else "ប្តូរទៅរបៀបវេបសាយ (Web Mode)") 
                                },
                                onClick = { 
                                    currentViewMode = if (currentViewMode == WorkbookViewMode.WEB) WorkbookViewMode.IMAGE else WorkbookViewMode.WEB
                                    showMenu = false
                                },
                                leadingIcon = { 
                                    Icon(
                                        imageVector = Icons.Default.Language,
                                        contentDescription = "Switch Mode",
                                        tint = MaterialTheme.colorScheme.primary
                                    ) 
                                }
                            )
                            HorizontalDivider()
                        }
                        
                        if (currentViewMode == WorkbookViewMode.IMAGE) {
                            DropdownMenuItem(text = { Row(verticalAlignment = Alignment.CenterVertically) { Text("Auto Translate", Modifier.weight(1f)); Switch(isAutoTranslateEnabled, { isAutoTranslateEnabled = it; prefs.edit().putBoolean("auto_translate", it).apply() }) } }, onClick = { })
                            DropdownMenuItem(text = { Row(verticalAlignment = Alignment.CenterVertically) { Text("Auto Save", Modifier.weight(1f)); Switch(isAutoSaveEnabled, { isAutoSaveEnabled = it; prefs.edit().putBoolean("auto_save", it).apply() }) } }, onClick = { })
                            DropdownMenuItem(text = { Row(verticalAlignment = Alignment.CenterVertically) { Text("Auto Scroll", Modifier.weight(1f)); Switch(isAutoScrollEnabled, { isAutoScrollEnabled = it; prefs.edit().putBoolean("auto_scroll", it).apply() }) } }, onClick = { })
                        }
                        
                        HorizontalDivider()
                        DropdownMenuItem(
                            text = { Text("ទាញយកគ្រប់ទំព័រទុកក្នុងម៉ាស៊ីន", fontWeight = FontWeight.Bold, color = Color(0xFF1967D2)) },
                            onClick = {
                                showMenu = false
                                GlobalDownloadManager.startDownload(context, title, cloudLanguage.code, pageUrls.size)
                            },
                            leadingIcon = { Icon(Icons.Default.CloudDownload, null, tint = Color(0xFF1967D2)) }
                        )

                        DropdownMenuItem(
                            text = { Text("ជំនួសរូបភាពទំព័រនេះ (Upload New Image)", fontWeight = FontWeight.Bold, color = Color(0xFF00E5FF)) },
                            onClick = {
                                showMenu = false
                                replaceImageLauncher.launch("image/*")
                            },
                            leadingIcon = { Icon(Icons.Default.CloudUpload, null, tint = Color(0xFF00E5FF)) }
                        )
                        
                        // មុខងារ Save ចូល Gallery
                        val currentBitmap = translatedImages[pagerState.currentPage]
                        if (currentBitmap != null) {
                            HorizontalDivider()
                            DropdownMenuItem(
                                text = { Text("រក្សាទុកក្នុងទូរស័ព្ទ (Gallery)") },
                                onClick = { 
                                    FirebaseHelper.saveBitmapToGallery(context, currentBitmap, title.replace(" ", "_"))
                                    showMenu = false
                                },
                                leadingIcon = { Icon(Icons.Default.Download, null, tint = MaterialTheme.colorScheme.primary) }
                            )
                        }
                        
                        HorizontalDivider()
                        DropdownMenuItem(
                            text = { Text("រក្សាទុកទាំងអស់ (Gallery)") },
                            onClick = { 
                                isSavingAll = true
                                showMenu = false
                                scope.launch {
                                    for (i in 0 until pageUrls.size) {
                                        saveProgress = (i + 1) to pageUrls.size
                                        
                                        val sourceKoreanBitmap: Bitmap? = translatedImages[i]
                                            ?: offlineImages[i]?.let { path ->
                                                if (path.startsWith("ASSET:")) {
                                                    try { context.assets.open(path.removePrefix("ASSET:")).use { BitmapFactory.decodeStream(it) } } catch (e: Exception) { null }
                                                } else {
                                                    BitmapFactory.decodeFile(path)
                                                }
                                            }
                                            ?: FirebaseHelper.downloadCloudPage(context, title, "ko-KR", i)
                                            ?: FirebaseHelper.downloadCloudPage(context, title, cloudLanguage.code, i)
                                            ?: downloadImageAsBitmap(context, pageUrls.getOrNull(i) ?: "")

                                        processArPhotoshopTranslation(context, "", sourceKoreanBitmap, model, system, keyType, aiLanguage.name) { bitmap, _, _ ->
                                            if (bitmap != null) {
                                                FirebaseHelper.saveBitmapToGallery(context, bitmap, title.replace(" ", "_"))
                                            }
                                        }
                                        delay(500) // សម្រាកបន្តិចដើម្បីកុំឱ្យ CPU ហត់ពេក
                                    }
                                    Toast.makeText(context, "រក្សាទុកគ្រប់ទំព័រក្នុង Gallery រួចរាល់!", Toast.LENGTH_LONG).show()
                                    isSavingAll = false
                                }
                            },
                            leadingIcon = { Icon(Icons.Default.Download, null, tint = Color(0xFFFFC107)) }
                        )

                        if (isPageSaved) {
                            HorizontalDivider()
                            DropdownMenuItem(
                                text = { Text("លុបការបកប្រែនេះ (Unsave)", color = MaterialTheme.colorScheme.error) },
                                onClick = {
                                    File(context.filesDir, "translated_${currentPageKey}.jpg").delete()
                                    savedPages.remove(currentPageKey)
                                    prefs.edit().putStringSet("saved_translated_pages", savedPages.toSet()).apply()
                                    translatedImages.remove(pagerState.currentPage)
                                    isShowingOriginal = true
                                    showMenu = false
                                },
                                leadingIcon = { Icon(Icons.Default.Delete, "Unsave", tint = MaterialTheme.colorScheme.error) }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color.Transparent
    ) { padding ->
        Box(Modifier
            .padding(padding)
            .fillMaxSize()
            .background(Color.Transparent)) {
            
            // Global Interactive Download Banner Overlay
            if (GlobalDownloadManager.isDownloading) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 4.dp)
                        .zIndex(20f)
                ) {
                    GlobalDownloadBanner()
                }
            }
            // Main Content Area
            Crossfade(targetState = currentViewMode, label = "ModeSwitch") { mode ->
                if (mode == WorkbookViewMode.WEB) {
                    AndroidView(
                        factory = { ctx ->
                            WebView(ctx).apply {
                                configureAppWebView(ttsBridge, null, wvTextZoom, wvDesktop, wvHW, AiQuizStore.isHtmlTtsEnabled, ttsBridge.speechRate)
                                loadUrl(webUrl!!)
                            }
                        },
                        update = { view ->
                            view.evaluateJavascript("window.isAndroidTtsEnabled = ${AiQuizStore.isHtmlTtsEnabled};", null)
                            view.evaluateJavascript("window.speechRate = ${ttsBridge.speechRate};", null)
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // ប្រើការអូសផ្ដេក (Horizontal Pager) ជាស្តង់ដារ
                    Box(Modifier.fillMaxSize()) {
                        if (pageUrls.isNotEmpty()) {
                            HorizontalPager(
                                state = pagerState, 
                                modifier = Modifier.fillMaxSize(), 
                                pageSpacing = 0.dp,
                                beyondViewportPageCount = 1, // Standard 1 page preload for butter-smooth 60/120 FPS scrolling
                                userScrollEnabled = currentScale <= 1.01f,
                                key = { pageIndex -> "${title}_page_$pageIndex" } // Stable key បង្ការការ Jump
                            ) { page ->
                                if (page < pageUrls.size) {
                                    val assetPath = offlineImages[page]
                                    val bitmapToPass = if (isShowingAi && aiTranslatedImages.containsKey(page)) {
                                        aiTranslatedImages[page]
                                    } else if (isShowingOriginal) {
                                        koreanOriginalImages[page]
                                    } else if (translatedImages.containsKey(page)) {
                                        translatedImages[page]
                                    } else {
                                        koreanOriginalImages[page]
                                    }

                                    WorkbookPageItem(
                                        url = pageUrls[page], 
                                        assetPath = assetPath, 
                                        translatedBitmap = bitmapToPass,
                                        isShowingOriginal = isShowingOriginal, 
                                        scale = currentScale,
                                        offset = currentOffset,
                                        onScaleChange = { currentScale = it },
                                        onOffsetChange = { currentOffset = it },
                                        bookTitle = title,
                                        langCode = if (isShowingOriginal) "ko-KR" else cloudLanguage.code,
                                        pageIndex = page
                                    )
                                }
                            }
                        }

                        // ប៊ូតុងប្តូរទំព័រ (Overlay Side Arrows)
                        if (pagerState.currentPage > 0 && currentScale <= 1.01f) {
                            IconButton(
                                onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } },
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(0.2f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.NavigateBefore, null, tint = Color.White, modifier = Modifier.size(36.dp))
                            }
                        }
                        if (pagerState.currentPage < pageUrls.size - 1 && currentScale <= 1.01f) {
                            IconButton(
                                onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(8.dp)
                                    .background(Color.Black.copy(0.2f), CircleShape)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.NavigateNext, null, tint = Color.White, modifier = Modifier.size(36.dp))
                            }
                        }
                    }
                }
            }

            // Floating Smart Sync Control (Glassmorphism) - New Slim & Aesthetic Version
            if (currentViewMode == WorkbookViewMode.IMAGE) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 8.dp, vertical = 12.dp)
                        .navigationBarsPadding(),
                    color = Color(0xFF1A1C1E).copy(alpha = 0.92f),
                    shape = RoundedCornerShape(32.dp),
                    border = BorderStroke(0.5.dp, Color.White.copy(0.15f)),
                    shadowElevation = 12.dp
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .height(48.dp)
                            .horizontalScroll(rememberScrollState()),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        // Page Indicator & Navigation Group
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .background(Color.White.copy(0.05f), RoundedCornerShape(24.dp))
                                .padding(horizontal = 4.dp)
                        ) {
                            IconButton(
                                onClick = { scope.launch { if (pagerState.currentPage > 0) pagerState.animateScrollToPage(pagerState.currentPage - 1) } },
                                enabled = pagerState.currentPage > 0,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBackIos, null, tint = if (pagerState.currentPage > 0) Color.White else Color.Gray, modifier = Modifier.size(12.dp))
                            }

                            IconButton(
                                onClick = { scope.launch { if (pagerState.currentPage < pageUrls.size - 1) pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                                enabled = pagerState.currentPage < pageUrls.size - 1,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null, tint = if (pagerState.currentPage < pageUrls.size - 1) Color.White else Color.Gray, modifier = Modifier.size(12.dp))
                            }
                        }

                        // Compact Slider
                        if (pageUrls.isNotEmpty()) {
                            Slider(
                                value = pagerState.currentPage.toFloat(),
                                onValueChange = { scope.launch { pagerState.scrollToPage(it.toInt()) } },
                                valueRange = 0f..(pageUrls.size - 1).coerceAtLeast(1).toFloat(),
                                modifier = Modifier
                                    .width(80.dp)
                                    .padding(horizontal = 4.dp),
                                colors = SliderDefaults.colors(
                                    thumbColor = Color.White,
                                    activeTrackColor = Color(0xFFFFC107),
                                    inactiveTrackColor = Color.White.copy(0.2f)
                                )
                            )
                        }

                        Spacer(Modifier.width(8.dp))

                        // Actions Group
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            // TTS Button
                            IconButton(
                                onClick = { 
                                    if (isPlayingAudio) { ttsBridge.stop(); isPlayingAudio = false }
                                    else { 
                                        val page = pagerState.currentPage
                                        val textToSpeak = if (isShowingAi && aiTranslatedImages.containsKey(page)) {
                                            translationLists[page]?.joinToString(". ")
                                        } else if (!isShowingOriginal && translatedImages.containsKey(page)) {
                                            translatedResultTexts[page]
                                        } else {
                                            // Fallback to original text if showing original (will speak Korean)
                                            // In this case translationLists[page] might contain the original text if it was extracted but not translated?
                                            // Or we just speak nothing if nothing is shown.
                                            null
                                        }

                                        if (textToSpeak.isNullOrBlank()) {
                                            Toast.makeText(context, "សូមចុចបកប្រែជាមុនសិន", Toast.LENGTH_SHORT).show()
                                        } else {
                                            isPlayingAudio = true
                                            val langCode = if (isShowingAi || !isShowingOriginal) aiLanguage.code else "ko-KR"
                                            ttsBridge.speak(textToSpeak!!, langCode)
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(
                                        if (isPlayingAudio) Color(0xFF00E5FF).copy(0.2f) else Color.White.copy(
                                            0.08f
                                        ), CircleShape
                                    )
                            ) {
                                Icon(
                                    if (isPlayingAudio) Icons.Default.Pause else Icons.Default.VolumeUp,
                                    null,
                                    tint = if (isPlayingAudio) Color(0xFF00E5FF) else Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            // AI Live Language Selector
                            Box {
                                IconButton(
                                    onClick = { showBottomLanguagePopup = true },
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color.White.copy(0.08f), CircleShape)
                                ) {
                                    Text(aiLanguage.flag, fontSize = 18.sp)
                                }
                                
                                DropdownMenu(
                                    expanded = showBottomLanguagePopup,
                                    onDismissRequest = { showBottomLanguagePopup = false },
                                    modifier = Modifier
                                        .background(Color(0xFF1E293B))
                                        .border(1.dp, Color.White.copy(0.1f))
                                ) {
                                    Column(Modifier.padding(12.dp)) {
                                        Text(stringResource(R.string.ai_live_title_full), color = Color.White, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Black)
                                        Text(stringResource(R.string.ai_live_desc_full), color = Color.Gray, style = MaterialTheme.typography.labelSmall)
                                    }
                                    HorizontalDivider(color = Color.White.copy(0.1f))
                                    AllAppLanguages.forEach { lang ->
                                        DropdownMenuItem(
                                            text = { 
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Text(lang.flag, fontSize = 20.sp); Spacer(Modifier.width(12.dp)); Text(lang.name, color = Color.White)
                                                }
                                            },
                                            onClick = { aiLanguage = lang; showBottomLanguagePopup = false }
                                        )
                                    }
                                }
                            }

                            // Main Magic Action Button
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(
                                            listOf(
                                                Color(0xFFFFD54F),
                                                Color(0xFFFFC107)
                                            )
                                        )
                                    )
                                    .clickable { scope.launch { translatePage() } },
                                contentAlignment = Alignment.Center
                            ) {
                                if (isTranslating) {
                                    Box(contentAlignment = Alignment.Center) {
                                        CircularProgressIndicator(
                                            progress = { translationProgress / 100f },
                                            modifier = Modifier.size(24.dp),
                                            color = Color.Black,
                                            strokeWidth = 2.dp
                                        )
                                        Text(
                                            text = "${translationProgress.toInt()}%",
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                                            fontWeight = FontWeight.Bold,
                                            color = Color.Black
                                        )
                                    }
                                } else {
                                    Icon(Icons.Default.AutoFixHigh, null, tint = Color.Black, modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                }
            }

            // Vertical Zoom Controls (Right Side) - Slim Version
            if (currentViewMode == WorkbookViewMode.IMAGE) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 8.dp)
                        .offset {
                            IntOffset(
                                zoomPanelOffset.x.roundToInt(),
                                zoomPanelOffset.y.roundToInt()
                            )
                        }
                        .pointerInput(Unit) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                zoomPanelOffset += dragAmount
                            }
                        },
                    color = Color.Black.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(0.5.dp, Color.White.copy(0.15f))
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 4.dp, horizontal = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        // ប៊ូតុងរូបសៀវភៅ (Moved from TopAppBar)
                        if (translatedResultTexts.containsKey(pagerState.currentPage)) {
                            IconButton(
                                onClick = { showResultSheet = true },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoStories,
                                    contentDescription = "Show Result",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        // ប៊ូតុងរូបភ្នែកខាងលើ (Ready-made: Cloud/Local) - មិនបង្ហាញទេបើជាសៀវភៅដើមកូរ៉េ
                        if (!isSameLangCode(cloudLanguage.code, "ko-KR") && (translatedImages.containsKey(pagerState.currentPage) || isCurrentPageOffline)) {
                            IconButton(
                                onClick = { 
                                    isShowingOriginal = !isShowingOriginal
                                    if (isShowingOriginal) isShowingAi = false // បិទ AI បើបើក Cloud
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = if (isShowingOriginal) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = "Toggle Ready-made Translation",
                                    tint = if (isShowingOriginal) Color(0xFF4CAF50) else Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        IconButton(
                            onClick = { currentScale = (currentScale + 0.5f).coerceAtMost(5f) },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(Icons.Default.Add, null, tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                        
                        Box(
                            modifier = Modifier
                                .width(34.dp)
                                .background(Color.White.copy(0.1f), RoundedCornerShape(4.dp))
                                .padding(vertical = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "${(currentScale * 100).toInt()}%", 
                                color = Color.White, 
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }

                        IconButton(
                            onClick = { 
                                currentScale = (currentScale - 0.5f).coerceAtLeast(1f)
                                if (currentScale == 1f) currentOffset = Offset.Zero 
                            },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(Icons.Default.Remove, null, tint = Color.White, modifier = Modifier.size(18.dp))
                        }

                        // ប៊ូតុង Reset Zoom ថ្មី ដើម្បីឱ្យងាយស្រួល Slide/Sweep ប្ដូរទំព័រ
                        IconButton(
                            onClick = { 
                                currentScale = 1f
                                currentOffset = Offset.Zero 
                            },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(Icons.Default.RestartAlt, "Reset Zoom", tint = Color(0xFFFFC107), modifier = Modifier.size(18.dp))
                        }

                        // ប៊ូតុងរូបភ្នែកខាងក្រោម (AI Live Translation)
                        if (aiTranslatedImages.containsKey(pagerState.currentPage)) {
                            IconButton(
                                onClick = { 
                                    isShowingAi = !isShowingAi
                                    if (isShowingAi) isShowingOriginal = false // បិទ Cloud បើបើក AI
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = if (isShowingAi) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = "Toggle AI Live Translation",
                                    tint = if (isShowingAi) Color(0xFF00E5FF) else Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
            
            // Page Number Indicator for WebView
            if (webUrl != null && currentViewMode == WorkbookViewMode.WEB && isShowingOriginal) {
                Surface(modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp), color = Color.Black.copy(0.3f), shape = CircleShape) {
                    Text("LIVE WEB MODE", modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
            }


        }
    }

    if (showJumpDialog) {
        Dialog(onDismissRequest = { showJumpDialog = false; jumpInput = "" }) {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                modifier = Modifier.width(280.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.DirectionsRun, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("ទៅកាន់ទំព័រ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black)
                    Spacer(Modifier.height(16.dp))
                    
                    OutlinedTextField(
                        value = jumpInput,
                        onValueChange = { if (it.length <= 4 && it.all { c -> c.isDigit() }) jumpInput = it },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Go),
                        modifier = Modifier.width(100.dp),
                        placeholder = { Text("...", Modifier.fillMaxWidth(), textAlign = TextAlign.Center) },
                        singleLine = true,
                        textStyle = androidx.compose.ui.text.TextStyle(textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 18.sp),
                        shape = RoundedCornerShape(12.dp)
                    )
                    
                    Text("ចន្លោះ 1 - ${pageUrls.size}", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(top = 8.dp))
                    
                    Spacer(Modifier.height(24.dp))
                    
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        TextButton(onClick = { showJumpDialog = false; jumpInput = "" }, modifier = Modifier.weight(1f)) { Text("បោះបង់", color = Color.Gray) }
                        Button(
                            onClick = {
                                val p = jumpInput.toIntOrNull()
                                if (p != null && p >= 1 && p <= pageUrls.size) {
                                    scope.launch { 
                                        pagerState.animateScrollToPage(p - 1)
                                    }
                                }
                                showJumpDialog = false
                                jumpInput = ""
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("ទៅ") }
                    }
                }
            }
        }
    }



    val currentResultText = translatedResultTexts[pagerState.currentPage]
    if (showResultSheet && currentResultText != null) {
        ModalBottomSheet(onDismissRequest = { showResultSheet = false }) {
            Column(Modifier
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()) {
                Text("បកប្រែដោយ AI Engine", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color(0xFF1967D2))
                Spacer(Modifier.height(16.dp))
                SelectionContainer { Text(currentResultText.cleanMarkdown(), style = MaterialTheme.typography.bodyLarge, lineHeight = 28.sp) }
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}




@Composable
fun WorkbookPageItem(
    url: String, 
    assetPath: String? = null,
    originalBitmap: Bitmap? = null,
    translatedBitmap: Bitmap? = null,
    isShowingOriginal: Boolean = true,
    scale: Float = 1f,
    offset: Offset = Offset.Zero,
    onScaleChange: (Float) -> Unit = {},
    onOffsetChange: (Offset) -> Unit = {},
    bookTitle: String? = null,
    langCode: String? = null,
    pageIndex: Int = 0
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density

    var loadedOriginalBitmap by remember(url) { mutableStateOf<Bitmap?>(null) }
    var preTranslatedBitmap by remember(url, bookTitle, langCode, pageIndex) { mutableStateOf<Bitmap?>(null) }
    var isLoading by remember(url, bookTitle, langCode, pageIndex) { mutableStateOf(translatedBitmap == null && originalBitmap == null) }
    
    val detectedQrs = remember(url) { mutableStateListOf<Barcode>() }

    val displayOriginal = originalBitmap ?: loadedOriginalBitmap
    val originalImageBitmap = remember(displayOriginal) { displayOriginal?.asImageBitmap() }
    val assetImageBitmap = remember(preTranslatedBitmap) { preTranslatedBitmap?.asImageBitmap() }
    val translatedImageBitmap = remember(translatedBitmap) { translatedBitmap?.asImageBitmap() }

    LaunchedEffect(url, assetPath, bookTitle, langCode, pageIndex) {
        if (originalBitmap != null || translatedBitmap != null) {
            isLoading = false
            return@LaunchedEffect
        }
        isLoading = true

        withContext(Dispatchers.IO) {
            // ១. Load ពី Asset ឬ Internal File ប្រសិនបើមាន
            if (assetPath != null) {
                if (assetPath.startsWith("ASSET:")) {
                    try { context.assets.open(assetPath.removePrefix("ASSET:")).use { preTranslatedBitmap = BitmapFactory.decodeStream(it) } } catch (e: Exception) { }
                } else {
                    val file = File(assetPath)
                    if (file.exists()) preTranslatedBitmap = BitmapFactory.decodeFile(file.absolutePath)
                }
            }

            // ២. ទាញយកពី Cloud Storage ភ្លាមៗ ប្រសិនបើគ្មានក្នុង Asset
            if (preTranslatedBitmap == null && bookTitle != null) {
                val targetCode = langCode ?: "ko-KR"
                val cloudBitmap = FirebaseHelper.downloadCloudPage(context, bookTitle, targetCode, pageIndex)
                    ?: FirebaseHelper.downloadCloudPage(context, bookTitle, "ko-KR", pageIndex)
                if (cloudBitmap != null) {
                    preTranslatedBitmap = cloudBitmap
                }
            }
        }

        isLoading = false

        // ៣. ព្យាយាម Load លីង URL ដើមតាមក្រោយដោយមិនបាច់រង់ចាំ (Background async Direct HTTP URL)
        val directUrl = if (bookTitle != null) {
            FirebaseHelper.generateCloudPageUrl(bookTitle, langCode ?: "ko-KR", pageIndex + 1)
        } else url

        val targetUrl = if (directUrl.startsWith("http")) directUrl else url
        if (targetUrl.startsWith("http") && loadedOriginalBitmap == null) {
            launch(Dispatchers.Default) {
                downloadImageAsBitmap(context, targetUrl)?.let { 
                    loadedOriginalBitmap = it 
                    try {
                        val scanner = BarcodeScanning.getClient()
                        val image = InputImage.fromBitmap(it, 0)
                        scanner.process(image)
                            .addOnSuccessListener { barcodes ->
                                detectedQrs.clear()
                                detectedQrs.addAll(barcodes)
                            }
                    } catch (e: Exception) { }
                }
            }
        }
    }

    val stateScale by rememberUpdatedState(scale)
    val stateOffset by rememberUpdatedState(offset)

    val activeBitmap = translatedImageBitmap ?: assetImageBitmap ?: originalImageBitmap

    Box(Modifier
        .fillMaxSize()
        .clip(RectangleShape)
        .background(Color.Transparent), contentAlignment = Alignment.Center) {
        
        if (activeBitmap != null) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val maxWidth = this.constraints.maxWidth.toFloat()
                val maxHeight = this.constraints.maxHeight.toFloat()

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(url) {
                            detectTransformGestures(panZoomLock = false) { _, pan, zoom, _ ->
                                val newScale = (stateScale * zoom).coerceIn(1f, 5f)
                                onScaleChange(newScale)

                                if (newScale > 1.01f) {
                                    val extraWidth = (newScale - 1) * maxWidth
                                    val extraHeight = (newScale - 1) * maxHeight
                                    val maxX = extraWidth / 2
                                    val maxY = extraHeight / 2

                                    val newOffset = stateOffset + pan
                                    onOffsetChange(
                                        Offset(
                                            x = newOffset.x.coerceIn(-maxX, maxX),
                                            y = newOffset.y.coerceIn(-maxY, maxY)
                                        )
                                    )
                                } else {
                                    onOffsetChange(Offset.Zero)
                                }
                            }
                        }
                        .pointerInput(url) {
                            detectTapGestures(
                                onDoubleTap = {
                                    if (stateScale > 1.1f) {
                                        onScaleChange(1f)
                                        onOffsetChange(Offset.Zero)
                                    } else {
                                        onScaleChange(3f)
                                    }
                                }
                            )
                        }
                ) {
                    Image(
                        bitmap = activeBitmap,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                scaleX = stateScale
                                scaleY = stateScale
                                translationX = stateOffset.x
                                translationY = stateOffset.y
                                alpha = 1.0f
                            },
                        contentScale = ContentScale.Fit
                    )

                    // Layer សម្រាប់ប៊ូតុង QR Codes
                    if (isShowingOriginal && detectedQrs.isNotEmpty()) {
                        BoxWithConstraints(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = stateScale
                                    scaleY = stateScale
                                    translationX = stateOffset.x
                                    translationY = stateOffset.y
                                }
                        ) {
                            val bW = this.constraints.maxWidth.toFloat()
                            val bH = this.constraints.maxHeight.toFloat()
                            val imgW = displayOriginal?.width?.toFloat() ?: 1f
                            val imgH = displayOriginal?.height?.toFloat() ?: 1f
                            
                            val scaleFactor = minOf(bW / imgW, bH / imgH)
                            val offsetX = (bW - imgW * scaleFactor) / 2
                            val offsetY = (bH - imgH * scaleFactor) / 2
                            
                            detectedQrs.forEach { qr ->
                                val rect = qr.boundingBox ?: return@forEach
                                val urlToOpen = qr.url?.url ?: qr.displayValue ?: return@forEach
                                
                                val left = offsetX + rect.left * scaleFactor
                                val top = offsetY + rect.top * scaleFactor
                                val width = rect.width() * scaleFactor
                                val height = rect.height() * scaleFactor
                                
                                Box(
                                    modifier = Modifier
                                        .offset { IntOffset(left.roundToInt(), top.roundToInt()) }
                                        .size(width = (width / density).dp, height = (height / density).dp)
                                        .background(Color(0xFFFFC107).copy(0.2f), RoundedCornerShape(4.dp))
                                        .border(1.dp, Color(0xFFFFC107).copy(0.5f), RoundedCornerShape(4.dp))
                                        .clickable {
                                            try {
                                                var finalUrl = urlToOpen.trim()
                                                if (!finalUrl.startsWith("http://") && !finalUrl.startsWith("https://") && 
                                                    !finalUrl.contains(":") && finalUrl.contains(".")) {
                                                    finalUrl = "https://$finalUrl"
                                                }
                                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(finalUrl))
                                                if (context !is Activity) {
                                                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                                }
                                                context.startActivity(intent)
                                            } catch (e: Exception) {
                                                Log.e("QR_OPEN", "Failed to open QR link: $urlToOpen", e)
                                                Toast.makeText(context, "មិនអាចបើកលីងនេះបានទេ", Toast.LENGTH_SHORT).show()
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.PlayCircle, 
                                        null, 
                                        tint = Color(0xFFFFC107), 
                                        modifier = Modifier.size((minOf(width, height) / density / 2).dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.size(36.dp), color = Color(0xFFFFC107), strokeWidth = 2.dp)
        }
    }
}




suspend fun processArPhotoshopTranslation(
    context: Context,
    imageUrl: String, 
    inputBitmap: Bitmap? = null,
    model: AiModelType,
    system: AiSystemType,
    keyType: AiKeyType,
    targetLang: String,
    onDone: (Bitmap?, String, List<String>) -> Unit
) = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) {
    val originalBitmap = inputBitmap ?: FirebaseHelper.downloadImageAsBitmap(imageUrl)
    if (originalBitmap == null) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onDone(null, "Error", emptyList()) }
        return@withContext
    }

    try {
        val recognizer = TextRecognition.getClient(KoreanTextRecognizerOptions.Builder().build())
        val visionText = recognizer.process(InputImage.fromBitmap(originalBitmap, 0)).await()
        
        if (visionText.textBlocks.isEmpty()) {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onDone(originalBitmap, "No Text", emptyList()) }
            return@withContext
        }

        val sourceBlocks = visionText.textBlocks
        val textToTranslate = sourceBlocks.joinToString("\n---\n") { it.text.replace("\n", " ") }
        
        // បន្ថែម Instruction ពិសេសសម្រាប់សៀវភៅសិក្សា
        val systemPrompt = """
            You are an AR Textbook Translator. 
            1. Translate Korean to $targetLang. 
            2. Maintain educational tone. 
            3. Keep names of clothes and food accurate.
            Return ONLY valid JSON: {"translations":["val1","val2",...]}
        """.trimIndent()
        
        val aiResponseRaw = if (system == AiSystemType.VERTEX) {
            Firebase.vertexAI.generativeModel(modelName = model.modelId).generateContent("$systemPrompt\n\n$textToTranslate").text ?: ""
        } else {
            OpenAiHelper.sendMessage(model, systemPrompt, listOf(ChatMessage(textToTranslate, true)), null, keyType) { }
        }

        val startIndex = aiResponseRaw.indexOf("{")
        val endIndex = aiResponseRaw.lastIndexOf("}")
        
        if (startIndex == -1 || endIndex == -1 || startIndex >= endIndex) {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { 
                onDone(originalBitmap, "Invalid AI Response Format", emptyList()) 
            }
            return@withContext
        }

        val json = JSONObject(aiResponseRaw.substring(startIndex, endIndex + 1))
        val translations = json.getJSONArray("translations")
        val translationStrings = mutableListOf<String>()

        val width = originalBitmap.width
        val height = originalBitmap.height

        val resultBitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = android.graphics.Canvas(resultBitmap)
        val paint = android.graphics.Paint()
        val textPaint = android.text.TextPaint(android.graphics.Paint.ANTI_ALIAS_FLAG)

        for (i in 0 until sourceBlocks.size) {
            val block = sourceBlocks[i]
            val rect = block.boundingBox ?: continue
            val khText = translations.optString(i, block.text)
            translationStrings.add(khText)

            // ១. វិភាគទីតាំង និងមុំកាច់ (Smart Spatial Positioning)
            val corners = block.cornerPoints
            val angle = if (corners != null && corners.size >= 2) {
                Math.toDegrees(Math.atan2((corners[1].y - corners[0].y).toDouble(), (corners[1].x - corners[0].x).toDouble())).toFloat()
            } else 0f

            // ២. កំណត់ទទឹងឱ្យត្រូវតាមប្លង់ដើម (កុំឱ្យលាតចេញក្រៅ)
            val layoutWidth = rect.width().coerceAtLeast(10) 

            // ៣. Ultra-Smooth Masking (បំបាត់ដានអក្សរដើម) - Improved Sampling
            val samplingPoints = listOf(
                rect.left + 2 to rect.top + 2,
                rect.right - 2 to rect.top + 2,
                rect.left + 2 to rect.bottom - 2,
                rect.right - 2 to rect.bottom - 2,
                rect.centerX() to rect.top + 2
            )
            
            // ស្វែងរកពណ៌ដែលភ្លឺជាងគេ (ព្រោះ Background សៀវភៅភាគច្រើនពណ៌ស ឬស្រាល)
            var bestColor = originalBitmap.getPixel(rect.centerX(), rect.centerY())
            var maxLuminance = android.graphics.Color.luminance(bestColor)
            
            for (point in samplingPoints) {
                try {
                    val px = point.first.coerceIn(0, originalBitmap.width - 1)
                    val py = point.second.coerceIn(0, originalBitmap.height - 1)
                    val c = originalBitmap.getPixel(px, py)
                    val l = android.graphics.Color.luminance(c)
                    if (l > maxLuminance) {
                        maxLuminance = l
                        bestColor = c
                    }
                } catch (e: Exception) {}
            }

            paint.color = bestColor
            paint.alpha = 255
            
            canvas.save()
            canvas.rotate(angle, rect.centerX().toFloat(), rect.centerY().toFloat())
            
            val maskRect = android.graphics.RectF(
                rect.left.toFloat() - 2, rect.top.toFloat() - 2, 
                rect.right.toFloat() + 2, rect.bottom.toFloat() + 2
            )
            // ប្រើ RoundRect ដើម្បីឱ្យមើលទៅរលោងជាងមុន
            canvas.drawRoundRect(maskRect, 4f, 4f, paint)

            // ៤. AI Precise Size Analysis (កែសម្រួលទំហំឱ្យសមរម្យ)
            val luminance = android.graphics.Color.luminance(bestColor)
            textPaint.color = if (luminance > 0.5f) android.graphics.Color.BLACK else android.graphics.Color.WHITE
            
            // បន្ថែមស្រមោលតិចៗដើម្បីឱ្យអក្សរងាយអានលើគ្រប់ផ្ទៃ
            if (luminance <= 0.5f) {
                textPaint.setShadowLayer(2f, 1f, 1f, android.graphics.Color.BLACK)
            } else {
                textPaint.clearShadowLayer()
            }

            textPaint.typeface = android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.NORMAL)
            
            // កាត់បន្ថយទំហំអក្សរបន្តិចដើម្បីកុំឱ្យណែនពេក
            var fontSize = rect.height().toFloat() * 0.6f 
            textPaint.textSize = fontSize.coerceIn(8f, 120f)

            var layout = android.text.StaticLayout.Builder.obtain(khText, 0, khText.length, textPaint, layoutWidth)
                .setAlignment(android.text.Layout.Alignment.ALIGN_CENTER)
                .setLineSpacing(0f, 0.9f)
                .build()

            // បើនៅតែខ្ពស់ជាងប្រអប់ដើម ត្រូវបន្ថយទំហំរហូតដល់វាសមល្មម
            while (layout.height > rect.height() * 1.2f && fontSize > 6f) {
                fontSize -= 0.5f
                textPaint.textSize = fontSize
                layout = android.text.StaticLayout.Builder.obtain(khText, 0, khText.length, textPaint, layoutWidth)
                    .setAlignment(android.text.Layout.Alignment.ALIGN_CENTER)
                    .build()
            }

            val vOffset = (rect.height() - layout.height) / 2f
            canvas.translate(rect.left.toFloat(), rect.top.toFloat() + vOffset)

            layout.draw(canvas)
            canvas.restore()
        }

        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) {
            onDone(resultBitmap, textToTranslate, translationStrings)
        }
    } catch (e: Exception) {
        kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Main) { onDone(null, e.message ?: "Error", emptyList()) }
    }
}




suspend fun downloadImageAsBitmap(context: Context, url: String): Bitmap? = FirebaseHelper.downloadImageAsBitmap(url)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun AiTutorScreen(
    lvl: String, 
    assets: List<String>, 
    model: AiModelType, 
    system: AiSystemType, 
    keyType: AiKeyType, 
    onM: (AiModelType) -> Unit, 
    onS: (AiSystemType) -> Unit, 
    onK: (AiKeyType) -> Unit, 
    isGoogleTts: Boolean, 
    isNativeTts: Boolean, 
    currentLanguage: String, 
    wvTextZoom: Int = 100,
    wvDesktop: Boolean = false,
    wvHW: Boolean = true,
    onB: () -> Unit, 
    onHistory: () -> Unit, 
    onV: (Int, Int) -> Unit
) {
    val ctx = LocalContext.current; val scope = rememberCoroutineScope(); val msgs = AiChatStore.tutorMessages; var input by remember { mutableStateOf("") }; var img by remember { mutableStateOf<Bitmap?>(null) }; var send by remember { mutableStateOf(false) }; var stream by remember { mutableStateOf("") }; val state = rememberLazyListState()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    
    // State to toggle between Chat and Generator (for Recents/History)
    val showGenerator = AiQuizStore.currentResponse.isNotEmpty()

    if (showGenerator) {
        AiGeneratorUI(
            prompt = AiQuizStore.currentPrompt,
            model = model,
            level = lvl,
            isGoogleTtsEnabled = isGoogleTts,
            isNativeTtsEnabled = isNativeTts,
            wvTextZoom = wvTextZoom,
            wvDesktop = wvDesktop,
            wvHW = wvHW,
            onModelChange = onM,
            onBack = { 
                AiQuizStore.currentResponse = ""
                AiQuizStore.currentPrompt = ""
            }
        )
        return
    }

    LaunchedEffect(msgs.size, stream) { if (msgs.isNotEmpty() || stream.isNotEmpty()) state.animateScrollToItem(msgs.size + (if (stream.isNotEmpty()) 1 else 0)) }
    LaunchedEffect(Unit) { if (msgs.isEmpty()) msgs.add(ChatMessage(ctx.getString(R.string.ai_welcome_desc), false)) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri -> uri?.let { try { img = if (Build.VERSION.SDK_INT < 28) MediaStore.Images.Media.getBitmap(ctx.contentResolver, it) else ImageDecoder.decodeBitmap(ImageDecoder.createSource(ctx.contentResolver, it)) } catch (e: Exception) { Log.e("AiTutor", "Error", e) } } }
    
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    ModalDrawerSheet(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(300.dp),
                        drawerContainerColor = MaterialTheme.colorScheme.surface
                    ) {
                        Spacer(Modifier.height(48.dp))
                        Text(stringResource(R.string.ai_tutor_menu), modifier = Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        
                        NavigationDrawerItem(
                            label = { Text(stringResource(R.string.new_chat)) },
                            selected = false,
                            onClick = {
                                AiChatStore.tutorMessages.clear()
                                AiChatStore.tutorMessages.add(ChatMessage(ctx.getString(R.string.ai_welcome_desc), false))
                                AiChatStore.currentSessionId = null
                                AiQuizStore.currentResponse = ""
                                AiQuizStore.currentPrompt = ""
                                scope.launch { drawerState.close() }
                            },
                            icon = { Icon(Icons.Default.Add, null) },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                        )
                        
                        var searchQuery by remember { mutableStateOf("") }
                        val filteredHistory = remember(searchQuery) {
                            if (searchQuery.isBlank()) AiChatStore.chatHistory
                            else AiChatStore.chatHistory.filter { it.title.contains(searchQuery, ignoreCase = true) }
                        }

                        NavigationDrawerItem(
                            label = {
                                TextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    placeholder = { Text(stringResource(R.string.search_chat), color = Color.Gray) },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = TextFieldDefaults.colors(
                                        focusedContainerColor = Color.Transparent,
                                        unfocusedContainerColor = Color.Transparent,
                                        focusedIndicatorColor = Color.Transparent,
                                        unfocusedIndicatorColor = Color.Transparent
                                    ),
                                    leadingIcon = { Icon(Icons.Default.Search, null, tint = Color.Gray) },
                                    singleLine = true
                                )
                            },
                            selected = false,
                            onClick = { },
                            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                        )
                        
                        LazyColumn(modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)) {
                            item {
                                Text(stringResource(R.string.recent_chats), modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                            }
                            if (filteredHistory.isEmpty()) {
                                item {
                                    Text(if (searchQuery.isEmpty()) stringResource(R.string.no_recent_chats) else "រកមិនឃើញការជជែកទេ", modifier = Modifier.padding(16.dp), color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                                }
                            } else {
                                items(filteredHistory, key = { it.id }) { session ->
                                    var showItemMenu by remember { mutableStateOf(false) }
                                    Box(modifier = Modifier.fillMaxWidth()) {
                                        Surface(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 12.dp, vertical = 2.dp)
                                                .combinedClickable(
                                                    onClick = {
                                                        AiChatStore.tutorMessages.clear()
                                                        AiChatStore.tutorMessages.addAll(session.messages)
                                                        AiChatStore.currentSessionId = session.id
                                                        AiQuizStore.currentResponse = ""
                                                        AiQuizStore.currentPrompt = ""
                                                        scope.launch { drawerState.close() }
                                                    },
                                                    onLongClick = { showItemMenu = true }
                                                ),
                                            color = Color.Transparent,
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(12.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    Icons.AutoMirrored.Filled.Chat, 
                                                    null, 
                                                    modifier = Modifier.size(20.dp), 
                                                    tint = if (session.isPinned) MaterialTheme.colorScheme.primary else Color.Gray
                                                )
                                                Spacer(Modifier.width(12.dp))
                                                Column(modifier = Modifier.weight(1f)) {
                                                    Text(
                                                        session.title, 
                                                        maxLines = 1, 
                                                        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
                                                        style = MaterialTheme.typography.bodyLarge,
                                                        fontWeight = if (session.isPinned) FontWeight.Bold else FontWeight.Normal
                                                    )
                                                    Text(
                                                        DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(session.timestamp)),
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = Color.Gray
                                                    )
                                                }
                                                if (session.isPinned) {
                                                    Icon(
                                                        Icons.Default.PushPin, 
                                                        null, 
                                                        modifier = Modifier.size(16.dp), 
                                                        tint = MaterialTheme.colorScheme.primary
                                                    )
                                                }
                                            }
                                        }
                                        
                                        DropdownMenu(
                                            expanded = showItemMenu, 
                                            onDismissRequest = { showItemMenu = false },
                                            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
                                        ) {
                                            DropdownMenuItem(
                                                text = { Text(if (session.isPinned) stringResource(R.string.unpin_chat) else stringResource(R.string.pin_chat)) },
                                                onClick = {
                                                    AiChatStore.togglePin(session.id, ctx)
                                                    showItemMenu = false
                                                },
                                                leadingIcon = { Icon(Icons.Default.PushPin, null) }
                                            )
                                            DropdownMenuItem(
                                                text = { Text(stringResource(R.string.delete_chat), color = MaterialTheme.colorScheme.error) },
                                                onClick = {
                                                    AiChatStore.chatHistory.removeIf { it.id == session.id }
                                                    AiChatStore.saveHistory(ctx)
                                                    showItemMenu = false
                                                },
                                                leadingIcon = { Icon(Icons.Default.Delete, null, tint = MaterialTheme.colorScheme.error) }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(stringResource(R.string.ai_tutor_title), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                                    if (model.provider == "GEMINI") {
                                        val extra = if (system == AiSystemType.LEGACY) " (${keyType.displayName})" else ""
                                        Text("${model.displayName} (${system.displayName}$extra)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    } else {
                                        Text(model.displayName, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            },
                            navigationIcon = {
                                IconButton(onClick = onB) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                                }
                            },
                            actions = {
                                IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                    Icon(Icons.Default.History, "Menu")
                                }
                                var menu by remember { mutableStateOf(false) }
                                IconButton(onClick = { menu = true }) {
                                    Icon(Icons.Default.Settings, null)
                                }
                                DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                                    Text("Models", Modifier.padding(8.dp), style = MaterialTheme.typography.labelSmall)
                                    AiModelType.entries.filter { 
                                        HomeCacheStore.allowedModels.isEmpty() || HomeCacheStore.allowedModels.contains(it.name) 
                                    }.forEach {
                                        DropdownMenuItem(
                                            text = { Text(it.displayName) },
                                            onClick = { onM(it); menu = false }
                                        )
                                    }
                                    if (model.provider == "GEMINI") {
                                        HorizontalDivider()
                                        Text("Systems", Modifier.padding(8.dp), style = MaterialTheme.typography.labelSmall)
                                        AiSystemType.entries.filter {
                                            HomeCacheStore.allowedSystems.isEmpty() || HomeCacheStore.allowedSystems.contains(it.name)
                                        }.forEach {
                                            DropdownMenuItem(
                                                text = { Text(it.displayName) },
                                                onClick = { onS(it); menu = false }
                                            )
                                        }
                                        HorizontalDivider()
                                        Text("Gemini Keys (G-Series)", Modifier.padding(8.dp), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                        listOf(AiKeyType.AUTO, AiKeyType.G1, AiKeyType.G2, AiKeyType.G3, AiKeyType.G4).filter {
                                            HomeCacheStore.allowedKeys.isEmpty() || HomeCacheStore.allowedKeys.contains(it.name)
                                        }.forEach {
                                            DropdownMenuItem(
                                                text = { Text(it.displayName) },
                                                onClick = { onK(it); menu = false }
                                            )
                                        }
                                        HorizontalDivider()
                                        Text("External Provider Keys", Modifier.padding(8.dp), style = MaterialTheme.typography.labelSmall, color = Color.Red)
                                        listOf(AiKeyType.OPENAI, AiKeyType.DEEPSEEK, AiKeyType.CLAUDE).filter {
                                            HomeCacheStore.allowedKeys.isEmpty() || HomeCacheStore.allowedKeys.contains(it.name)
                                        }.forEach {
                                            DropdownMenuItem(
                                                text = { Text(it.displayName) },
                                                onClick = { onK(it); menu = false }
                                            )
                                        }
                                    }
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                            )
                        )
                    }
                ) { p ->
        Column(Modifier
            .padding(p)
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    )
                )
            )) {
            LazyColumn(state = state, modifier = Modifier
                .weight(1f)
                .fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(msgs) { AiChatBubble(it) }
                if (stream.isNotEmpty()) item { AiChatBubble(ChatMessage(stream, false)) }
                if (send && stream.isEmpty()) item { TypingIndicatorAnimation() }
            }
            Card(Modifier
                .fillMaxWidth()
                .padding(8.dp), shape = RoundedCornerShape(24.dp), elevation = CardDefaults.cardElevation(4.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column {
                    img?.let { Box(Modifier
                        .padding(8.dp)
                        .size(100.dp)) { Image(it.asImageBitmap(), null, Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .fillMaxSize(), contentScale = ContentScale.Crop); IconButton(onClick = { img = null }, modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(24.dp)
                        .background(Color.Black.copy(0.6f), CircleShape)) { Icon(Icons.Default.Close, null, tint = Color.White, modifier = Modifier.size(14.dp)) } } }
                    Row(Modifier
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { launcher.launch("image/*") }) { Icon(Icons.Default.AddPhotoAlternate, null, tint = MaterialTheme.colorScheme.primary) }
                        TextField(input, { input = it }, Modifier.weight(1f), placeholder = { Text("សួរអ្វីមួយទៅកាន់គ្រូ AI...") }, colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent), maxLines = 5)
                        FloatingActionButton(onClick = { 
                            if (input.isNotBlank() || img != null) { 
                                val userMsg = ChatMessage(input, true, img)
                                msgs.add(userMsg)
                                AiChatStore.updateCurrentSession()
                                AiChatStore.saveHistory(ctx)
                                val currentInput = input
                                val currentImg = img
                                input = ""
                                img = null
                                send = true
                                stream = ""
                                scope.launch { 
                                    try {
                                        if (system == AiSystemType.VERTEX) {
                                            val systemPrompt = when(currentLanguage) {
                                                "ko" -> "당신은 KIIP 전문가 AI 튜터입니다. 한국어로 설명하고, 필요한 경우 간단한 한국어-한국어 풀이를 제공하세요. 마ាក다운 볼드(**)를 사용하지 마십시오."
                                                "en" -> "You are a professional AI Tutor for the KIIP program. Explain in English, keeping KIIP terminology in Korean where necessary. Do not use Markdown bold (**)."
                                                else -> "អ្នកគឺជាគ្រូបង្គោល AI ជំនាញខាងកម្មវិធី KIIP។ សូមពន្យល់ជាភាសាខ្មែរ ដោយរក្សាពាក្យបច្ចេកទេស KIIP ជាភាសាកូរ៉េប្រសិនបើចាំបាច់។ សូមកុំប្រើសញ្ញាផ្កាយ (**) សម្រាប់ធ្វើឲ្យអក្សរដិតឡើយ។"
                                            }
                                            val generativeModel = Firebase.vertexAI.generativeModel(
                                                modelName = model.modelId,
                                                systemInstruction = content { text(systemPrompt) }
                                            )
                                            var fullResponse = ""
                                            generativeModel.generateContentStream(
                                                content {
                                                    currentImg?.let { image(it) }
                                                    text(currentInput)
                                                }
                                            ).collect { chunk ->
                                                fullResponse += chunk.text ?: ""
                                                stream = fullResponse
                                            }
                                            msgs.add(ChatMessage(fullResponse, false))
                                        } else {
                                            val systemPrompt = when(currentLanguage) {
                                                "ko" -> "당신은 KIIP 전문가 AI 튜터입니다. 한국어로 설명하고, 필요한 경우 간단한 한국어-한국어 풀이를 제공하세요. 마ាក다운 볼드(**)를 사용하지 마십시오."
                                                "en" -> "You are a professional AI Tutor for the KIIP program. Explain in English, keeping KIIP terminology in Korean where necessary. Do not use Markdown bold (**)."
                                                else -> "អ្នកគឺជាគ្រូបង្គោល AI ជំនាញខាងកម្មវិធី KIIP។ សូមពន្យល់ជាភាសាខ្មែរ ដោយរក្សាពាក្យបច្ចេកទេស KIIP ជាភាសាកូរ៉េប្រសិនបើចាំបាច់។ សូមកុំប្រើសញ្ញាផ្កាយ (**) សម្រាប់ធ្វើឲ្យអក្សរដិតឡើយ។"
                                            }
                                            val res = OpenAiHelper.sendMessage(model, systemPrompt, msgs, null, keyType) { stream = it }
                                            msgs.add(ChatMessage(res, false))
                                        }
                                        stream = ""
                                        AiChatStore.updateCurrentSession()
                                        AiChatStore.saveHistory(ctx)
                                    } catch (e: Exception) {
                                        msgs.add(ChatMessage("Error: ${e.localizedMessage}", false))
                                    } finally {
                                        send = false
                                    }
                                } 
                            } 
                        }, modifier = Modifier.size(48.dp), shape = CircleShape, containerColor = if (send) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primary) { Icon(if (send) Icons.Default.HourglassEmpty else Icons.AutoMirrored.Filled.Send, null, tint = if (send) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimary) }
                    }
                }
            }
        }
    }
}
}
}
}


@Composable fun AiChatBubble(message: ChatMessage) {
    val bubbleColor = if (message.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer
    val textColor = if (message.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
    val shape = if (message.isUser) RoundedCornerShape(20.dp, 20.dp, 4.dp, 20.dp) else RoundedCornerShape(20.dp, 20.dp, 20.dp, 4.dp)
    Row(Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp), horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start, verticalAlignment = Alignment.Bottom) {
        if (!message.isUser) Surface(Modifier
            .size(28.dp)
            .padding(end = 4.dp), CircleShape, MaterialTheme.colorScheme.primaryContainer) { Icon(Icons.Default.AutoAwesome, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(6.dp)) }
        Surface(color = bubbleColor, shape = shape, tonalElevation = 2.dp, shadowElevation = 1.dp, modifier = Modifier.widthIn(max = 280.dp)) {
            Column(Modifier.padding(12.dp)) {
                message.image?.let { Image(it.asImageBitmap(), null, Modifier
                    .padding(bottom = 8.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .fillMaxWidth()) }
                if (message.text.isNotEmpty()) SelectionContainer { Text(message.text.cleanMarkdown(), color = textColor, style = MaterialTheme.typography.bodyLarge) }
            }
        }
    }
}

@Composable fun TypingIndicatorAnimation() {
    val alpha by rememberInfiniteTransition().animateFloat(0.3f, 1f, infiniteRepeatable(tween(600, easing = LinearEasing), RepeatMode.Reverse))
    Row(Modifier
        .padding(8.dp)
        .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(16.dp))
        .padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        repeat(3) { Box(Modifier
            .size(8.dp)
            .graphicsLayer { this.alpha = alpha }
            .background(MaterialTheme.colorScheme.primary, CircleShape)) }
    }
}





@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LocalPdfWorkbookScreen(
    file: File,
    model: AiModelType,
    system: AiSystemType,
    keyType: AiKeyType,
    currentLanguage: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density
    val prefs = remember { context.getSharedPreferences("local_pdf_prefs", Context.MODE_PRIVATE) }

    val scope = rememberCoroutineScope()
    
    // បង្កើត PdfRenderer ដើម្បីអាន File ក្នុងម៉ាស៊ីន
    val renderer = remember(file) {
        try {
            val pfd = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            PdfRenderer(pfd)
        } catch (e: Exception) {
            Log.e("LocalPdfWorkbook", "Error opening PDF: ${e.message}")
            null
        }
    }
    val pageCount = renderer?.pageCount ?: 0
    val initialSavedPage = remember(file.name) { 
        prefs.getInt("last_page_${file.name}", 0).coerceIn(0, (pageCount - 1).coerceAtLeast(0)) 
    }
    val pagerState = rememberPagerState(initialPage = initialSavedPage) { pageCount.coerceAtLeast(1) }

    val defaultKorean = remember { AllAppLanguages.find { isSameLangCode(it.code, "ko-KR") } ?: SupportedLanguages.find { isSameLangCode(it.code, "ko-KR") } ?: SupportedLanguages[0] }
    var cloudLanguage by remember { mutableStateOf(defaultKorean) }
    var aiLanguage by remember { mutableStateOf(SupportedLanguages.find { it.code.startsWith(currentLanguage) } ?: SupportedLanguages[0]) }

    LaunchedEffect(pagerState.currentPage) {
        prefs.edit().putInt("last_page_${file.name}", pagerState.currentPage).apply()
    }
    
    // States សម្រាប់គ្រប់គ្រងការបកប្រែ និង UI
    var isTranslating by remember { mutableStateOf(false) }
    var translationProgress by remember { mutableFloatStateOf(0f) }
    val translatedImages = remember { mutableStateMapOf<Int, Bitmap>() }
    val koreanOriginalImages = remember { mutableStateMapOf<Int, Bitmap>() }
    val aiTranslatedImages = remember { mutableStateMapOf<Int, Bitmap>() }
    var currentScale by remember { mutableFloatStateOf(1f) }
    var currentOffset by remember { mutableStateOf(Offset.Zero) }
    var showMenu by remember { mutableStateOf(false) }
    var showJumpDialog by remember { mutableStateOf(false) }
    var jumpInput by remember { mutableStateOf("") }

    // លុបទិន្នន័យបកប្រែចាស់ ពេលប្តូរភាសា
    LaunchedEffect(cloudLanguage, aiLanguage) {
        translatedImages.clear()
    }
    var showTopLanguagePopup by remember { mutableStateOf(false) }
    var showBottomLanguagePopup by remember { mutableStateOf(false) }
    var availableCloudLangs by remember { mutableStateOf(emptyList<String>()) }
    
    var isSavingAll by remember { mutableStateOf(false) }
    var saveProgress by remember { mutableStateOf(0 to 0) }
    
    // Position offset for the zoom control panel
    var zoomPanelOffset by remember { mutableStateOf(Offset.Zero) }

    // Fetch available cloud translations
    LaunchedEffect(file.name) {
        FirebaseHelper.fetchAvailableCloudLangs(file.name) { availableCloudLangs = it }
    }
    
    val ttsBridge = remember { TtsBridge(context) }
    DisposableEffect(ttsBridge) { onDispose { ttsBridge.destroy(); renderer?.close() } }

    // ១. ស្វែងរក Folder សៀវភៅក្នុង Assets (Local PDF)
    val foundBookFolder = remember(file.name) {
        try {
            val name = file.name.lowercase()
            val levelNum = name.filter { it.isDigit() }.ifEmpty { "0" }
            val isWorkBook = name.contains("work") || name.contains("wb")
            val isStudyBook = name.contains("study") || name.contains("sb")
            
            val assetsList = context.assets.list("pre_translated") ?: emptyArray()
            assetsList.find { folder ->
                val fLower = folder.lowercase()
                val hasLevel = fLower.contains(levelNum) || fLower.contains("level_$levelNum") || fLower.contains("level$levelNum") || fLower.contains("step$levelNum")
                val typeMatch = if (isWorkBook) fLower.contains("work") || fLower.contains("wb")
                               else if (isStudyBook) fLower.contains("study") || fLower.contains("sb")
                               else true
                hasLevel && typeMatch
            }
        } catch (e: Exception) { null }
    }

    // ២. ស្វែងរករូបភាពបកប្រែស្រាប់ក្នុង Assets
    val offlineImages = remember(foundBookFolder, cloudLanguage) {
        if (foundBookFolder == null) emptyList<String>()
        else try {
            val possibleCodes = when (cloudLanguage.code.lowercase()) {
                "ko-kr", "kr-kr", "ko", "kr" -> listOf(cloudLanguage.code, "ko-KR", "kr-KR", "ko", "kr")
                "km-kh", "km", "kh" -> listOf(cloudLanguage.code, "km-KH", "km", "kh")
                else -> listOf(cloudLanguage.code, cloudLanguage.code.split("-")[0])
            }.distinct()
            var foundList: Array<String>? = null
            var matchedCode = cloudLanguage.code
            for (c in possibleCodes) {
                val list = context.assets.list("pre_translated/$foundBookFolder/$c")
                if (!list.isNullOrEmpty()) {
                    foundList = list
                    matchedCode = c
                    break
                }
            }
            val langPath = "pre_translated/$foundBookFolder/$matchedCode"
            foundList
                ?.filter { it.lowercase().endsWith(".jpg") || it.lowercase().endsWith(".jpeg") || it.lowercase().endsWith(".png") }
                ?.sortedBy { name -> 
                    Regex("\\d+").find(name)?.value?.toIntOrNull() ?: 0 
                }
                ?.map { "$langPath/$it" } ?: emptyList()
        } catch (e: Exception) { emptyList() }
    }

    var isShowingOriginal by remember(offlineImages) { mutableStateOf(false) }
    var isShowingAi by remember { mutableStateOf(false) }



    // មុខងារបកប្រែទំព័របច្ចុប្បន្ន
    suspend fun translateCurrentPage() {
        val targetIndex = pagerState.currentPage
        if (isTranslating) return
        isTranslating = true
        translationProgress = 10f
        
        try {
            translationProgress = 20f
            val sourceKoreanBitmap: Bitmap? = translatedImages[targetIndex]
                ?: FirebaseHelper.downloadCloudPage(context, file.name, "ko-KR", targetIndex)
                ?: FirebaseHelper.downloadCloudPage(context, file.name, cloudLanguage.code, targetIndex)
                ?: run {
                    val page = renderer?.openPage(targetIndex)
                    if (page != null) {
                        val b = Bitmap.createBitmap((page.width * 1.5f).toInt(), (page.height * 1.5f).toInt(), Bitmap.Config.ARGB_8888)
                        page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        page.close()
                        b
                    } else null
                }

            translationProgress = 30f
            processArPhotoshopTranslation(context, "", sourceKoreanBitmap, model, system, keyType, aiLanguage.name) { transBitmap, _, _ ->
                translationProgress = 80f
                if (transBitmap != null) {
                    aiTranslatedImages[targetIndex] = transBitmap
                }
                translationProgress = 100f
                if (pagerState.currentPage == targetIndex) isShowingAi = true
                isTranslating = false
            }
        } catch (e: Exception) {
            isTranslating = false
        }
    }

    // Prefetch សម្រាប់ Local PDF
    LaunchedEffect(pagerState.currentPage) {
        scope.launch {
            val cloudBitmap = FirebaseHelper.downloadCloudPage(context, file.name, cloudLanguage.code, pagerState.currentPage)
            if (cloudBitmap != null) {
                translatedImages[pagerState.currentPage] = cloudBitmap
            }
            // លួចទាញយកទំព័របន្ទាប់ទុកមុន
            FirebaseHelper.downloadCloudPage(context, file.name, cloudLanguage.code, pagerState.currentPage + 1)?.let {
                translatedImages[pagerState.currentPage + 1] = it
            }
        }
    }

    // Reset State ពេលប្តូរទំព័រ
    LaunchedEffect(pagerState.currentPage) {
        // ផ្តល់អាទិភាពដល់សៀវភៅដើម
        isShowingOriginal = false
        isShowingAi = false
        currentScale = 1f
        currentOffset = Offset.Zero
        ttsBridge.stop()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(file.name, fontWeight = FontWeight.Black, maxLines = 1) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                actions = {
                    // ប៊ូតុងទង់ជាតិខាងលើ (Ready-made Translations)
                    Box {
                        IconButton(onClick = { showTopLanguagePopup = true }, modifier = Modifier.width(56.dp)) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(contentAlignment = Alignment.BottomEnd) {
                                    val currentFlag = if (isShowingOriginal) "🇰🇷" else cloudLanguage.flag
                                    Text(currentFlag, fontSize = 18.sp)
                                    Icon(Icons.Default.Cloud, null, tint = Color.Cyan, modifier = Modifier
                                        .size(10.dp)
                                        .offset(x = 2.dp, y = 2.dp))
                                }
                                Text("Cloud", fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurface.copy(0.6f), fontWeight = FontWeight.Bold)
                            }
                        }
                        DropdownMenu(
                            expanded = showTopLanguagePopup,
                            onDismissRequest = { showTopLanguagePopup = false },
                            modifier = Modifier
                                .background(Color(0xFF1E293B))
                                .width(240.dp)
                        ) {
                            Column(Modifier.padding(12.dp)) {
                                Text("រូបភាពបកប្រែស្រាប់ (Cloud)", color = Color.White, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Black)
                                Text("ប្រើរូបភាពដែលបានបកប្រែ និងរក្សាទុកក្នុង Cloud", color = Color.Gray, style = MaterialTheme.typography.labelSmall)
                            }
                            
                            HorizontalDivider(color = Color.White.copy(0.1f))

                            val sortedAppLanguages = remember {
                                val korean = AllAppLanguages.find { isSameLangCode(it.code, "ko-KR") }
                                val others = AllAppLanguages.filter { !isSameLangCode(it.code, "ko-KR") }
                                if (korean != null) listOf(korean) + others else AllAppLanguages
                            }

                            sortedAppLanguages.forEach { lang ->
                                val hasCloud = availableCloudLangs.any { isSameLangCode(it, lang.code) }
                                val isKorean = isSameLangCode(lang.code, "ko-KR")
                                val hasLocalFolder = foundBookFolder != null && try {
                                    val possibleCodes = when (lang.code.lowercase()) {
                                        "ko-kr", "kr-kr", "ko", "kr" -> listOf("ko-KR", "kr-KR", "ko", "kr")
                                        "km-kh", "km", "kh" -> listOf("km-KH", "km", "kh")
                                        else -> listOf(lang.code, lang.code.split("-")[0])
                                    }
                                    possibleCodes.any { c ->
                                        !(context.assets.list("pre_translated/$foundBookFolder/$c").isNullOrEmpty())
                                    }
                                } catch (e: Exception) { false }
                                
                                if (hasCloud || hasLocalFolder || isKorean) {
                                    val displayName = if (isKorean) "${lang.name} (សៀវភៅដើម)" else lang.name
                                    DropdownMenuItem(
                                        text = { 
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(lang.flag)
                                                Spacer(Modifier.width(12.dp))
                                                Text(displayName, color = Color.White, modifier = Modifier.weight(1f))
                                                Icon(Icons.Default.CloudDownload, null, tint = Color(0xFF00E5FF), modifier = Modifier.size(14.dp))
                                            }
                                        },
                                        onClick = { 
                                            cloudLanguage = lang
                                            isShowingOriginal = false
                                            showTopLanguagePopup = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // ប៊ូតុងរូបភ្នែកសម្រាប់ បិទ/បើក ការបកប្រែ (Local PDF) - មិនបង្ហាញទេបើជាសៀវភៅដើមកូរ៉េ
                    if (!isSameLangCode(cloudLanguage.code, "ko-KR") && translatedImages.containsKey(pagerState.currentPage)) {
                        IconButton(onClick = { isShowingOriginal = !isShowingOriginal }) {
                            Icon(
                                imageVector = if (isShowingOriginal) Icons.Default.Visibility else Icons.Default.VisibilityOff, 
                                contentDescription = "Toggle Translation",
                                tint = if(!isShowingOriginal) Color(0xFF4CAF50) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    IconButton(onClick = { showMenu = true }) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.MoreVert, null)
                            if (isSavingAll) {
                                CircularProgressIndicator(
                                    progress = { saveProgress.first.toFloat() / saveProgress.second.coerceAtLeast(1).toFloat() },
                                    modifier = Modifier.size(24.dp),
                                    color = Color(0xFFFFC107),
                                    strokeWidth = 2.dp
                                )
                            }
                        }
                    }
                    DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                        if (isSavingAll) {
                            DropdownMenuItem(
                                text = { 
                                    Column(Modifier.fillMaxWidth()) {
                                        Text("កំពុងរក្សាទុក... ${saveProgress.first} / ${saveProgress.second}", style = MaterialTheme.typography.labelSmall)
                                        LinearProgressIndicator(
                                            progress = { saveProgress.first.toFloat() / saveProgress.second.coerceAtLeast(1).toFloat() },
                                            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                            color = Color(0xFFFFC107)
                                        )
                                    }
                                },
                                onClick = { }
                            )
                            HorizontalDivider(color = Color.White.copy(0.1f))
                        }
                        DropdownMenuItem(
                            text = { Text("រក្សាទុកក្នុងទូរស័ព្ទ (Gallery)") },
                            onClick = { 
                                translatedImages[pagerState.currentPage]?.let { FirebaseHelper.saveBitmapToGallery(context, it, file.name) }
                                showMenu = false
                            },
                            enabled = translatedImages.containsKey(pagerState.currentPage),
                            leadingIcon = { Icon(Icons.Default.Download, null, tint = Color(0xFFFFC107)) }
                        )

                        DropdownMenuItem(
                            text = { Text("រក្សាទុកទាំងអស់ (Gallery)") },
                            onClick = { 
                                isSavingAll = true
                                showMenu = false
                                scope.launch {
                                    val totalPages = renderer?.pageCount ?: 0
                                    for (i in 0 until totalPages) {
                                        saveProgress = (i + 1) to totalPages
                                        
                                        if (renderer != null && i < renderer.pageCount) {
                                            // ១. Render PDF ទំព័រនីមួយៗ
                                            val page = renderer.openPage(i)
                                            val bitmap = Bitmap.createBitmap((page.width * 1.5f).toInt(), (page.height * 1.5f).toInt(), Bitmap.Config.ARGB_8888)
                                            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                            page.close()

                                            // ២. បកប្រែតាមរយៈ AI
                                            processArPhotoshopTranslation(context, "", bitmap, model, system, keyType, aiLanguage.name) { transBitmap, _, _ ->
                                                if (transBitmap != null) {
                                                    FirebaseHelper.saveBitmapToGallery(context, transBitmap, file.name)
                                                }
                                            }
                                        }
                                        delay(500)
                                    }
                                    delay(500) // បង្ហាញ ១០០% បន្តិចមុនហោះចូល Menu
                                    Toast.makeText(context, "រក្សាទុកគ្រប់ទំព័រក្នុង Gallery រួចរាល់!", Toast.LENGTH_LONG).show()
                                    isSavingAll = false
                                }
                            },
                            leadingIcon = { Icon(Icons.Default.CloudDownload, null, tint = Color(0xFFFFC107)) }
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier
            .padding(padding)
            .fillMaxSize()
            .background(Color.Black.copy(0.05f))) {
            // កន្លែងបង្ហាញទំព័រ PDF
            if (pageCount > 0) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    userScrollEnabled = currentScale <= 1.01f
                ) { pageIndex ->
                    val offlineUrl = offlineImages.getOrNull(pageIndex)
                    
                    // Render ទំព័រ PDF ទៅជា Bitmap (សម្រាប់តែ Original)
                    val pageBitmap = remember(pageIndex) {
                        if (renderer != null && pageIndex < renderer.pageCount) {
                            val page = renderer.openPage(pageIndex)
                            val b = Bitmap.createBitmap(page.width * 2, page.height * 2, Bitmap.Config.ARGB_8888)
                            page.render(b, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                            page.close()
                            b
                        } else null
                    }
                    
                    val bitmapToPass = if (isShowingAi && aiTranslatedImages.containsKey(pageIndex)) {
                        aiTranslatedImages[pageIndex]
                    } else if (isShowingOriginal) {
                        koreanOriginalImages[pageIndex]
                    } else if (translatedImages.containsKey(pageIndex)) {
                        translatedImages[pageIndex]
                    } else {
                        koreanOriginalImages[pageIndex]
                    }

                    WorkbookPageItem(
                        url = offlineUrl ?: "local_$pageIndex",
                        translatedBitmap = bitmapToPass,
                        isShowingOriginal = isShowingOriginal,
                        scale = currentScale,
                        offset = currentOffset,
                        onScaleChange = { currentScale = it },
                        onOffsetChange = { currentOffset = it },
                        assetPath = null,
                        bookTitle = file.name,
                        langCode = if (isShowingOriginal) "ko-KR" else cloudLanguage.code,
                        pageIndex = pageIndex
                    )

                    // Prefetch logic for Local PDF
                    LaunchedEffect(pagerState.currentPage) {
                        if (availableCloudLangs.any { isSameLangCode(it, cloudLanguage.code) }) {
                            scope.launch {
                                FirebaseHelper.downloadCloudPage(context, file.name, cloudLanguage.code, pagerState.currentPage + 1)
                            }
                        }
                    }
                    
                    if (isShowingOriginal || (pageIndex != pagerState.currentPage && offlineUrl == null)) {
                        pageBitmap?.let {
                            Image(
                                bitmap = it.asImageBitmap(),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer(
                                        scaleX = currentScale,
                                        scaleY = currentScale,
                                        translationX = currentOffset.x,
                                        translationY = currentOffset.y
                                    ),
                                contentScale = ContentScale.Fit
                            )
                        }
                    }
                }
            } else {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("PDF នេះមិនមានទំព័រទេ ឬមិនអាចអានបាន", color = Color.Gray)
                }
            }

            // Control Bar
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
                    .navigationBarsPadding(),
                color = Color.Black.copy(0.8f),
                shape = RoundedCornerShape(24.dp)
            ) {
                Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("${pagerState.currentPage + 1} / $pageCount", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { showJumpDialog = true })
                    
                    // Language Selection Popup for Local PDF (AI System)
                    Box {
                        IconButton(onClick = { showBottomLanguagePopup = true }, modifier = Modifier.size(42.dp)) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(contentAlignment = Alignment.BottomEnd) {
                                    Text(aiLanguage.flag, fontSize = 14.sp)
                                    Icon(Icons.Default.AutoAwesome, null, tint = Color(0xFFFFC107), modifier = Modifier
                                        .size(8.dp)
                                        .offset(x = 2.dp, y = 2.dp))
                                }
                                Text("AI Live", fontSize = 7.sp, color = Color.White, fontWeight = FontWeight.Black)
                            }
                        }
                        DropdownMenu(
                            expanded = showBottomLanguagePopup,
                            onDismissRequest = { showBottomLanguagePopup = false },
                            modifier = Modifier.background(Color(0xFF1E293B))
                        ) {
                            Column(Modifier.padding(12.dp)) {
                                Text("ភាសាបកប្រែផ្ទាល់ (AI Live)", color = Color.White, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Black)
                                Text("ជ្រើសរើសភាសាសម្រាប់ឱ្យ AI ស្កេនបកប្រែភ្លាមៗ", color = Color.Gray, style = MaterialTheme.typography.labelSmall)
                            }
                            
                            HorizontalDivider(color = Color.White.copy(0.1f))

                            AllAppLanguages.forEach { lang ->
                                DropdownMenuItem(
                                    text = { 
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(lang.flag, fontSize = 18.sp)
                                            Spacer(Modifier.width(12.dp))
                                            Text(lang.name, color = Color.White)
                                        }
                                    },
                                    onClick = { 
                                        aiLanguage = lang
                                        showBottomLanguagePopup = false
                                    }
                                )
                            }
                        }
                    }

                    Slider(
                        value = pagerState.currentPage.toFloat(),
                        onValueChange = { scope.launch { pagerState.scrollToPage(it.toInt()) } },
                        valueRange = 0f..(pageCount - 1).coerceAtLeast(1).toFloat(),
                        modifier = Modifier.width(100.dp),
                        colors = SliderDefaults.colors(thumbColor = Color.White, activeTrackColor = Color(0xFFFFC107))
                    )

                    FloatingActionButton(onClick = { 
                            scope.launch { translateCurrentPage() }
                        },
                        modifier = Modifier.size(42.dp),
                        containerColor = Color(0xFFFFC107),
                        contentColor = Color.Black,
                        shape = CircleShape,
                        elevation = FloatingActionButtonDefaults.elevation(4.dp)
                    ) {
                        if (isTranslating) {
                            Box(contentAlignment = Alignment.Center) {
                                CircularProgressIndicator(
                                    progress = { translationProgress / 100f },
                                    modifier = Modifier.size(24.dp),
                                    color = Color.Black,
                                    strokeWidth = 2.dp
                                )
                                Text(
                                    text = "${translationProgress.toInt()}%",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp),
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )
                            }
                        } else Icon(Icons.Default.AutoFixHigh, "AI Translate", modifier = Modifier.size(20.dp))
                    }
                }
            }
            
            // Vertical Zoom Controls (Right Side) - Slim Version
            Surface(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 8.dp)
                    .offset {
                        IntOffset(
                            zoomPanelOffset.x.roundToInt(),
                            zoomPanelOffset.y.roundToInt()
                        )
                    }
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            zoomPanelOffset += dragAmount
                        }
                    },
                color = Color.Black.copy(alpha = 0.5f),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(0.5.dp, Color.White.copy(0.15f))
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 4.dp, horizontal = 2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // ប៊ូតុងរូបសៀវភៅ
                    IconButton(
                        onClick = { /* showResultSheet = true */ }, // Need to implement ResultSheet for Local PDF if needed
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(Icons.Default.AutoStories, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }

                    // ប៊ូតុងរូបភ្នែកខាងលើ (Ready-made: Cloud/Local) - មិនបង្ហាញទេបើជាសៀវភៅដើមកូរ៉េ
                    if (!isSameLangCode(cloudLanguage.code, "ko-KR") && (translatedImages.containsKey(pagerState.currentPage) || offlineImages.isNotEmpty())) {
                        IconButton(
                            onClick = { 
                                isShowingOriginal = !isShowingOriginal
                                if (isShowingOriginal) isShowingAi = false
                            },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (isShowingOriginal) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = "Toggle Ready-made Translation",
                                tint = if (isShowingOriginal) Color(0xFF4CAF50) else Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    IconButton(
                        onClick = { currentScale = (currentScale + 0.5f).coerceAtMost(5f) },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(Icons.Default.Add, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                    
                    Box(
                        modifier = Modifier
                            .width(34.dp)
                            .background(Color.White.copy(0.1f), RoundedCornerShape(4.dp))
                            .padding(vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "${(currentScale * 100).toInt()}%", 
                            color = Color.White, 
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }

                    IconButton(
                        onClick = { 
                            currentScale = (currentScale - 0.5f).coerceAtLeast(1f)
                            if (currentScale == 1f) currentOffset = Offset.Zero 
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(Icons.Default.Remove, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }

                    IconButton(
                        onClick = { 
                            currentScale = 1f
                            currentOffset = Offset.Zero 
                        },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(Icons.Default.RestartAlt, "Reset Zoom", tint = Color(0xFFFFC107), modifier = Modifier.size(18.dp))
                    }

                    // ប៊ូតុងរូបភ្នែកខាងក្រោម (AI Live Translation)
                    if (aiTranslatedImages.containsKey(pagerState.currentPage)) {
                        IconButton(
                            onClick = { 
                                isShowingAi = !isShowingAi
                                if (isShowingAi) isShowingOriginal = false
                            },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = if (isShowingAi) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = "Toggle AI Live Translation",
                                tint = if (isShowingAi) Color(0xFF00E5FF) else Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
            

        }
    }

    if (showJumpDialog) {
        Dialog(onDismissRequest = { showJumpDialog = false; jumpInput = "" }) {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 6.dp,
                modifier = Modifier.width(280.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.DirectionsRun, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("ទៅកាន់ទំព័រ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black)
                    Spacer(Modifier.height(16.dp))
                    
                    OutlinedTextField(
                        value = jumpInput,
                        onValueChange = { if (it.length <= 4 && it.all { c -> c.isDigit() } ) jumpInput = it },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Go),
                        modifier = Modifier.width(100.dp),
                        placeholder = { Text("...", Modifier.fillMaxWidth(), textAlign = TextAlign.Center) },
                        singleLine = true,
                        textStyle = androidx.compose.ui.text.TextStyle(textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 18.sp),
                        shape = RoundedCornerShape(12.dp)
                    )
                    
                    Text("ចន្លោះ 1 - $pageCount", style = MaterialTheme.typography.labelSmall, color = Color.Gray, modifier = Modifier.padding(top = 8.dp))
                    
                    Spacer(Modifier.height(24.dp))
                    
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        TextButton(onClick = { showJumpDialog = false; jumpInput = "" }, modifier = Modifier.weight(1f)) { Text("បោះបង់", color = Color.Gray) }
                        Button(
                            onClick = {
                                val p = jumpInput.toIntOrNull()?.minus(1)
                                if (p != null && p in 0 until pageCount) {
                                    scope.launch { 
                                        pagerState.scrollToPage(p)
                                    }
                                }
                                showJumpDialog = false
                                jumpInput = ""
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("ទៅ") }
                    }
                }
            }
        }
    }


}
