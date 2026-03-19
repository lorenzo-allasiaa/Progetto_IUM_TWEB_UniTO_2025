import handlebars from 'express-handlebars';

export default handlebars.create({
    layoutsDir: './views/layouts',
    partialsDir: './views/partials',
    defaultLayout: 'main',
    helpers: {
        eq: (a, b) => a === b,
        not: (a) => !a,
        ge: (a, b) => a >= b,
        gt: (a, b) => a > b,
        or: (...e) => e.find(val => val) || false,
        isEmpty: a => a.length === 0,
        toDate: date => new Date(date).toLocaleDateString(),
        and: (a, b) => a && b,
        nullCoalesce: (a, b) => a ?? b
    }
}).engine;