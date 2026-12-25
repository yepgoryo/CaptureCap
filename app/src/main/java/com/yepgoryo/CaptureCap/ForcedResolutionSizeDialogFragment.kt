package com.yepgoryo.CaptureCap

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.preference.PreferenceDialogFragmentCompat

class ForcedResolutionSizeDialogFragment : PreferenceDialogFragmentCompat() {

    companion object {
        fun newInstance(name: String): ForcedResolutionSizeDialogFragment {
            val forcedResolutionSizeDialogFragment = ForcedResolutionSizeDialogFragment()
            val bundle = Bundle(1)
            bundle.putString("key", name)
            forcedResolutionSizeDialogFragment.setArguments(bundle)
            return forcedResolutionSizeDialogFragment
        }
    }

    private var appSettings: GlobalProperties? = null
    private var keyName: String = ""
    private var textWidth: EditText? = null
    private var textWidthInputData: String = "0"
    private var textHeight: EditText? = null
    private var textHeightInputData: String = "0"

    fun setKeyName(name: String) {
        this.keyName = name
    }

    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        this.appSettings = GlobalProperties(requireContext())
    }

    public override fun onBindDialogView(view: View) {
        this.textWidth = view.findViewById(R.id.resolution_width)
        this.textHeight = view.findViewById(R.id.resolution_height)
        textWidth!!.addTextChangedListener(InputWidthValidator())
        textHeight!!.addTextChangedListener(InputHeightValidator())
        val resolutionWidth: Int = this.appSettings!!.getIntProperty(GlobalProperties.PropertiesInt.FORCED_RESOLUTION_WIDTH, 1080)
        val resolutionHeight: Int = this.appSettings!!.getIntProperty(GlobalProperties.PropertiesInt.FORCED_RESOLUTION_HEIGHT, 1920)
        this.textWidth!!.setText(resolutionWidth.toString())
        this.textHeight!!.setText(resolutionHeight.toString())
    }

    override fun onDialogClosed(resultPositive: Boolean) {
        if (resultPositive) {
            val parsedWidth: Int = Integer.parseInt(this@ForcedResolutionSizeDialogFragment.textWidthInputData)
            val parsedHeight: Int = Integer.parseInt(this@ForcedResolutionSizeDialogFragment.textHeightInputData)
            this.appSettings?.setIntProperty(GlobalProperties.PropertiesInt.FORCED_RESOLUTION_WIDTH, parsedWidth)
            this.appSettings?.setIntProperty(GlobalProperties.PropertiesInt.FORCED_RESOLUTION_HEIGHT, parsedHeight)
        }
    }

    private inner class InputHeightValidator : TextWatcher {
        override fun afterTextChanged(editable: Editable) {}

        override fun beforeTextChanged(charSequence: CharSequence, start: Int, count: Int, after: Int) {}

        override fun onTextChanged(charSequence: CharSequence, start: Int, count: Int, after: Int)  {
            val string: String = charSequence.toString()
            if (!string.contentEquals("")) {
                val parsed: Int = Integer.parseInt(string)
                if (parsed !in 0..7680) {
                    this@ForcedResolutionSizeDialogFragment.textHeight?.setText(this@ForcedResolutionSizeDialogFragment.textHeightInputData)
                } else {
                    this@ForcedResolutionSizeDialogFragment.textHeightInputData = string
                }
            }
        }
    }

    private inner class InputWidthValidator : TextWatcher {
        override fun afterTextChanged(editable: Editable) {}

        override fun beforeTextChanged(charSequence: CharSequence, start: Int, count: Int, after: Int) {}

        override fun onTextChanged(charSequence: CharSequence, start: Int, count: Int, after: Int)  {
            val string: String = charSequence.toString()
            if (!string.contentEquals("")) {
                val parsed: Int = Integer.parseInt(string)
                if (parsed !in 0..7680) {
                    this@ForcedResolutionSizeDialogFragment.textWidth?.setText(this@ForcedResolutionSizeDialogFragment.textWidthInputData)
                } else {
                    this@ForcedResolutionSizeDialogFragment.textWidthInputData = string
                }
            }
        }
    }
}
