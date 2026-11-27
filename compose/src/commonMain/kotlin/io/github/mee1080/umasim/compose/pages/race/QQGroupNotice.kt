package io.github.mee1080.umasim.compose.pages.race

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.mee1080.umasim.compose.common.atoms.TextWithLink

private const val QQ_GROUP_URL = "https://qm.qq.com/q/CXgLDONKIE"

@Composable
fun QQGroupNotice() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text("QQ群：1049070239", style = MaterialTheme.typography.bodyMedium)
        TextWithLink(
            listOf<Pair<String, String?>>("点击链接加入群聊【繁中赛马娘交流群】" to QQ_GROUP_URL)
        )
    }
}
