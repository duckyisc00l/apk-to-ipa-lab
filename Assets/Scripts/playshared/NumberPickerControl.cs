using System;
using System.Globalization;
using UniRx;
using UnityEngine.InputSystem;

public class NumberPickerControl : ComputedItemPickerControl<double>
{
	private Func<double, string> getLabelTextFunction = (double item) => item.ToString(CultureInfo.InvariantCulture);

	public Func<double, string> GetLabelTextFunction
	{
		get
		{
			return getLabelTextFunction;
		}
		set
		{
			getLabelTextFunction = value;
			UpdateLabelText(SelectedItem);
		}
	}

	public bool WrapAround
	{
		get
		{
			if (!ItemPicker.WrapAround && !ItemPicker.NoPreviousButton)
			{
				return ItemPicker.NoNextButton;
			}
			return true;
		}
	}

	public double MinValue => ItemPicker.MinValue;

	public double MaxValue => ItemPicker.MaxValue;

	public double StepValue => ItemPicker.StepValue;

	public NumberPickerControl(ItemPicker itemPicker, double initialValue = 0.0)
		: base(itemPicker, initialValue)
	{
		Selection.Subscribe((double newValue) =>
		{
			UpdateLabelText(newValue);
		});
	}

	public override void SelectNextItem()
	{
		double selectedItem = SelectedItem;
		if (selectedItem >= MaxValue)
		{
			if (WrapAround)
			{
				SelectItem(MinValue);
			}
			return;
		}
		double num = selectedItem + GetModifiedStepValue();
		if (num > MaxValue)
		{
			num = MaxValue;
		}
		if (num != selectedItem)
		{
			SelectItem(num);
		}
	}

	private double GetModifiedStepValue()
	{
		if (Keyboard.current == null || !Keyboard.current.shiftKey.isPressed)
		{
			return StepValue;
		}
		return StepValue * 10.0;
	}

	public override void SelectPreviousItem()
	{
		double selectedItem = SelectedItem;
		if (selectedItem <= MinValue)
		{
			if (WrapAround)
			{
				SelectItem(MaxValue);
			}
			return;
		}
		double num = selectedItem - GetModifiedStepValue();
		if (num < MinValue)
		{
			num = MinValue;
		}
		if (num != selectedItem)
		{
			SelectItem(num);
		}
	}

	public void UpdateLabelText()
	{
		UpdateLabelText(SelectedItem);
	}

	private void UpdateLabelText(double newValue)
	{
		ItemPicker.ItemLabel.text = GetLabelTextFunction(newValue);
	}
}
