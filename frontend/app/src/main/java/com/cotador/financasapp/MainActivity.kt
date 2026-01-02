package com.cotador.financasapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cotador.financasapp.data.RetrofitClient
import com.cotador.financasapp.model.DashboardResponse
import com.cotador.financasapp.model.TransactionRequest
import com.cotador.financasapp.ui.theme.FinancasAppTheme
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinancasAppTheme {
                DashboardScreen(modifier = Modifier.fillMaxSize())
            }
        }
    }
}

@Composable
fun DashboardScreen(modifier: Modifier = Modifier) {
    // --- ESTADOS DA TELA ---
    var dashboardData by remember { mutableStateOf<DashboardResponse?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val context = LocalContext.current // Para mostrar mensagens (Toasts)

    // --- ⚠️ CONFIGURAÇÕES JÁ PREENCHIDAS COM SEUS DADOS ---
    val userId = "b986c1f1-914a-44c1-8299-34938dec8d5d"

    // Seus IDs do Nubank e iFood que você pegou no Swagger:
    val minhaAccountId = "9c83eaff-9a94-44c3-84e3-1be58a7a3c97"
    val minhaCategoryId = "d7589df5-576a-4d50-b91d-84f16acd9345"

    // --- FUNÇÃO PARA CARREGAR DADOS ---
    fun carregarDados() {
        scope.launch {
            isLoading = true
            try {
                dashboardData = RetrofitClient.api.getDashboard(userId)
                isLoading = false
            } catch (e: Exception) {
                Log.e("Dashboard", "Erro ao carregar", e)
                errorMessage = "Erro: ${e.message}"
                isLoading = false
            }
        }
    }

    // Carrega os dados assim que o app abre
    LaunchedEffect(Unit) {
        carregarDados()
    }

    // --- LÓGICA DO MODAL (SALVAR NO BACKEND) ---
    if (showAddDialog) {
        AddTransactionDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { valor, descricao ->
                scope.launch {
                    try {
                        // 1. Prepara os dados para envio
                        val request = TransactionRequest(
                            userId = userId,
                            accountId = minhaAccountId,
                            categoryId = minhaCategoryId,
                            type = "EXPENSE", // Sempre cria uma despesa (vermelha)
                            amount = valor,
                            description = descricao,
                            date = LocalDate.now().toString() // Data de hoje
                        )

                        // 2. Envia para o Spring Boot
                        RetrofitClient.api.createTransaction(request)

                        // 3. Sucesso!
                        Toast.makeText(context, "Despesa salva com sucesso!", Toast.LENGTH_SHORT).show()
                        showAddDialog = false

                        // 4. Atualiza o saldo na tela na hora
                        carregarDados()

                    } catch (e: Exception) {
                        Log.e("Dashboard", "Erro ao salvar", e)
                        Toast.makeText(context, "Erro de conexão!", Toast.LENGTH_LONG).show()
                    }
                }
            }
        )
    }

    // --- DESENHO DA TELA ---
    Scaffold(
        modifier = modifier,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Minhas Finanças",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp, top = 8.dp)
            )

            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (errorMessage != null) {
                Text(text = errorMessage!!, color = Color.Red)
            } else if (dashboardData != null) {
                val dados = dashboardData!!

                // Card Verde (Saldo)
                SaldoCard("Saldo Total", dados.balance, Color(0xFF4CAF50))

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    // Card Azul (Receitas)
                    Box(modifier = Modifier.weight(1f)) {
                        SaldoCard("Receitas", dados.totalIncomes, Color(0xFF2196F3))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    // Card Vermelho (Despesas)
                    Box(modifier = Modifier.weight(1f)) {
                        SaldoCard("Despesas", dados.totalExpenses, Color(0xFFF44336))
                    }
                }
            }
        }
    }
}

// --- JANELINHA DE ADICIONAR (DIALOG) ---
@Composable
fun AddTransactionDialog(onDismiss: () -> Unit, onConfirm: (Double, String) -> Unit) {
    var valorText by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Nova Despesa") },
        text = {
            Column {
                OutlinedTextField(
                    value = valorText,
                    onValueChange = { valorText = it },
                    label = { Text("Valor (R$)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = descricao,
                    onValueChange = { descricao = it },
                    label = { Text("Descrição") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val valor = valorText.toDoubleOrNull()
                    if (valor != null && valor > 0) {
                        onConfirm(valor, descricao)
                    }
                }
            ) {
                Text("Salvar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

// --- VISUAL DOS CARDS ---
@Composable
fun SaldoCard(titulo: String, valor: Double, corFundo: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = corFundo),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(titulo, color = Color.White, fontSize = 14.sp)
            Text("R$ %.2f".format(valor), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}