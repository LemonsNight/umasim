package io.github.mee1080.umasim.compose.pages.race

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import io.github.mee1080.umasim.compose.common.atoms.TextWithLink
import io.github.mee1080.umasim.compose.generated.resources.Res
import io.github.mee1080.umasim.compose.generated.resources.qq_group_qrcode
import org.jetbrains.compose.resources.painterResource

private const val QQ_GROUP_URL = "https://qm.qq.com/q/CXgLDONKIE"

@Composable
fun QQGroupFooter() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("QQ群：1049070239", style = MaterialTheme.typography.bodyLarge)
        TextWithLink(
            listOf<Pair<String, String?>>("点击链接加入群聊【繁中赛马娘交流群】" to QQ_GROUP_URL)
        )
        Image(
            painter = painterResource(Res.drawable.qq_group_qrcode),
            contentDescription = "繁中赛马娘交流群二维码",
            modifier = Modifier.size(160.dp),
            contentScale = ContentScale.Fit,
        )
    }
}
