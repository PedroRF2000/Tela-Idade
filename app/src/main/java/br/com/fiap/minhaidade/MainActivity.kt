package br.com.fiap.minhaidade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fiap.minhaidade.ui.theme.MinhaIdadeTheme
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MinhaIdadeTheme {
                TelaIdadePreview()
            }
        }
    }
}

@Composable
fun TelaIdade(
    modifier: Modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    verticalArrangement: Arrangement.HorizontalOrVertical = Arrangement.Center
) {
    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = verticalArrangement
    )
    {

        Text(text = "Qual é a sua idade?")
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Aperte os botões para informar a sua idade.")
        Spacer(modifier = Modifier.height(8.dp))

        var idade by remember { mutableStateOf(0) }
        NumeroGrande(idade)

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            MeuBotao(texto ="-"){
                if (idade > 0) idade--
            }
            MeuBotao(texto="+"){
                idade++
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (idade >= 18) {
            Text(text = "Você é maior de idade!")
        } else {
            Text(text = "Você é menor de idade!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaIdadePreview() {
    TelaIdade()
}

@Composable
fun MeuBotao(texto: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .height(60.dp)
            .width(60.dp)
            .padding(8.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Green,
            contentColor = Color.White
        )
    ) {
        Text(text = texto)
    }
}


@Composable
fun NumeroGrande(valor: Int) {
    Text(
        text = valor.toString(),
        fontSize = 40.sp,
        fontWeight = FontWeight.Bold,
        color = Color.DarkGray
    )
}