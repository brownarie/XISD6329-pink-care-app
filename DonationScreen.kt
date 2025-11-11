package com.example.pinkc2.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonationScreen(
    onBack: () -> Unit
) {
    var donationAmount by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var cardNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var showPaymentForm by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Support Our Mission 💕") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "💝 Support PinkC2",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Your donation helps us maintain and improve this app for all women!",
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (!showPaymentForm) {
                // Donation Selection
                DonationSelectionSection(
                    donationAmount = donationAmount,
                    onDonationAmountChange = { donationAmount = it },
                    onContinueToPayment = {
                        if (donationAmount.isNotEmpty()) {
                            showPaymentForm = true
                        }
                    }
                )
            } else {
                // Payment Form
                PaymentFormSection(
                    donationAmount = donationAmount,
                    name = name,
                    email = email,
                    message = message,
                    cardNumber = cardNumber,
                    expiryDate = expiryDate,
                    cvv = cvv,
                    onNameChange = { name = it },
                    onEmailChange = { email = it },
                    onMessageChange = { message = it },
                    onCardNumberChange = { cardNumber = it },
                    onExpiryDateChange = { expiryDate = it },
                    onCvvChange = { cvv = it },
                    onBackToDonation = { showPaymentForm = false },
                    onProcessPayment = {
                        // Simulate payment processing
                        // In a real app, integrate with Stripe, PayPal, etc.
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Impact Section
            ImpactSection()

            Spacer(modifier = Modifier.height(16.dp))

            // Alternative Support
            AlternativeSupportSection()
        }
    }
}

@Composable
fun DonationSelectionSection(
    donationAmount: String,
    onDonationAmountChange: (String) -> Unit,
    onContinueToPayment: () -> Unit
) {
    Column {
        // Quick Donation Buttons
        Text(
            text = "Quick Donation Amounts 💰",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("5", "10", "25", "50").forEach { amount ->
                Button(
                    onClick = { onDonationAmountChange(amount) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("$$amount")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Custom Donation
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Custom Donation 💵",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = donationAmount,
                    onValueChange = onDonationAmountChange,
                    label = { Text("Donation Amount ($)") },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Enter amount") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onContinueToPayment,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    enabled = donationAmount.isNotEmpty()
                ) {
                    Text("Continue to Payment 💳", fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun PaymentFormSection(
    donationAmount: String,
    name: String,
    email: String,
    message: String,
    cardNumber: String,
    expiryDate: String,
    cvv: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onCardNumberChange: (String) -> Unit,
    onExpiryDateChange: (String) -> Unit,
    onCvvChange: (String) -> Unit,
    onBackToDonation: () -> Unit,
    onProcessPayment: () -> Unit
) {
    Column {
        // Donation Summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Donation Summary 📝",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Amount: $$donationAmount",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Personal Information
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Personal Information 👤",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    label = { Text("Your Name") },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Optional") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Optional") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = message,
                    onValueChange = onMessageChange,
                    label = { Text("Message 💌") },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Optional message of support") },
                    singleLine = false,
                    maxLines = 3
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Payment Information
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Payment Information 💳",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = cardNumber,
                    onValueChange = onCardNumberChange,
                    label = { Text("Card Number") },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("1234 5678 9012 3456") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = expiryDate,
                        onValueChange = onExpiryDateChange,
                        label = { Text("MM/YY") },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("12/25") }
                    )

                    OutlinedTextField(
                        value = cvv,
                        onValueChange = onCvvChange,
                        label = { Text("CVV") },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("123") }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Payment Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onBackToDonation,
                modifier = Modifier.weight(1f)
            ) {
                Text("⬅️ Back")
            }

            Button(
                onClick = onProcessPayment,
                modifier = Modifier.weight(1f),
                enabled = cardNumber.isNotEmpty() && expiryDate.isNotEmpty() && cvv.isNotEmpty()
            ) {
                Text("Pay $$donationAmount 💖")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Security Note
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Text(
                text = "🔒 Your payment information is secure and encrypted",
                fontSize = 12.sp,
                modifier = Modifier.padding(8.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun ImpactSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Your Impact 🌟",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "• $5: Helps maintain server costs for 1 month",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = "• $10: Supports new feature development",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = "• $25: Helps create educational content",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Text(
                text = "• $50: Supports app maintenance for 3 months",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@Composable
fun AlternativeSupportSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Other Ways to Support 🤝",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "• Share the app with friends and family 📱",
                fontSize = 12.sp
            )
            Text(
                text = "• Leave a positive review ⭐",
                fontSize = 12.sp
            )
            Text(
                text = "• Suggest new features 💡",
                fontSize = 12.sp
            )
            Text(
                text = "• Follow us on social media 🌐",
                fontSize = 12.sp
            )
        }
    }
}