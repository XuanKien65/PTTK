<div class="add-dish-form-section">
    <h2>Add new dish</h2>

    <form action="add-dish" method="post">
        <input type="hidden" name="action" value="add"/> 

        <div class="form-group">
            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required>
        </div>

        <div class="form-group">
            <label for="price">Price:</label>
            <input type="number" id="price" name="price" step="any" min="0" required>
        </div>

        <div class="form-group">
            <label for="description">Description:</label>
            <textarea id="description" name="description" rows="3"></textarea>
        </div>

        <button type="submit" class="add-dish-btn">Add</button>
    </form>
</div>