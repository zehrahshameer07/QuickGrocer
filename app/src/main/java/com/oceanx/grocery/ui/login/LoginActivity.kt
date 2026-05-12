package com.oceanx.grocery.ui.login

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.oceanx.grocery.databinding.ActivityLoginBinding
import com.oceanx.grocery.ui.home.HomeActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val FAKE_OTP = "1234"
    private var enteredPhone = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupPhoneScreen()
        setupOtpScreen()
    }

    // ── Phone number screen ───────────────────────────────────────────────────

    private fun setupPhoneScreen() {
        binding.etPhone.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                binding.btnSendOtp.isEnabled = s?.length == 10
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        binding.btnSendOtp.setOnClickListener {
            enteredPhone = binding.etPhone.text.toString()
            if (enteredPhone.length != 10) {
                showToast("Enter a valid 10-digit mobile number")
                return@setOnClickListener
            }
            showOtpScreen()
            showToast("OTP sent: $FAKE_OTP  (fake)")   // developer hint
        }
    }

    // ── OTP screen ────────────────────────────────────────────────────────────

    private fun setupOtpScreen() {
        // Auto-advance between OTP boxes
        val otpFields = listOf(binding.etOtp1, binding.etOtp2, binding.etOtp3, binding.etOtp4)
        otpFields.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < otpFields.size - 1) {
                        otpFields[index + 1].requestFocus()
                    }
                }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })
        }

        binding.btnVerifyOtp.setOnClickListener {
            val otp = otpFields.joinToString("") { it.text.toString() }
            if (otp.length < 4) {
                showToast("Enter the 4-digit OTP")
                return@setOnClickListener
            }
            if (otp == FAKE_OTP) {
                showToast("Login successful!")
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                showToast("Invalid OTP. Hint: $FAKE_OTP")
                otpFields.forEach { it.text?.clear() }
                otpFields[0].requestFocus()
            }
        }

        binding.tvChangeNumber.setOnClickListener {
            showPhoneScreen()
        }

        binding.tvResendOtp.setOnClickListener {
            showToast("OTP resent: $FAKE_OTP  (fake)")
            startResendTimer()
        }
    }

    private fun showOtpScreen() {
        binding.layoutPhone.visibility = View.GONE
        binding.layoutOtp.visibility  = View.VISIBLE
        binding.tvOtpSentTo.text      = "OTP sent to +91 $enteredPhone"
        startResendTimer()
    }

    private fun showPhoneScreen() {
        binding.layoutOtp.visibility   = View.GONE
        binding.layoutPhone.visibility = View.VISIBLE
    }

    private fun startResendTimer() {
        binding.tvResendOtp.isEnabled = false
        object : CountDownTimer(30_000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                binding.tvResendOtp.text = "Resend OTP in ${millisUntilFinished / 1000}s"
            }
            override fun onFinish() {
                binding.tvResendOtp.text    = "Resend OTP"
                binding.tvResendOtp.isEnabled = true
            }
        }.start()
    }

    private fun showToast(msg: String) =
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
